package com.moe.myfamilybudget.domain.settings.core.persistence;

import com.moe.myfamilybudget.infra.jpa.workspace.MissingWorkspaceContextException;
import com.moe.myfamilybudget.infra.jpa.workspace.WorkspaceContext;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JpaAppSettingsStoreWorkspaceIsolationTest {

    @Test
    void isolatesSettingsBetweenWorkspaceAAndWorkspaceB() {
        Map<UUID, AppSettingsEntity> byWorkspace = new HashMap<>();
        AppSettingsRepository repo = (AppSettingsRepository) Proxy.newProxyInstance(
                AppSettingsRepository.class.getClassLoader(),
                new Class<?>[]{AppSettingsRepository.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "findByWorkspaceId" -> Optional.ofNullable(byWorkspace.get((UUID) args[0]));
                    case "save" -> {
                        AppSettingsEntity e = (AppSettingsEntity) args[0];
                        byWorkspace.put(e.getWorkspaceId(), e);
                        yield e;
                    }
                    default -> throw new UnsupportedOperationException(method.getName());
                });
        ApplicationEventPublisher publisher = event -> { };
        JpaAppSettingsStore store = new JpaAppSettingsStore(repo, publisher);

        UUID wsA = UUID.randomUUID();
        UUID wsB = UUID.randomUUID();

        WorkspaceContext.runInWorkspace(wsA, () -> {
            store.updateSimulateUntilAge(90);
            store.updateInflationRate("0.03");
        });

        WorkspaceContext.runInWorkspace(wsB, () -> {
            assertEquals(85, store.getSimulationSettings().simulateUntilAge());
            assertEquals(new BigDecimal("0.02"), store.getEconomicAssumptions().inflationRate());
            store.updateSimulateUntilAge(75);
        });

        WorkspaceContext.runInWorkspace(wsA, () -> {
            assertEquals(90, store.getSimulationSettings().simulateUntilAge());
            assertEquals(new BigDecimal("0.03"), store.getEconomicAssumptions().inflationRate());
        });

        WorkspaceContext.runInWorkspace(wsB, () ->
                assertEquals(75, store.getSimulationSettings().simulateUntilAge()));
    }

    @Test
    void failsFastWithoutWorkspaceContext() {
        AppSettingsRepository repo = (AppSettingsRepository) Proxy.newProxyInstance(
                AppSettingsRepository.class.getClassLoader(),
                new Class<?>[]{AppSettingsRepository.class},
                (proxy, method, args) -> {
                    throw new AssertionError("Ne doit pas interroger la base sans WorkspaceContext");
                });
        JpaAppSettingsStore store = new JpaAppSettingsStore(repo, event -> { });

        assertThrows(MissingWorkspaceContextException.class, store::getSimulationSettings);
        assertThrows(MissingWorkspaceContextException.class, () -> store.updateSimulateUntilAge(80));
    }
}
