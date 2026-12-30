# DeliverySystem — Historique et preuves

[Retour au contexte](CONTEXT.md) · Version 3.4 · 30 décembre 2026

Pour les actions à entreprendre, voir [SPRINT.md](SPRINT.md). Les statuts ci-dessous correspondent aux dates des relevés.

## 7. Journal et décisions ouvertes

- **27/12/2026** — DS-5 terminé et testé selon Ahmed. DS-6 en cours. Étape 12A terminée selon Ahmed. Étape 12B à intégrer. Mode pédagogique confirmé.
- **28/12/2026** — Ahmed confirme la priorité au MVP de bout en bout. Revue statique du ZIP (2) et mise à jour de la reprise DS-6 après le succès des 16 tests locaux. Seul ce document a été modifié. Aucun changement Jira.

- **29/12/2026** — Ahmed demande un accompagnement sur Git, les versions, Jira et Slack. DS-6 relu en cours. Seul le fichier de contexte a changé.

- **30/12/2026** — Répartition de la version 3.4 en cinq fichiers. Le fichier initial est conservé. La capture Git et la classe de test fournies ne confirment pas à elles seules une nouvelle exécution des tests.

La revue du ZIP est statique. Les résultats Maven proviennent des journaux fournis par Ahmed. Les statuts Jira ci-dessous reprennent le relevé du 27 décembre et restent à actualiser.

## 2. État de Jira au 27 décembre 2026

DS-1 est l’epic parent de DS-2 à DS-9. Ses huit tâches portent les labels `driver`, `P0` et leur référence DRV, avec priorité Jira Highest. Le statut de l’epic est celui lu dans Jira.

- **[DS-1](https://ahmed-bejaoui.atlassian.net/browse/DS-1)** — Epic · To Do · Gestion des chauffeurs
- **[DS-2](https://ahmed-bejaoui.atlassian.net/browse/DS-2)** — DRV-001 · Done · Modifier un chauffeur sans créer de doublon
- **[DS-3](https://ahmed-bejaoui.atlassian.net/browse/DS-3)** — DRV-002 · Done · Empêcher le remplissage automatique de données fictives
- **[DS-4](https://ahmed-bejaoui.atlassian.net/browse/DS-4)** — DRV-003 · Done · Aligner les champs et validations du chauffeur entre Angular et Spring Boot
- **[DS-5](https://ahmed-bejaoui.atlassian.net/browse/DS-5)** — DRV-004 · Done · Corriger le contrat OpenAPI et régénérer le client Angular
- **[DS-6](https://ahmed-bejaoui.atlassian.net/browse/DS-6)** — DRV-005 · In Progress · Inviter le chauffeur à définir son propre mot de passe
- **[DS-7](https://ahmed-bejaoui.atlassian.net/browse/DS-7)** — DRV-006 · To Do · Séparer la modification de la fiche chauffeur de la gestion des rôles
- **[DS-8](https://ahmed-bejaoui.atlassian.net/browse/DS-8)** — DRV-007 · To Do · Limiter l’accès aux données confidentielles des chauffeurs
- **[DS-9](https://ahmed-bejaoui.atlassian.net/browse/DS-9)** — DRV-008 · To Do · Tester la création et la modification d’un chauffeur

### Changements relevés le 27 décembre

- **DS-2** — Le composant sépare création et modification, vérifie l’ID et appelle `updateDriverInfo()`. · Observer une seule requête de modification et contrôler la persistance.
- **DS-3** — Le clic générateur a disparu du HTML et du composant. · Cliquer dans une fiche préremplie et vérifier les valeurs.
- **DS-4** — L’expérience figure dans le formulaire. Le mapping distingue `drivingLicenseNbr` et `drivinglicenseNbr`. Angular accepte 13 ou 15 chiffres pour `secuNbr`, les annotations des deux DTO Java exigent 15. · Décider du traitement des anciennes valeurs à 13 chiffres. Vérifier la validation effectivement déclenchée et le PATCH d’un autre champ. Ne pas rouvrir automatiquement.

### DS-6 — Étapes et résultats du 28 décembre

- Étape 8 terminée selon Ahmed. Création sans mot de passe, compte désactivé. Tests non vérifiés par l’assistant.
- Étapes 9 à 12A terminées selon Ahmed. `AccountAccessServiceImpl` publie `AccountAccessRequestedEvent`.
- **12B validée en local** — `AccountAccessEventListener` utilise `AFTER_COMMIT` et `emailExecutor`. Trois scénarios Mailpit ont réussi sur cinq exécutions consécutives après refactorisation. Ils couvrent l’activation, l’absence d’envoi pendant la fenêtre observée après annulation et la réinitialisation. Dernières durées SMTP relevées sur cette série, 53 ms et 9 ms.
- **Résultat Maven du 28/12 à 18 h 43** — 16 tests exécutés, zéro échec, zéro erreur, aucun test ignoré. Les 7 tests de `AccountAccessServiceIT` sont inclus dans ce total. Le journal ne détaille pas les neuf autres.

## Tenir le journal

Suivre les [décisions métier ouvertes](BUSINESS_RULES.md) dans le registre, puis dater ici les décisions prises.

**À chaque fin de session**, ajouter date, branche et SHA, clés Jira, décision et auteur, fichiers touchés, preuves, points ouverts et une seule prochaine action. Réviser l’encadré de reprise pour qu’il indique toujours le sujet actif.


### Bloc à compléter en fin de séance

- Date et révision examinée —
- Ticket actif et statut Jira relu —
- Décisions confirmées par Ahmed —
- Fichiers modifiés et conséquences pour les autres modules —
- Preuves obtenues et contrôles non exécutés —
- Tickets réellement créés ou mis à jour avec leurs liens —
- Questions encore ouvertes —
- Prochaine action unique —
