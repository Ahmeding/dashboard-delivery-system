# DeliverySystem — Architecture et conception

[Retour au contexte](CONTEXT.md) · Version 3.22 · 1er janvier 2027

## Exigences et contrôles de service · Proposition MVP

**Existant examiné dans le ZIP 96b2f36.** Feedback porte une note et un commentaire sur un chauffeur. Claim décrit une réclamation. Ces deux éléments peuvent éclairer un écart, mais aucun ne prouve à lui seul que l’équipage prévu a été présent.

**Modèle proposé, sans migration décidée.** Partir d’un besoin d’équipage typé. Éviter un moteur de règles général tant que le cas Paris ne fonctionne pas de bout en bout.

| Élément | Données et liens à prévoir |
|---|---|
| ClientService | Client, prestation, période de validité. Reprendre les exigences communes du client et expliciter toute exception propre au site ou à la prestation. |
| ServiceRequirement | Révision datée, rôle exigé, minimum, unité de contrôle, caractère obligatoire, preuve attendue. Exemple, un rippeur par camion. |
| QuoteLine et OrderLine | Garder la version des exigences acceptées, le mode de prix, l’unité, la quantité et le tarif. Isoler l’estimation de coût interne du prix vendu. |
| MissionVehicle et participation réelle | Comparer les rôles prévus aux présences constatées pour un départ identifié. Si un camion fait deux rotations, distinguer les départs. |
| ServiceCheck | Une exigence applicable et un départ, résultat, valeur réelle, preuve, date et auteur. Conserver les corrections et ne compter que le dernier résultat valide. Une absence de contrôle reste visible depuis les départs attendus. |

**Historique.** Une nouvelle exigence du client s’applique aux prestations concernées selon sa date d’effet. Préserver la version liée au devis accepté. Un changement de périmètre sur une commande existante exige un arbitrage commercial documenté. Ne jamais recalculer la qualité passée avec la règle courante.

**Étape suivante.** Après validation du premier contrôle, étendre au créneau de livraison et aux preuves de remise. Définir pour chacun l’unité mesurée, le fait observé, les exclusions et la tolérance avant d’agréger les résultats.

## Décisions de conception à préparer · DS-27, DS-28, DS-36 et DS-40

Ces choix sont proposés pour couvrir les besoins décrits dans [BUSINESS_RULES.md](BUSINESS_RULES.md). Aucune migration n’est actée.

| Objet | Rôle proposé | Confusion à éviter |
|---|---|---|
| Site et point de remise | Le site représente un lieu. Le point identifie le destinataire et ses consignes. | Créer une adresse par marque lorsque plusieurs marques sont réceptionnées ensemble. |
| Arrêt et remise | L’arrêt est le passage daté d’un véhicule. La remise identifie les lots acceptés ou refusés et leur preuve. | Déduire le nombre de signatures du nombre de camions ou de marques. |
| Prestation client et équipage | La prestation exprime les besoins par rôle. L’affectation enregistre les personnes réellement mobilisées. | Appliquer les exigences de A à B ou facturer automatiquement chaque salarié affecté. |
| Ligne commerciale et exécution | La ligne conserve le prix accepté et son unité. Les arrêts, véhicules et lots décrivent le travail réalisé. | Recalculer un forfait accepté à chaque changement de camion. |

**Réception proposée · DS-27 et DS-36.** Configurer le mode sur le point dans le cadre de la prestation. Conserver un état à renseigner pour les anciens points et demander un choix avant de générer les remises. Copier le mode sur l’arrêt planifié pour préserver son historique. Éviter les conditions sur le nom du magasin.

- `BY_BRAND` regroupe les lots par marque dans des remises distinctes au même arrêt. Six marques à GL Femme donnent six remises.
- `GROUPED` regroupe les lots remis au stockiste du Bon Marché dans une remise commune.
- Chaque remise référence les lots concernés, le réceptionnaire réel, l’heure et la preuve. Conserver le résultat par lot. Un refus ne doit ni effacer les autres preuves ni valider le lot refusé.

**Devis proposé · DS-28.** Pour cette prestation, une ligne regroupe des tournées au même tarif et au même profil convenu. Quantité = nombre de tournées. Distinguer catégorie et volume utile du véhicule physique affecté au planning. Un remplacement ne recalcule pas automatiquement le devis. Enregistrer l’unité commerciale, le prix HT et les moyens inclus sur le devis. Séparer coût prévisionnel et prix de vente. Figer les conditions acceptées. Un changement de planning déclenche une revue commerciale avant toute modification du montant.

**Constat et limite.** Le filtrage par client doit être vérifié sur la branche DS-27. Ne pas déployer la requête d’exclusion proposée sur la seule foi des deux exemples SQL. Pour une destination éventuellement partagée, déterminer le périmètre des points autorisés et des identifiants imbriqués. Préserver les données existantes.

## Évolution multi-activité · DS-27 · Proposition du 1er janvier 2027

**Lecture du ZIP 96b2f36.** DeliveryService porte le trajet et le tarif de base. QuoteLine et OrderLine référencent ce modèle de transport. Mission couvre une période, une destination, des arrêts et plusieurs MissionVehicle. RecurrencePattern est porté par le point de livraison. VehicleType ne distingue que VAN et TRUCK. Le client est porté par DeliveryPoint, dont la destination reste facultative dans le mapping JPA.

**Séparer ce qui est vendu de ce qui est exécuté.** Conserver DeliveryService pour le transport. Introduire au besoin un niveau commercial commun pour qu’une commande puisse contenir transport et stockage. Ne pas imposer de kilométrage au stockage. Migration progressive des lignes de devis et commande, en préservant les anciennes références. Aucune migration décidée.

| Besoin | Proposition et vérification |
|---|---|
| Client et marque | Le client commande. Une marque peut qualifier certains points. Éviter de créer une sous-classe par enseigne. Plusieurs marques peuvent partager une livraison. Conserver un périmètre client explicite et valider les droits. |
| Fixe ou occasionnel | Une tournée fixe peut produire des missions datées. Déplacer une seule occurrence doit préserver les autres (DS-46). Distinguer fréquence et stabilité du trajet. |
| Événement | Une opération porte la période commerciale. Rattacher les missions aux créneaux réellement planifiés. Réserver en continu uniquement les ressources effectivement immobilisées. Vérifier un événement de trois semaines avec deux interventions séparées. |
| Flotte | Distinguer catégorie du véhicule et capacité. Un ensemble articulé réserve tracteur et semi-remorque compatibles sur le même créneau (DS-45). Affecter les arrêts par véhicule (DS-40). |
| Stockage au dépôt | Réutiliser StoredGoods, StockDelivery et StockDeliveryLine. GoodsType distingue FURNITURE et MERCHANDISE. Aucun service ou contrôleur Java exploitant ces classes repéré dans le ZIP. Proposer un dossier de garde avec client, commande, période et dépôt, et un journal des entrées, sorties et retours. Prévoir la réservation, la sortie physique et la remise au destinataire comme étapes distinctes. Contrôler quantité et client à chaque mouvement (DS-54). |

## Prestations multimarques et tarification · Proposition DS-27, DS-28 et DS-40

**Écart avec le ZIP.** DeliveryPointCategory.additionalFees est un Double lié au point. QuoteServiceImpl utilise le prix unitaire reçu pour calculer le total HT. StopPoint référence une mission et ne porte pas directement le véhicule ni le point du référentiel. MissionVehicle regroupe les chauffeurs. La proposition ci-dessous reste à implémenter après arbitrage.

### Référentiel et exécution

- Garder DeliveryService comme modèle de prestation réutilisable. Définir le périmètre client de la prestation commandée. Une destination regroupe des points, sans imposer une destination par marque. Un même site physique peut accueillir plusieurs points de remise selon les horaires, contacts ou preuves demandées.
- Brand référence un seul Client via client_id obligatoire. Aucune entité intermédiaire entre client et marque. Proposition JPA unidirectionnelle depuis DeliveryPoint vers Brand via delivery_point_brand, avec unicité de la paire. Refuser toute marque étrangère au client du point. Une collecte peut se faire sans marque. Conserver un mode de réception facultatif pour les points historiques.
- Le référentiel décrit les possibilités. Pour chaque tournée, rattacher un arrêt à son point et au véhicule affecté. Une ligne de chargement indique le lot, la marque éventuelle, la quantité et l’unité. Plusieurs lignes peuvent partager le même arrêt. Si une commande est répartie sur deux camions, contrôler la somme des quantités ventilées.
- Exprimer les besoins en personnel par rôle et par camion dans la prestation client. Contrôler présence, compatibilité et disponibilité de chaque personne à la planification. Ne pas déduire les effectifs du nombre de marques.

### Prix et devis

| Dimension | Exemple | Décision proposée |
|---|---|---|
| Périmètre du prix | Général, client, activité ou gamme commerciale | Autoriser un tarif général sans lien obligatoire avec un client ou une marque. |
| Mode de calcul | Forfait, prix par kilomètre | Le sur-mesure désigne l’origine négociée du prix. Il peut aussi être forfaitaire ou kilométrique. |
| Unité de facturation | Tournée, camion, arrêt, lot, km | Compter les unités prévues par le contrat. Un camion multimarque ne multiplie pas un forfait par tournée. |
| Gamme | Haut de gamme, moyen de gamme | Distinguer la catégorie commerciale de la catégorie physique du point. Un tarif spécial peut porter sur une activité sans marque. |

Conserver les montants en BigDecimal. Calculer côté serveur à partir de la règle applicable, de sa période et de la quantité facturable. Si deux règles concurrentes sont possibles sans priorité convenue, demander un arbitrage commercial avant acceptation. Conserver dans la ligne acceptée la règle ou sa version, le libellé, l’unité, la quantité, le prix unitaire HT et la TVA. Une modification ultérieure du catalogue ne doit pas changer la commande. Reporter les automatismes tarifaires complexes après validation sur un cas réel.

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
