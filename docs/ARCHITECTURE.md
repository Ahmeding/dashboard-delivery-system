# DeliverySystem — Architecture et conception

[Retour au contexte](CONTEXT.md) · Version 3.4 · 30 décembre 2026

## Principes de développement

### Architecture, sécurité et performances

Vérifie les responsabilités des modules, les relations JPA, les transactions concurrentes, les migrations et la cohérence entre DTO, MapStruct, OpenAPI et Angular. Contrôle les autorisations côté serveur, les données exposées, les exceptions et les risques de régression. Pense aussi au déploiement et à la CI quand ils sont concernés.

Observe les requêtes SQL, les chargements N+1, les index, la pagination et les temps de réponse. Dans Angular, examine les appels HTTP, les souscriptions RxJS, la détection des changements et le rendu des grandes listes. Pour chaque optimisation importante, indique quoi mesurer avant et après. N’invente aucun gain.

### Esthétique et ergonomie

Respecte l’identité visuelle de DeliverySystem. Privilégie une hiérarchie claire, des alignements réguliers, des couleurs cohérentes et des composants réutilisables. Vérifie la lisibilité sur mobile et ordinateur, le clavier, les contrastes et les états de chargement, de liste vide et d’erreur. Accompagne chaque couleur de statut d’un libellé.

Réduis les clics et les doubles saisies. Par exemple, pour préparer le planning de demain, montre immédiatement les chauffeurs compatibles et explique chaque indisponibilité. Si une décision visuelle est difficile à évaluer en texte, propose une maquette ou un prototype HTML avant l’intégration Angular.

## Carte technique du relevé du 27 décembre

- **Backend Java 17 et Spring Boot 3.2.2** — `delivery-system-api/pom.xml` · Le plugin Springdoc cible `http://localhost:8080/api/v1/v3/api-docs` et produit `target/openapi.json`. Vérifier le port et le profil locaux.
- **Interface REST** — `delivery-system-api/src/main/java/com/hitecart/deliverysystem/controllers/api/DriverApi.java` · Signatures Java et schémas des réponses 200.
- **Exécution** — `DriverController.java` → `DriverServiceImpl.java` · Les deux méthodes du contrôleur appellent `ResponseEntity.ok` avec le résultat entier du service.
- **Angular 16.2** — `delivery-dashboard-ui/src/app/modules/drivers/pages/drivers/new-driver/new-driver.component.ts` · Les callbacks de succès ne lisent pas le corps et reviennent à la liste.
- **Client généré** — `delivery-dashboard-ui/src/ds-api/src/fn/driver/` et `driver.service.ts` · Contrôler `save-driver.ts`, `update-driver-info.ts` et les signatures après régénération.
- **Génération** — `delivery-dashboard-ui/package.json` · Vérifier les scripts `ds-api` et la source JSON avant toute génération.

**DS-5 terminé.** POST et PATCH renvoient un identifiant entier, Angular attend `Observable<number>`. Après une modification de contrat, redémarrer le backend puis exécuter `npm run ds-api` et `npm run build` côté Angular. Ne pas modifier le client généré à la main.

**Ancien parcours à contrôler.** Dans `drivers.component.ts`, les méthodes `addNewDriver()` et `updateDriver()` contiennent encore des appels à `saveDriver()`. Le template `drivers.component.html` ne les référence pas directement et la navigation d’édition passe par `edit-driver`. Rechercher les autres usages avant de supprimer du code ou de signaler une régression DS-2.

## Accès au compte et affectations

- `enabled` et `accountLocked` contrôlent la connexion. `operationalActive` autorise les affectations sous réserve des autres règles de planning. Une activation ne doit pas changer le statut opérationnel.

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

Les règles de planification figurent dans [BUSINESS_RULES.md](BUSINESS_RULES.md). Pour les contrôles du parcours de première connexion, voir [SPRINT.md](SPRINT.md).
