# DeliverySystem — Historique et preuves

[Retour au contexte](CONTEXT.md) · Version 3.12 · 1er janvier 2027

Pour les actions à entreprendre, voir [SPRINT.md](SPRINT.md). Les statuts ci-dessous correspondent aux dates des relevés.

## Dernier point vérifié · 1er janvier 2027

- **Référence retenue par Ahmed** — `dashboard-delivery-system-feature-DS-11-driver-activation.zip` · `96b2f3600c345ef032e1d41b0403e68b67c267cf`. Archive vérifiée avec backend, frontend et DriverActivationIT. Les preuves ci-dessous restent rattachées à leurs dates et révisions respectives.

- **Intégration.** La [PR #5](https://github.com/Ahmeding/dashboard-delivery-system/pull/5) a intégré `953f7db` dans `devlop` au commit `604f5d2`. Le test automatique d’envoi au démarrage est désactivé par défaut via `EMAIL_TEST_ENABLED`. Ahmed a confirmé la synchronisation de la branche d’intégration sur GitHub et Bitbucket.
- **31 décembre à 18 h 31.** Ahmed a exécuté 17 tests ciblés en 39,683 s avec zéro échec, erreur ou test ignoré. Les résultats se répartissent entre DriverActivationIT (1), AccountAccessServiceIT (7), AccountAccessControllerTest (6) et MissionAssignmentDriverStatusTest (3). La suite SMTP ne faisait pas partie de cette exécution.
- **DS-11.** Le commit [580c523](https://github.com/Ahmeding/dashboard-delivery-system/commit/580c523f29da32b17341a42eaa2d01da0fc5fe1d) ajoute le test chauffeur sur `feature/DS-11-driver-activation`. Le journal fourni par Ahmed situe la branche locale et les deux références distantes sur ce commit. GitHub vérifié le 1er janvier, `devlop` reste sur `604f5d2`.
- **Décision MVP.** Réévaluer la priorité après chaque tâche et chaque push. Automatiser le cas opérationnel actif après le MVP.
- **Jira vérifié le 1er janvier.** [DS-11](https://ahmed-bejaoui.atlassian.net/browse/DS-11) est passé de To Do à In Progress. [Commentaire de suivi](https://ahmed-bejaoui.atlassian.net/browse/DS-11?focusedCommentId=10002) et statut relus. DS-6 reste en cours.

## 7. Journal et décisions ouvertes

### 1er janvier 2027 · DS-11 · feature/DS-11-driver-activation · 96b2f36

- **Dernière implémentation confirmée** — DriverActivationIT couvre la création du chauffeur, la demande d’activation et l’activation avec maintien du rôle ROLE_DRIVER et du statut opérationnel inactif.
- **Séance documentaire** — Référence choisie par Ahmed. CONTEXT.md, SPRINT.md et HISTORY.md actualisés. Aucune modification du code, aucun test Maven ou HTTP exécuté, aucun push. Suivi Jira synchronisé pour DS-11.
- **Décision d’Ahmed · 3.10** — L’IA retrouve seule le point d’arrêt dans le suivi, Jira et les sources. Elle demande une copie récente si nécessaire. Avant chaque push accompagné, elle actualise les documents et Jira sans rappel. Elle conserve le bilan de fin de séance même sans push.
- Recette locale du 1er janvier, révision à relever. Refus avant activation (401), email reçu dans Mailpit, activation (204), compte activé confirmé en base, lien réutilisé refusé (400 BAD_TOKEN). Connexion réussie (200), deux jetons reçus et ROLE_DRIVER présent. Les trois contrôles Postman ont réussi. Deux tests Maven ciblés réussis. [Suivi Jira DS-11](https://ahmed-bejaoui.atlassian.net/browse/DS-11?focusedCommentId=10006). Aucun push confirmé pour ces changements.
- **Décision 3.12** — Après une séance commencée à 5 h, Ahmed demande de rendre visibles le temps consacré, tous les chantiers restants et le coût de chaque prochaine tâche. Réévaluer dès la fin de chaque tâche. Reporter le paramétrage multi-rôles de Postman et garder le script actuel.
- **Prochaine action proposée · [DS-27](https://ahmed-bejaoui.atlassian.net/browse/DS-27)** — Retrouver une prestation active avec tarif et destinations pour préparer le devis. Prévoir 15 minutes pour cette première vérification en lecture seule. Si les données manquent, identifier le premier blocage et réévaluer.

- **27/12/2026** — DS-5 terminé et testé selon Ahmed. DS-6 en cours. Étape 12A terminée selon Ahmed. Étape 12B à intégrer. Mode pédagogique confirmé.
- **28/12/2026** — Ahmed confirme la priorité au MVP de bout en bout. Revue statique des sources disponibles à cette date et mise à jour de la reprise DS-6 après le succès des 16 tests locaux. Seul ce document a été modifié. Aucun changement Jira.

- **29/12/2026** — Ahmed demande un accompagnement sur Git, les versions, Jira et Slack. DS-6 relu en cours. Seul le fichier de contexte a changé.

- **30/12/2026** — Répartition de la version 3.4 en cinq fichiers. Le fichier initial est conservé. La capture Git et la classe de test fournies ne confirment pas à elles seules une nouvelle exécution des tests.

La revue du ZIP est statique. Les résultats Maven proviennent des journaux fournis par Ahmed. Les statuts Jira ci-dessous reprennent le relevé du 27 décembre et restent à actualiser.

- **30/12/2026 · Documentation 3.5** — Intégration du cahier initial et du registre métier aux cinq documents. Les cas limites RG-01 à RG-08 et les questions sont dans [BUSINESS_RULES.md](BUSINESS_RULES.md). Aucune validation fonctionnelle supplémentaire ne découle de cette fusion.

- **30/12/2026 · Décision 3.6** — Ahmed valide le travail en direct avec débat argumenté et arbitrage du Tech Lead. La refonte Angular commence par un audit et un socle minimal original. Les captures servent à comprendre les usages, sans reproduction. Reprendre ensuite DS-6, puis DS-7 à DS-9. Le libellé et les critères de DS-6 ont été clarifiés plus tôt dans Jira pour l’activation à la demande. La recette reste ouverte. Mise à jour de CONTEXT, ARCHITECTURE, SPRINT et HISTORY uniquement lors de cette réorganisation. Aucun développement, nouveau test ou changement de statut. Branche et révision locales à relever lors de l’audit.

- **30/12/2026 · PR #5 · Correction de la revue** — Ahmed confirme que son équipe a déjà ajouté manuellement par SQL, sur recommandation de l’assistant, `driver.operational_active` et `users.activation_pending` dans sa base PostgreSQL. Cette date est celle de la confirmation. L’ajout n’est plus un point bloquant sur cette base. Aucun SQL rejoué ni contrôle direct du schéma lors de cette mise à jour. Voir [ARCHITECTURE.md](ARCHITECTURE.md) pour les autres environnements.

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

**Avant chaque push et en fin de session**, ajouter date, branche et SHA, clés Jira, décision et auteur, fichiers touchés, preuves, points ouverts et une seule prochaine action. Réviser l’encadré de reprise pour qu’il indique toujours le sujet actif.


### Bloc à compléter en fin de séance

- Date, branche et révision examinée —
- Dernière implémentation intégrée et point d’arrêt —
- Ticket actif et statut Jira relu —
- Décisions confirmées par Ahmed —
- Fichiers modifiés et conséquences pour les autres modules —
- Preuves obtenues et contrôles non exécutés —
- Tickets réellement créés ou mis à jour avec leurs liens —
- Questions encore ouvertes —
- Prochaine action unique —

## Archives internes de la V4 du 26 décembre, consolidée le 27 décembre 2026

Ces états, dates et priorités sont historiques. Vérifier les constats sur la branche actuelle avant de créer des tickets. L’absence de tests mentionnée dans l’audit initial est déjà contredite par les résultats du 28 décembre pour le parcours d’accès au compte. La section 4 est conservée dans [SPRINT.md](SPRINT.md). Exclure cette annexe des documents clients.

## 3. Vue d’ensemble du projet

- **Comptes, authentification, rôles** — État — Existant · Travail — Sécuriser
- **Clients, destinations, points de livraison** — État — Existant · Travail — Améliorer
- **Devis, commandes** — État — Existant · Travail — Améliorer
- **Missions et planification** — État — Existant · Travail — Types, récurrence, équipes
- **Chauffeurs** — État — Existant · Travail — Niveaux, aptitudes, documents
- **Véhicules** — État — Existant · Travail — Catégories, échéances
- **Réclamations** — État — Existant · Travail — Étendre
- **Feedback** — État — Existant · Travail — Étendre aux rippeurs
- **Notifications temps réel** — État — Existant · Travail — Ajouter des événements
- **Stockage** — État — Commencé (données seulement) · Travail — Terminer
- **Retours** — État — À améliorer · Travail — Formaliser
- **Facturation, preuve de livraison** — État — À créer · Travail — ________
- **Amendes, tachygraphe, journal des actions** — État — À créer · Travail — ________
- **Rippeurs, rapport hebdomadaire** — État — À créer · Travail — ________
- **Dépenses DKV et péage, télématique, opérations** — État — À créer · Travail — ________

« Existant » repose sur vos déclarations : une recette doit le confirmer. Seul le stockage a été vérifié dans l’audit du code.

### 13.3 Feuille de route [P]

- **1. Stabiliser** — Contenu — Sécurité, tests, journal des actions
- **2. Améliorer l’existant** — Contenu — Section 4, dont stockage et notifications
- **3. Conformité et terrain** — Contenu — Documents, tachygraphe, amendes, rippeurs, preuve de livraison
- **4. Facturation** — Contenu — À livrer avant le 1er septembre 2027 (à avancer si nécessaire)
- **5. Dépenses et retours** — Contenu — DKV, péage, rapport hebdomadaire
- **6. Avancé** — Contenu — Opérations, télématique, tableaux de bord

Les amendes et les documents expirés créent un risque immédiat : en attendant la phase 3, les suivre dans un tableau simple [P].

## 15. Annexe interne — constats historiques à vérifier

Audit de la branche `feature-stock`.

- **Critique :** clés Flickr dans Git (à révoquer et purger de l’historique) • pas de `@Version` • pas de profil de production.
- **Important :** fichier `application-devyml.yml` contradictoire • migration Flyway vide • jetons non révocables • CORS mal configuré par défaut.
- **Qualité :** pas de tests d’intégration, pas de couverture mesurée, CI limitée à une branche, pas de supervision, pas de limitation des tentatives, références basées sur l’horloge, code mort.
- **Si revente :** séparation des données par société, versionnement de l’API, choix de la licence.
