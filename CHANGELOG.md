# Changelog — Paramètres

Toutes les évolutions notables de ce dépôt sont documentées dans ce fichier,
régénéré automatiquement par [git-cliff](https://git-cliff.org/) à partir des
messages de commit ([Conventional Commits](https://www.conventionalcommits.org/fr/),
voir `CONTRIBUTING.md`). Pour le résumé rédigé à la main par version
(type de release, rétro-compatibilité), voir `release-note.md`.

## [0.0.3] - 2026-12-07

### Autres

- Release 0.0.3 (f2ec0cc)


### Corrigé

- Resoudre aussi le ${revision} du pom.xml source avant publication (85b7886)


### Divers

- Repasser en 0.0.3-SNAPSHOT (408b452)

- Met a jour version-suggestion.json (REL-050) [skip ci] (5e408f1)


### Documentation

- Met a jour CHANGELOG.md (v0.0.2) [skip ci] (b6921a8)

- Ajouter la section 0.0.3 (d3de603)


## [0.0.2] - 2026-12-07

### Autres

- Factoriser le numéro de version du dépôt (8591984)

- Release 0.0.2 (c6ea2fd)


### Build

- Ajoute la configuration git-cliff (REL-040) (3d3a67b)

- Ajoute le script de suggestion de version (REL-050) (046fa32)

- Active le rapport XML japicmp necessaire a la suggestion (REL-050) (58bee01)


### Corrigé

- Committer CHANGELOG.md et version-suggestion.json des leur premiere generation (246f706)

- Accorder les droits d'ecriture au job build pour le push sur main (5b7d598)


### Divers

- Met a jour version-suggestion.json (REL-050) [skip ci] (7804802)


### Documentation

- Documente la convention Conventional Commits (REL-020) (0726497)


### Intégration continue

- Valide les messages de commit sur les pull requests (REL-020) (f683bce)

- Active japicmp (comparaison API binaire a la derniere version publiee, REL-030) (8040e05)

- Genere et publie CHANGELOG.md a chaque release (REL-040) (53157d3)

- Calcule et publie la suggestion de version a chaque merge sur main (REL-050) (d538ac3)


## [0.0.1] - 2026-11-07

### Autres

- Apply patch: 0004-silos-settings-goals-analysis.patch via AutoPatcher (287beb8)

- Apply patch: myfamilybudget-domain-settings-0001-ci-release-workflow.patch via AutoPatcher (3dda170)

- Ajout d'une section sur le processus de release dans le readme (47d398f)

- Release 0.0.1 (88a00db)


<!-- genere automatiquement par git-cliff, ne pas editer a la main -->
