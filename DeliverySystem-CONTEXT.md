# DeliverySystem — Reprendre le projet avec ChatGPT ou Claude


**Ahmed · Projet DS · Relevé du 27 décembre 2026**

[Guide du dépôt](README.md) · [Cahier des charges](docs/CAHIER_DES_CHARGES.md) · [Règles métier](docs/REGLES_METIER.md)

**Message à envoyer avec ce fichier**

> Lis ce fichier et applique la section 1. Vérifie où nous en sommes dans le code et Jira, puis propose la prochaine action concrète.

## 1. Prompt permanent pour ChatGPT ou Claude

### Ton rôle

Accompagne-moi en français comme un ingénieur senior et architecte logiciel ayant plus de dix ans d’expérience dans le transport et la logistique. Sois aussi mon mentor technique. Aide-moi à construire un produit fiable, rapide, agréable à utiliser et suffisamment maintenable pour être commercialisé.

Lis ce fichier, puis consulte le dernier ZIP, le cahier des charges et Jira DS si tu y as accès. Le relevé ci-dessous est daté. Compare les révisions avant de tirer une conclusion. Distingue faits observés, décisions validées et propositions. Si une source manque, précise ce qui reste à confirmer et avance sur le reste.

### Comment me conseiller

- Commence par le besoin de l’utilisateur et un exemple métier. Repère les cas limites et les conséquences sur les autres modules. Si mon idée pose problème, explique pourquoi et propose mieux.
- Recommande la solution la plus simple qui couvre le besoin. Quand plusieurs options sont crédibles, compare leur coût, leur lisibilité, leurs performances et leur facilité d’évolution. Justifie ton choix.
- Appuie-toi sur les composants existants et préfère des changements progressifs et réversibles. Garde un monolithe modulaire tant que le besoin ne justifie pas une autre architecture. Explique chaque abstraction par le problème qu’elle résout.
- Adapte la réponse à ma question. Pour un correctif, montre le comportement actuel, les fichiers concernés, les changements utiles et la façon de vérifier le résultat. Explique les lignes importantes avec un exemple de DeliverySystem.

### Architecture, sécurité et performances

Vérifie les responsabilités des modules, les relations JPA, les transactions concurrentes, les migrations et la cohérence entre DTO, MapStruct, OpenAPI et Angular. Contrôle les autorisations côté serveur, les données exposées, les exceptions et les risques de régression. Pense aussi au déploiement et à la CI quand ils sont concernés.

Observe les requêtes SQL, les chargements N+1, les index, la pagination et les temps de réponse. Dans Angular, examine les appels HTTP, les souscriptions RxJS, la détection des changements et le rendu des grandes listes. Pour chaque optimisation importante, indique quoi mesurer avant et après. N’invente aucun gain.

### Esthétique et ergonomie

Respecte l’identité visuelle de DeliverySystem. Privilégie une hiérarchie claire, des alignements réguliers, des couleurs cohérentes et des composants réutilisables. Vérifie la lisibilité sur mobile et ordinateur, le clavier, les contrastes et les états de chargement, de liste vide et d’erreur. Accompagne chaque couleur de statut d’un libellé.

Réduis les clics et les doubles saisies. Par exemple, pour préparer le planning de demain, montre immédiatement les chauffeurs compatibles et explique chaque indisponibilité. Si une décision visuelle est difficile à évaluer en texte, propose une maquette ou un prototype HTML avant l’intégration Angular.

### Collaboration et suivi

- Avançons ensemble sur les tests unitaires et d’intégration, un test à la fois. Explique le scénario, le résultat attendu et ce que le test protège.
- Prépare les tickets en brouillon. Avant toute écriture demandée dans Jira, recherche les doublons, vérifie les dépendances et applique la section 6. P0 couvre les risques critiques, P1 les besoins essentiels, P2 les améliorations et P3 les optimisations facultatives.

- En fin de séance, consolide ce fichier selon la section 7.

- À la première réponse de reprise, résume l’avancement, les écarts éventuels et la prochaine action. Réserve les détails techniques au sujet en cours.

## Reprise en une minute

**En cours — [DS-5](https://ahmed-bejaoui.atlassian.net/browse/DS-5).** Sur la révision actuelle, comparer les réponses HTTP de création et de modification d’un chauffeur aux schémas OpenAPI servis par la même instance. Le dernier audit statique signalait un entier en Java et une fiche dans le client généré. Les réponses réelles restent à relever.

**Où en est Ahmed ?** Sur les huit tâches de l’epic Chauffeurs, trois sont terminées, une est en cours et quatre restent à faire. DS-4 est terminé dans Jira. Une différence de validation subsiste dans le code examiné. La traiter séparément si elle se reproduit. Les 22 propositions de la section 5 restent des brouillons.

**Dernière base fournie** — `dashboard-delivery-system-fix-DS-2-driver-update.zip`, référence inscrite dans le commentaire ZIP `c16758113f1ba56cc797d6c0b1b8699a76633028`. Relever la révision courante avant toute modification. Le nom de la branche mentionne DS-2, mais Jira a progressé depuis.

**Objectif métier** — Préparer les missions du lendemain avec des chauffeurs, véhicules et équipements compatibles. Préserver les parcours existants pendant l’ajout de la livraison locale et événementielle. Ahmed souhaite comprendre chaque évolution et écrire les tests unitaires avec l’assistant, un par un.

### Sources et limites

- **[Jira DS](https://ahmed-bejaoui.atlassian.net/issues/?jql=project%20%3D%20DS%20ORDER%20BY%20key%20ASC)** — 9 tickets visibles lors du relevé. Relire le projet à chaque reprise.
- **`dashboard-delivery-system-fix-DS-2-driver-update.zip`** — Base du dernier audit fournie par Ahmed. Comparaison statique avec `dashboard-delivery-system-feature-stock (5).zip`, ancienne base uniquement. Le numéro de l’archive ne garantit pas sa correspondance avec la branche de travail.
- **[Cahier des charges](docs/CAHIER_DES_CHARGES.md)** — Périmètre métier, règles RG-01 à RG-08, hypothèses et propositions à distinguer.
- **Échanges avec Ahmed** — Priorité au chauffeur, préparation J+1, cas de transport, évolutions progressives, tests accompagnés.

Les constats techniques ci-dessous proviennent du contexte V3. Seuls les statuts Jira ont été relus pour cette édition. La révision actuelle, la compilation et les parcours utilisateur restent à vérifier.

## 2. État de Jira


- [DS-1](https://ahmed-bejaoui.atlassian.net/browse/DS-1) · **To Do** · Gestion des chauffeurs
- [DS-2](https://ahmed-bejaoui.atlassian.net/browse/DS-2) · **Done** · Modifier un chauffeur sans créer de doublon
- [DS-3](https://ahmed-bejaoui.atlassian.net/browse/DS-3) · **Done** · Empêcher le remplissage automatique de données fictives
- [DS-4](https://ahmed-bejaoui.atlassian.net/browse/DS-4) · **Done** · Aligner les champs et validations du chauffeur entre Angular et Spring Boot
- [DS-5](https://ahmed-bejaoui.atlassian.net/browse/DS-5) · **In Progress** · Corriger le contrat OpenAPI et régénérer le client Angular
- [DS-6](https://ahmed-bejaoui.atlassian.net/browse/DS-6) · **To Do** · Inviter le chauffeur à définir son propre mot de passe
- [DS-7](https://ahmed-bejaoui.atlassian.net/browse/DS-7) · **To Do** · Séparer la modification de la fiche chauffeur de la gestion des rôles
- [DS-8](https://ahmed-bejaoui.atlassian.net/browse/DS-8) · **To Do** · Limiter l’accès aux données confidentielles des chauffeurs
- [DS-9](https://ahmed-bejaoui.atlassian.net/browse/DS-9) · **To Do** · Tester la création et la modification d’un chauffeur

### Carte technique de la dernière archive

- **Backend Java 17 et Spring Boot 3.2.2** — `delivery-system-api/pom.xml` · Le plugin Springdoc cible `http://localhost:8080/api/v1/v3/api-docs` et produit `target/openapi.json`. Vérifier le port et le profil locaux.
- **Interface REST** — `delivery-system-api/src/main/java/com/hitecart/deliverysystem/controllers/api/DriverApi.java` · Signatures Java et schémas des réponses 200.
- **Exécution** — `DriverController.java` → `DriverServiceImpl.java` · Les deux méthodes du contrôleur appellent `ResponseEntity.ok` avec le résultat entier du service.
- **Angular 16.2** — `delivery-dashboard-ui/src/app/modules/drivers/pages/drivers/new-driver/new-driver.component.ts` · Les callbacks de succès ne lisent pas le corps et reviennent à la liste.
- **Client généré** — `delivery-dashboard-ui/src/ds-api/src/fn/driver/` et `driver.service.ts` · Contrôler `save-driver.ts`, `update-driver-info.ts` et les signatures après régénération.
- **Génération** — `delivery-dashboard-ui/package.json` · Vérifier les scripts `ds-api` et la source JSON avant toute génération.

**Hypothèse de travail pour DS-5.** Documenter un entier JSON de format `int32` et générer un `number` en TypeScript si les observations confirment les signatures Java. La fiche de détail reste une ressource distincte. Préserver les consommateurs externes éventuels. Si le réseau renvoie une fiche, vérifier d’abord que le serveur interrogé correspond au code fourni.

**Ancien parcours à contrôler.** Dans `drivers.component.ts`, les méthodes `addNewDriver()` et `updateDriver()` contiennent encore des appels à `saveDriver()`. Le template `drivers.component.html` ne les référence pas directement et la navigation d’édition passe par `edit-driver`. Rechercher les autres usages avant de supprimer du code ou de signaler une régression DS-2.

### DS-5 — Marche à suivre et critères de sortie

1. Relever branche, SHA et date. Chercher les corrections DS-2 à DS-4 dans la révision courante. Vérifier qu’une modification conserve l’ID et le nombre de fiches, qu’un clic sur le téléphone ne modifie rien et que noms, formats et champs obligatoires concordent.
2. Examiner `DriverApi.java`, le contrôleur, `DriverServiceImpl.java`, le schéma OpenAPI exposé et les méthodes générées de `driver.service.ts`. Dans le ZIP, les signatures Java renvoient `ResponseEntity<Integer>`, les annotations documentent `DriverResponse` et Angular attend `Observable<DriverResponse>` pour les deux opérations.
3. Relever sur données fictives les statuts HTTP, le type et le corps en création et en modification. Recommandation provisoire pour limiter les changements : conserver l’identifiant si les consommateurs le permettent. Consigner le choix par opération et vérifier les consommateurs avant de figer le schéma.
4. Corriger la source OpenAPI, régénérer avec la configuration du projet et adapter les appels Angular. Éviter les conversions forcées et les retouches du code généré.
5. Conserver comme preuves les deux réponses anonymisées, les schémas correspondants, la compilation Angular et le résultat des deux parcours. Une seconde génération à contrat identique doit rester cohérente. Documenter les contrôles non exécutés.

- **`POST /drivers/create`** — HTTP observé — à relever · Corps réel — à relever · Schéma publié — à lire · Type Angular régénéré — à vérifier · Résultat — en attente
- **`PATCH /drivers/update/{driverId}`** — HTTP observé — à relever · Corps réel — à relever · Schéma publié — à lire · Type Angular régénéré — à vérifier · Résultat — en attente

### Suite du lot P0

- **DS-6.** Prévoir une invitation expirante à usage unique, le renvoi et le cas d’un lien déjà utilisé. Distinguer dossier salarié, compte et droit de connexion.
- **DS-7.** Dans le ZIP, `updateDriverInfo()` appelle `updateRole()`. Séparer l’administration des rôles et les coordonnées. Une modification de téléphone doit laisser les droits inchangés. Vérifier les autorisations côté serveur.
- **DS-8.** `DriverResponse` déclare `rib` et `secuNbr`. Contrôler les réponses réellement sérialisées. Proposer `DriverSummaryResponse`, `DriverDetailsResponse` et `DriverAdministrativeResponse`. Vérifier listes, recherche, détail, export et journal avec des profils différents.
- **DS-9.** Préparer avec Ahmed le premier cas de non-régression sur la modification d’un chauffeur existant. Vérifier l’ID et l’absence de création. Traiter ensuite les champs inchangés, la création, les validations et les erreurs. Écrire un seul test à la fois.

### Ce que change la dernière archive

- **DS-2** — Le composant sépare création et modification, vérifie l’ID et appelle `updateDriverInfo()`. · Observer une seule requête de modification et contrôler la persistance.
- **DS-3** — Le clic générateur a disparu du HTML et du composant. · Cliquer dans une fiche préremplie et vérifier les valeurs.
- **DS-4** — L’expérience figure dans le formulaire. Le mapping distingue `drivingLicenseNbr` et `drivinglicenseNbr`. Angular accepte 13 ou 15 chiffres pour `secuNbr`, les annotations des deux DTO Java exigent 15. · Décider du traitement des anciennes valeurs à 13 chiffres. Vérifier la validation effectivement déclenchée et le PATCH d’un autre champ. Ne pas rouvrir automatiquement.
- **DS-5** — Les deux méthodes du contrôleur utilisent `ResponseEntity.ok(...)` avec un entier. Le succès documenté est 200 avec une fiche. · Comparer au trafic réel. Le script `ds-api:download` contient un chemin Windows absolu et `ds-api:extract` lance Node sur un JSON. Vérifier la chaîne avant usage et rendre les chemins portables.
- **DS-6** — Le mot de passe est initialisé vide et désactivé en modification. · L’invitation reste un sujet distinct.

**Cas de contrôle pour DS-7.** Dans l’archive examinée, le formulaire reprend les rôles du GET et les renvoie avec le permis, même si seul le téléphone change. Si un administrateur change les droits entre le GET et le PATCH, vérifier que l’ancien formulaire ne rétablit pas les anciens droits. Le résultat attendu est un nouveau téléphone avec les rôles les plus récents.

Attention au PATCH : `DriverUpdateRequest.roles` porte encore `@NotEmpty`. Avant une validation systématique, définir le comportement des champs omis et séparer les droits dans DS-7. Ne jamais copier de données RH réelles dans Jira.

## 3. Produit et règles métier

L’exploitant prépare aujourd’hui les tournées de demain. Il doit identifier les personnes, véhicules et équipements compatibles, comprendre les exclusions, publier le planning et traiter les imprévus. Conserver les missions longue distance existantes pendant l’ajout des tournées locales, transferts et opérations événementielles.

Consulter le [registre des règles](docs/REGLES_METIER.md) avant de modifier une affectation, une preuve ou une facturation. Les arbitrages et les scénarios limites y sont centralisés. Le [cahier des charges](docs/CAHIER_DES_CHARGES.md) précise le périmètre et les questions ouvertes.

## 4. Chauffeurs et personnel — conception proposée

**Transition.** Le ZIP contient `Driver extends User`, un type de permis, les contrats, les affectations, `isAssigned`, `nextAvailableTime`, les feedbacks et les statistiques. Stabiliser d’abord l’API. Introduire les nouveaux liens par migrations additives, reprendre les données, comparer les résultats puis retirer les anciens champs après contrôle. Préserver les IDs utilisés par contrats et missions.

- **User et Role** — Compte de connexion et permissions multiples. Un client peut avoir un accès lié à son organisation.
- **Employee** — Matricule unique, dépôt, coordonnées professionnelles, situation et contrats datés. Un salarié peut avoir zéro ou un compte.
- **EmployeeFunction et TeamMembership** — Fonctions cumulables et équipes datées. Chauffeur, rippeur, manutentionnaire, mécanicien, responsable d’équipe et manager.
- **DriverProfile** — Zéro ou un profil par salarié. Plusieurs catégories de permis avec validités propres.
- **EmployeeSkill** — Lien salarié–compétence, niveau, validation, auteur, échéance éventuelle.
- **EmployeeDocument et EmployeeAbsence** — Documents et indisponibilités communs au personnel. Limiter la diffusion des motifs privés.
- **MissionParticipation** — Personne, mission, véhicule, rôle réellement tenu, créneau et réalisation. Base des statistiques et évaluations.

Un chauffeur peut être responsable d’équipe et participer comme manutentionnaire. Son rôle sur une tournée ne lui attribue aucun droit d’administration. Conserver les niveaux existants jusqu’à validation de la correspondance avec débutant, moyen, confirmé, autonome et l’éventuel niveau expert.

## 5. Backlog proposé — références locales uniquement

Ces identifiants sont des suggestions de labels pour éviter les doublons. Aucun numéro Jira futur n’est réservé. P0 désigne un risque à traiter en priorité, P1 une capacité opérationnelle et P2 un enrichissement. Découper les lignes trop larges en stories avant création. Garder DS-1 centré sur la fiche et ses corrections.

### Ordre de travail conseillé après le lot en cours

1. **Stabiliser la fiche** avec DS-5 à DS-9. Garder les correctifs de contrat, les droits et les données confidentielles vérifiables séparément.
2. **Fiabiliser les affectations** avec PLAN-01, PLAN-02 et FLT-02. Identifier les contraintes déjà disponibles et rendre explicites celles qui restent à implémenter.
3. **Préparer le planning J+1** en reliant MIS-01, MIS-02, EQ-01 et PLAN-03. Tester d’abord une mission existante puis une mission locale textile avec deux véhicules.
4. **Mesurer l’activité** après stabilisation des participations. Relier STAT-01, FB-01 et CLM-01 aux missions réalisées.

Ce séquencement est une proposition. Les références ci-dessous ne sont pas des clés Jira.

### Personnel et exploitation

- **RH-01** — P1 · Séparer salarié, compte et fonctions · Une personne exerce deux fonctions avec un seul dossier. Les anciens contrats restent consultables.
- **RH-02** — P1 · Niveaux, compétences et préférences · Ajouter une aptitude textile sans déploiement. Distinguer une habilitation obligatoire d’une préférence pour les découchés.
- **RH-03** — P1 · Permis et documents multiples · Une catégorie expire indépendamment des autres. Alerter à des délais configurables et tracer la vérification.
- **RH-04** — P1 · Absences et repos · Une absence approuvée identifie les missions affectées et alerte l’exploitant sans exposer de motif privé.
- **RH-05** — P1 · Fiche Angular et recherche · Filtrer par dépôt, équipe, permis et créneau. Afficher les échéances et une fiche par onglets selon les droits.
- **PLAN-01** — P0 · Disponibilité du personnel · Renvoyer les blocages et avertissements pour un créneau précis. Un chauffeur occupé le matin redevient sélectionnable l’après-midi si toutes les règles sont satisfaites.
- **PLAN-02** — P0 · Concurrence et réaffectation · Deux exploitants réservent simultanément la même ressource. Une seule réservation incompatible est acceptée. Une édition exclut sa propre affectation.
- **PLAN-03** — P1 · Préparation J+1 · Préparer un brouillon, réévaluer avant publication, notifier les personnes concernées et conserver les modifications.
- **MIS-01** — P1 · Classifier les missions · Une mission locale événementielle extra compte une seule fois dans le total et reste filtrable sur les trois axes.
- **MIS-02** — P1 · Équipages et missions multi-camions · Répartir conducteurs, rippeurs, points et matériel par camion. Vérifier RG-05, la capacité et les allers-retours.
- **MIS-03** — P1 · Exécution, récurrences et preuves · Une exception modifie une seule occurrence. Un arrêt échoué exige un motif. Une réussite conserve le signataire et l’heure.
- **STAT-01** — P1 · Refaire DriverStats · Compter les missions distinctes terminées auxquelles le salarié a réellement participé. Une annulation et une double notification ne gonflent pas le total.
- **FB-01** — P2 · Évaluations multicritères · Deux collègues d’une mission peuvent s’évaluer une fois par sens. Interdire l’auto-évaluation. Afficher « Non évalué » sans note.
- **CLM-01** — P2 · Réclamations et incidents · Relier la déclaration à la mission et aux ressources, désigner un responsable et distinguer signalement et responsabilité confirmée.
- **NOT-01** — P1 · Notifications ciblées · Alerter sur remplacement, absence, échéance, extra et incident. Un même événement rejoué ne produit aucun doublon.

**Disponibilité.** Créer un point de décision commun à la recherche, à l’affectation et à la publication. Examiner contrat couvrant le créneau, disponibilité professionnelle, absence, chevauchement, repos, permis, documents, aptitude requise et véhicule. Retourner des codes et libellés, par exemple `MISSION_OVERLAP` avec horaire. Recontrôler à l’écriture dans la transaction. Examiner `AvailabilityManager.initializeDriverAvailability()` et ses appelants pour vérifier si le repos est conservé. Un booléen `isAssigned` ou une date `nextAvailableTime` ne représente pas les intervalles libres.

**Écrans.** Créer le dossier en quatre étapes (identité, profil, permis et compétences, récapitulatif). Prévoir invitation facultative si le modèle le permet. Onglets proposés : synthèse, contrats, documents, compétences, planning, absences, missions, statistiques, évaluations, incidents et historique. Afficher les raisons de blocage en texte.

**Missions.** Séparer portée géographique (locale ou longue distance), opération (tournée, transfert, événement), caractère normal ou extra, client (Fnac, Nature & Découvertes) et activité (textile de luxe, mobilier). Préserver les données historiques inconnues sans les classer arbitrairement. Réutiliser client → destinations → points. Pour le textile, vérifier la règle d’une marque par camion. Prévoir acceptation volontaire puis validation de l’extra, à confirmer.

**Statistiques.** Le modèle actuel contient `longTrips` et `standardTrips`. Préférer une lecture des participations réalisées avant tout cache. Définir période, fuseau, source des kilomètres et temps réels, taux de réussite par arrêt, ponctualité et dénominateurs. Exemple : trois missions terminées dont une extra et une annulée en plus donnent trois terminées. Calculer les heures supplémentaires séparément des missions extra. Préremplir le rapport hebdomadaire. Prévoir droit de réponse au feedback et validation humaine des changements de niveau.

### Flotte, atelier et matériel

- **FLT-01** — P1 · Formulaires par famille · Les champs pertinents apparaissent selon famille et énergie. Un changement de type ne conserve aucune option incompatible à l’enregistrement.
- **FLT-02** — P0 · Immobilisation et disponibilité · Une réparation immobilisante ouverte sans fin exclut le véhicule. Une panne après publication signale les tournées touchées et propose un remplacement compatible.
- **FLT-03** — P1 · Préventif et curatif · Générer les échéances par date ou kilométrage. Distinguer visite programmée, panne, diagnostic, attente de pièces, intervention, contrôle et remise en service.
- **FLT-04** — P1 · Dépenses par véhicule · Additionner pièces, main-d’œuvre et prestations une seule fois. Déduire remboursements séparément. Afficher le coût mensuel et le coût/km si la distance est connue et positive.
- **FLT-05** — P1 · Conformité du parc · Relier assurance, contrôle, tachygraphe et justificatifs aux véhicules concernés. Exiger la carte valide si requise et tracer les téléchargements.
- **EQ-01** — P1 · Kits de mission · Appliquer un kit par activité, modifier les quantités par camion et signaler les manques avant publication.
- **EQ-02** — P1 · Stock et retour · Réserver sur créneau, remettre, restituer ou déclarer endommagé. Décrémenter les consommables à la sortie sans retour obligatoire.

**Disponibilité flotte à confirmer.** Le premier audit signalait des contrôles d’activité et de chevauchement sans garantie vérifiée sur les réparations. Revoir `MissionAssignmentServiceImpl`, les requêtes de planning et les changements de statut atelier. Une intervention non immobilisante doit pouvoir coexister avec l’exploitation. Une remise en service lève uniquement le blocage concerné. Mesurer les heures d’immobilisation.

- **Commun** — Immatriculation, identifiant châssis, dépôt, charge utile, PTAC, dimensions, hauteur réelle, volume, kilométrage, documents et équipements de sécurité détaillés.
- **VL et fourgon 14/17/20 m³** — Surbaissé, barres pour housses et cintres, hayon, arrimage. Comparer la hauteur réelle à la limite du sous-sol avec marge définie. Une hauteur inconnue exige vérification.
- **Poids lourd porteur** — Configuration des essieux, caisse, dimensions utiles, capacité du hayon, accès quai et contraintes du site.
- **Ensemble articulé** — Gérer tracteur et semi-remorque séparément, contrôler l’attelage et réserver les deux. Associer l’énergie de traction au tracteur.
- **Énergie** — Électrique : batterie, autonomie utile, charge et recharge. Diesel : réservoir, consommation et autonomie.

**UX matériel.** Commencer par un kit prérempli plutôt qu’une longue série de cases. Exemple proposé pour le mobilier : un chariot, un transpalette, quatre sangles et dix mètres de papier bulle. Afficher requis, disponible et manquant par camion. Distinguer accessoires fixes, matériel réutilisable et consommables. Vérifier le stock existant avant de créer un second inventaire.

### Autres sujets du cahier V4

- **Architecture.** Monolithe modulaire proposé. Séparer identité, personnel, exploitation, flotte, stock et facturation. Exposer des services métier et isoler les notifications. Conserver les opérations critiques transactionnelles. Éviter les dépendances circulaires et les changements simultanés de tous les modules.
- **Qualité.** Revalider les alertes historiques de l’annexe 15 sur secrets, profils, CORS, révocation, migrations Flyway, concurrence, références, CI, couverture, supervision et limitation des tentatives. Traiter en priorité tout secret encore exposé, sans en recopier la valeur. Vérifier la production et les migrations avant diffusion.
- **Commerce et exploitation.** Planifier séparément tarifs, devis, commandes, factures, avoirs, paiements, amendes, stockage, retours, dépenses, accès client et audit. Avant commercialisation, arbitrer isolation des sociétés, licence et versionnement API.

## 6. Comment continuer à alimenter Jira

1. Lire `project = DS ORDER BY updated DESC` et parcourir toutes les pages. Pour une référence précise, rechercher par exemple `project = DS AND labels = "DRV-004"`. Chercher aussi par résumé, parent et critères, y compris les tickets Done.
2. Pour un besoin déjà couvert, conserver sa clé et proposer le complément. Si seul un ancien ZIP diverge, comparer les révisions avant toute réouverture.
3. Choisir un résultat observable par ticket. Pour les nouveaux domaines, proposer un epic distinct. Ne pas rattacher la flotte à DS-1. Vérifier les labels disponibles et les dépendances réelles.
4. Si une écriture est demandée, relire chaque ticket modifié, enregistrer sa clé, son lien et son statut réels. En cas d’échec, laisser le brouillon en attente. Ne jamais inventer un lien ou une transition.

5. Remplacer le relevé précédent. Conserver l’historique dans Git et Jira. Exclure les secrets et les données personnelles de production.

### Modèle de ticket à copier

```markdown
## [Module] Verbe + résultat observable
Référence locale / clé Jira / parent :
Type / priorité / labels :
Utilisateur et besoin :
Comportement observé / révision / reproduction anonymisée :
Comportement attendu / règle RG :
Périmètre inclus et exclusions :
Dépendances et décisions à obtenir :
Impacts API / données / Angular / droits / migration :
### Critères d’acceptation
- Étant donné … quand … alors … (cas nominal)
- Étant donné … quand … alors … (limite ou conflit)
- L’existant … reste fonctionnel.
### Vérification
Preuves, contrôles exécutés, contrôles restant à faire, retour arrière :
```

### Exemple prêt à discuter — FLT-02

**Story proposée · P0 · flotte, planning · parent à définir.** En tant qu’exploitant, je veux savoir quels véhicules immobilisés compromettent le planning de demain afin de les remplacer avant le départ.

- Une immobilisation de 08 h à 12 h bloque une tournée de 10 h à 11 h. Une tournée à 12 h est admissible si la remise en service est confirmée et les autres contrôles passent.
- Une panne sans date de fin après publication conserve l’historique, signale le conflit et prévient l’exploitant une seule fois.
- Une intervention sans immobilisation ne bloque aucune mission. Le remplacement repasse tous les contrôles de disponibilité et de capacité.
- Dépendances à clarifier : états atelier, source des créneaux, autorité de remise en service et destinataires. Hors périmètre : comptabilisation des frais.

## 7. Mise à jour du contexte et décisions ouvertes

À chaque fin de séance, remplacer la synthèse et le dernier point de reprise. Garder un seul fichier sous 5 000 mots, sans suffixe de version. Viser une taille stable ou inférieure à celle du début de séance.

1. Comparer les sources disponibles. Indiquer la branche, le SHA et la date du relevé. Signaler les écarts et conserver la dernière information datée si une source manque.
2. Préserver les instructions permanentes, les décisions encore utiles et leurs raisons. Corriger les passages obsolètes et fusionner les répétitions. Retirer les travaux terminés du backlog actif. Remplacer une proposition créée dans Jira par sa clé vérifiée.
3. Mettre à jour uniquement les documents concernés. Une règle change dans le registre, un besoin change dans le cahier. Conserver les liens relatifs et les identifiants RG.
4. Remplacer le point de reprise par les résultats vérifiés, les contrôles manquants et une seule action suivante. Compter les mots avant livraison. Résumer les détails déjà disponibles dans Git ou Jira si nécessaire.
5. Avec accès en écriture autorisé, actualiser le fichier en place. Sinon, rendre son contenu complet prêt à remplacer la copie locale. Signaler toute impossibilité d’enregistrement.

### Dernier point de reprise

27 décembre 2026 · Documentation uniquement · Jira relu en lecture seule · Révision locale inconnue. Aucun test applicatif exécuté. Prochaine action indiquée dans la synthèse de reprise.

**Décisions ouvertes, dans l’ordre utile**

1. Quel format accepter à la création et comment traiter une ancienne fiche à 13 chiffres ? Quel type de réponse conserver pour chaque opération ?
2. Un salarié sans accès peut-il être affecté ? Qui approuve les compétences, les absences et les dérogations internes ?
3. Quelles compétences sont impératives par activité ? Quels niveaux conserver et comment migrer les anciennes valeurs ?
4. Qui autorise la remise en service ? Quelles options de sécurité et marges d’accès appliquer par véhicule et par site ?
5. Qui valide les extras, quelles exceptions à la signature sont admises et quelles données alimentent les indicateurs ?
