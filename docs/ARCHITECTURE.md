# DeliverySystem — Architecture et conception

[Retour au contexte](CONTEXT.md) · Version 3.12 · 1er janvier 2027

## Décision du 30 décembre 2026 · Template Angular réutilisable

Un socle commun réduit les reprises d’écrans. Une bibliothèque complète dès maintenant retarderait la première connexion. Limiter la première livraison aux éléments suivants.

- **Espace connecté** — Un cadre commun accueille les écrans métier. La barre latérale passe des icônes avec libellés aux icônes seules avec noms accessibles. Sur mobile, un bouton hamburger ouvre un panneau refermable au clavier. Le bandeau supérieur regroupe photo de profil, menu utilisateur et accès aux notifications. Aucun nouveau service de notification dans ce lot.
- **Espace public** — Une mise en page légère commune à la connexion, l’activation et la réinitialisation. Le lien reçu doit rester accessible en session déconnectée, sans afficher la navigation privée. Conserver les protections des routes internes.
- **Identité visuelle** — Centraliser les couleurs, la typographie et les espacements. Les captures fournies par Ahmed sont des références ergonomiques uniquement. Ne copier ni leur composition, ni leur charte, ni leurs ressources. Justifier chaque choix par un usage de DeliverySystem.
- **Évolution** — Vérifier la version Angular et les dépendances avant de choisir une bibliothèque UI. Préserver le client OpenAPI et les contrats backend. Migrer les écrans par parcours. Extraire tableaux, champs, dialogues et messages partagés au fur et à mesure des besoins réels.

Voir les critères de sortie dans [SPRINT.md](SPRINT.md).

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

### DS-11 · Limites de la validation au 1er janvier 2027

`DriverActivationIT` crée le chauffeur via `DriverService.save()`, observe l’événement Spring demandé par le chauffeur, active le compte puis relit son état en base de test. Il couvre le maintien de `operationalActive = false` et du rôle `ROLE_DRIVER`. Il ne passe ni par la réception SMTP ni par une authentification HTTP réelle.

Recette locale du 1er janvier, révision à relever. Refus avant activation (401), email reçu dans Mailpit, activation (204), compte activé confirmé en base, lien réutilisé refusé (400 BAD_TOKEN). Connexion réussie (200), deux jetons reçus et ROLE_DRIVER présent. Les trois contrôles Postman ont réussi. Le refus avant activation renvoie BAD_CREDENTIALS. L’accès au planning personnel reste à vérifier séparément. Ne conserver aucun secret dans le dépôt ou Jira.

**Postman.** La vérification actuelle de ROLE_DRIVER est propre au scénario chauffeur. Une connexion ADMIN peut réussir et échouer à cette assertion. L’adaptation multi-rôles est reportée.

L’indicateur d’attente provient de `activationPending`. Vérifier sa présence dans la réponse destinée à l’exploitation avant de modifier le DTO. Ne pas déduire l’attente du seul champ `enabled`, car un compte suspendu peut aussi être désactivé. L’avertissement Angular reste à réaliser.

### PostgreSQL · Colonnes ajoutées manuellement

Le 30 décembre 2026, Ahmed a confirmé avoir déjà exécuté les commandes SQL proposées pour ajouter les deux colonnes sur sa base PostgreSQL.

| Colonne | Attribut Java | Rôle |
|---|---|---|
| `driver.operational_active` | `Driver.operationalActive` | Autorisation opérationnelle du chauffeur |
| `users.activation_pending` | `User.activationPending` | Première activation du compte en attente |

Les mappings JPA attendent deux booléens non nuls. Le SQL exact, les valeurs reprises pour les lignes existantes et les valeurs par défaut ne sont pas attestés ici. Ne pas rejouer les ajouts sur la base d’Ahmed. Pour une autre base, contrôler d’abord les colonnes, leurs contraintes et les données existantes. Préparer une migration versionnée si nécessaire, sans déduire le statut opérationnel du statut du compte.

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

## Cible technique proposée dans la V4

Comparer cette cible au code de la révision examinée. Les exigences de disponibilité, de performance et de conservation restent à valider. Vérifier les champs d’audit sur une opération réelle. Appliquer [RG-08](BUSINESS_RULES.md) avant de journaliser des valeurs anciennes ou nouvelles.

### 11.2 Journal des actions

Le journal doit permettre de reconstituer les opérations en cas de litige ou de contrôle.

**Table `AuditLog` :** date et heure, utilisateur, rôle, action, type d’objet, identifiant, anciennes et nouvelles valeurs, origine (adresse IP ou appareil), identifiant de requête, motif.

**Règles**
- Écriture automatique, sans modification ni suppression depuis l’application.
- Consultation réservée à l’administrateur.
- Ne jamais y stocker mots de passe ou jetons.
- Actions visées : connexions, créations, modifications, suppressions, validations, exports, changements de droits.
- Durée : la CNIL recommande en général de 6 mois à 1 an pour les journaux techniques • l’historique métier peut être conservé plus longtemps selon les obligations.

`createdBy` et `lastModifiedBy` existent déjà mais ne gardent pas l’historique • il faut aussi vérifier qu’ils sont remplis.

## 12. Architecture évolutive et exigences techniques

### 12.1 Évoluer sans toucher tout le code

On ne peut pas promettre « aucune modification », mais on peut la **limiter à un module**.

- **Application modulaire (un seul déploiement au départ)** — Exemple — missions, flotte, conformité, facturation, stock
- **Référentiels en base plutôt que valeurs figées** — Exemple — types de mission, niveaux, documents, infractions
- **Paramètres avec date d’effet** — Exemple — seuils 120 et 2 000 km, rappels 28 et 90 jours
- **Règles isolées et testées** — Exemple — une règle d’affectation = un composant
- **Événements internes** — Exemple — « mission modifiée » déclenche notification et journal
- **Connecteurs séparés** — Exemple — DKV, péage, télématique, facturation
- **Migrations versionnées (Flyway)** — Exemple — évolution maîtrisée de la base

**Socle actuel :** Spring Boot 3.2 / Java 17, Angular 16, PostgreSQL. Les montées de version sont à planifier [P].

### 12.2 Exigences non fonctionnelles [H]

Mobile avec saisie hors connexion, écrans en moins de 2 secondes, disponibilité 99,5 %, sauvegarde quotidienne avec test de restauration, chiffrement, conformité RGPD (information des salariés, pas de géolocalisation hors travail).
