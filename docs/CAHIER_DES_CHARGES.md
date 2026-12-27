# DeliverySystem — Cahier des charges

[Accueil](../README.md) · [Contexte](../DeliverySystem-CONTEXT.md) · [Règles métier](REGLES_METIER.md)

**Document de travail interne · Base V4 du 26 décembre 2026 · Consolidation du 27 décembre 2026**

Les états des modules et l’annexe technique décrivent la base historique. Vérifier le code courant avant toute estimation. Les hypothèses réglementaires, les seuils et les durées cités dans le texte source restent à faire valider avant mise en production.

**[H]** hypothèse à confirmer. **[P]** proposition. **[Q n]** voir la question n du formulaire (section 14).
Les annexes techniques (section 15) sont internes : à retirer avant envoi à un client.

## Sommaire

1. Contexte et objectifs
2. Offre commerciale
3. Vue d’ensemble du projet
4. Priorité 1 : améliorer l’existant
5. Acteurs, chauffeurs et rippeurs
6. Flotte, conformité et tachygraphe
7. Missions et planification
8. Devis, commandes, facturation
9. Amendes et infractions
10. Stockage, retours, dépenses, sécurité
11. Notifications et journal des actions
12. Architecture évolutive et exigences techniques
13. Règles, recette, feuille de route
14. Formulaire à remplir
15. Annexe interne : état technique

---

## 1. Contexte et objectifs

La société gérait son activité sur **Excel**, sans traçabilité ni tableau de bord clair, surtout pour les **missions longue distance**. Elle a grandi et couvre aujourd’hui :

- la livraison locale en Île-de-France (Fnac, Nature & Découvertes, textile de luxe : Gucci, LV, Dior, Prada, Celine).
- la longue distance.
- les transferts entre entrepôts.
- le stockage de marchandises et de meubles pour ses clients.
- les opérations événementielles par marque.

Elle est **sous-traitante** de grandes sociétés de logistique, entre le client et les points de livraison.

**Objectif :** savoir à tout moment **qui a fait quoi, quand, avec quel véhicule, pour quel client et à quel coût**.

- **Missions saisies dans l’outil** — Cible [H] — 100 % après 3 mois
- **Dépenses rattachées à une mission** — Cible [H] — ≥ 95 %
- **Livraisons clôturées avec preuve** — Cible [H] — ≥ 98 %
- **Facture émise après la prestation** — Cible [H] — ≤ 5 jours
- **Amendes traitées dans le délai légal** — Cible [H] — 100 %

## 2. Offre commerciale

Un outil unique, construit sur les règles réelles de l’entreprise : du devis à l’encaissement, avec la flotte, les équipes, le stockage et la conformité.

- **Sur mesure** au lieu d’un logiciel générique à adapter.
- **Sans licence par utilisateur**, avec des coûts d’hébergement, de maintenance et de services tiers à prévoir.
- **Traçabilité complète** des missions, dépenses, amendes et actions.
- **Évolutif** : nouvelles règles ajoutées module par module.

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

## 4. Priorité 1 : améliorer l’existant

Aucune grosse nouveauté avant que ce socle soit fiable.

- **Socle technique** — Améliorations — Secrets retirés, verrouillage optimiste, profil de production, tests, migrations de base · Terminé quand — Annexe corrigée et tests au vert
- **Comptes et rôles** — Améliorations — Limitation des tentatives, révocation des sessions, droits par action · Terminé quand — Un rôle ne voit que ce qui le concerne
- **Clients et livraisons** — Améliorations — Adresses validées, créneaux, contacts, consignes d’accès, doublons évités · Terminé quand — Une tournée se crée sans ressaisie
- **Devis et commandes** — Améliorations — Statuts, versions, commande créée automatiquement (section 8) · Terminé quand — Aucun double enregistrement
- **Missions** — Améliorations — Type de mission, statuts détaillés, détection des conflits · Terminé quand — Aucune double affectation
- **Chauffeurs et véhicules** — Améliorations — Niveaux, documents avec dates d’expiration · Terminé quand — Alerte avant expiration
- **Réclamations** — Améliorations — Matériel manquant, panne, photo, suivi jusqu’à clôture · Terminé quand — Chaque incident a un responsable
- **Feedback** — Améliorations — Note, critères, commentaire, mission liée · Terminé quand — Historique par personne
- **Notifications** — Améliorations — Nouveaux événements (section 11) · Terminé quand — Chaque changement utile est signalé
- **Stockage** — Améliorations — Services, API, écrans · Terminé quand — Réservation fiable du stock

## 5. Acteurs, chauffeurs et rippeurs

### 5.1 Rôles

- **Administrateur** — Peut faire — Comptes, droits, paramètres, journal
- **Manager commercial** — Peut faire — Tarifs, devis, commandes
- **Exploitant** — Peut faire — Missions, affectations, incidents, rapports
- **Gestionnaire de flotte [P]** — Peut faire — Véhicules, documents, amendes, tachygraphe
- **Comptable** — Peut faire — Factures, avoirs, paiements
- **Chauffeur** — Peut faire — Ses missions, preuves, dépenses, rapport, documents
- **Rippeur** — Peut faire — Ses missions et son rapport
- **Client ou donneur d’ordre [H]** — Peut faire — Ses livraisons et factures

### 5.2 Profil et expérience

Deux notions à séparer [P], car un chauffeur peut être débutant et habilité aux véhicules électriques.

- **Niveau** (un seul) : débutant, moyen, confirmé, autonome. Le niveau « crieu » que vous avez cité est à préciser [Q1].
- **Aptitudes** (plusieurs) : longue distance, semi-remorque, véhicule électrique, livraison luxe, opérations.

L’affectation propose les personnes compatibles. Exemple [H] : un débutant ne part pas seul en longue distance. L’exploitant peut forcer avec un motif.

### 5.3 Feedback

- Un chauffeur évalue un autre chauffeur ou un rippeur avec qui il a travaillé.
- Contenu : mission, note, critères (ponctualité, soin, sécurité, relation client), commentaire.
- Visibilité limitée à l’encadrement, avec droit de réponse de la personne évaluée [P].
- Le feedback informe le responsable • il ne change pas seul le niveau [P].

### 5.4 Journée type et heures extra

Arrivée au dépôt → prise du camion → chargement → livraisons → fin. Une mission extra peut ensuite être acceptée volontairement, puis validée par l’exploitant [H]. Le rapport hebdomadaire est prérempli depuis les missions.

## 6. Flotte, conformité et tachygraphe

### 6.1 Véhicules

Fourgons 14, 17 et 20 m³, semi-remorques, véhicules électriques (local). Pour chacun : immatriculation, capacité utile, **PTAC**, carburant ou électrique, assurance, contrôle technique, entretien.

### 6.2 Tachygraphe

L’obligation dépend du **véhicule et du type de transport**, pas seulement de la longueur du trajet.

- **Véhicule de plus de 3,5 t** — Règle — Tachygraphe et carte conducteur en principe obligatoires, hors exemptions
- **Véhicule de plus de 2,5 t jusqu’à 3,5 t, international ou cabotage** — Règle — Obligatoire depuis le 1er juillet 2026
- **Utilitaire de 3,5 t ou moins, trajet uniquement en France** — Règle — Pas visé par cette nouvelle extension

Le logiciel doit :
- enregistrer la carte conducteur (numéro, validité) et alerter avant expiration.
- rappeler le téléchargement de la carte (au plus tous les **28 jours**) et de l’appareil du véhicule (au plus tous les **90 jours**).
- conserver la preuve des téléchargements.
- **bloquer** l’affectation si le véhicule l’exige et que la carte manque ou a expiré.

L’analyse détaillée des temps de conduite est confiée à un outil spécialisé, avec import éventuel [P].

### 6.3 Documents du personnel

Permis, carte conducteur, qualification, visite médicale : un même modèle « document » (type, numéro, expiration, fichier). Un nouveau type s’ajoute sans développement.

## 7. Missions et planification

### 7.1 Types

- **Locale quotidienne** — Particularités — Tournées tous les jours, Île-de-France
- **Longue distance** — Particularités — Destination à 120 km minimum
- **Transfert** — Particularités — Entrepôt client ↔ notre entrepôt ↔ site client
- **Opération spéciale** — Particularités — 1 jour à 1 semaine, gros volume, plusieurs camions en aller-retour
- **Extra** — Particularités — Mission supplémentaire volontaire

### 7.2 Exemple : textile à Paris

Chargement à Lognes ou Pantin. En général 2 camions (variable selon le volume), 1 à 8 points de livraison par camion (boutique ou atelier), une seule marque par camion. Structure réutilisée : `Client → destinations → points de livraison`.

### 7.3 Dimensionnement

- Volume supérieur à la capacité utile : un camion supplémentaire est proposé.
- Aller-retour supérieur à 2 000 km : deux chauffeurs par camion.
- Les seuils (120 km, 2 000 km) sont des **paramètres modifiables**.
- La règle des 2 000 km ne remplace pas les temps de conduite et de repos légaux.

### 7.4 Cycle et preuve de livraison


Planifiée → chargement → en livraison → terminée, en incident ou annulée.

Pour chaque arrêt, appliquer [RG-06](REGLES_METIER.md). La signature du destinataire est exigée pour une livraison réussie. La photo peut compléter la preuve.

Récurrence : ponctuelle, quotidienne ou hebdomadaire, avec date de fin et exceptions.

## 8. Devis, commandes, facturation

**Demande → devis → acceptation → commande → mission → preuve → préfacture → facture → paiement**

- **Devis** — Améliorations — Statuts, validité, versions, tarifs par client, suppléments, indexation gazole, marge prévisionnelle, preuve d’acceptation
- **Commande** — Améliorations — Une seule par devis accepté, référence du donneur d’ordre, génération des missions, suivi réalisé et facturé
- **Facture** — Améliorations — Préfacturation, regroupement par période [H], numérotation continue, avoirs, paiements et relances
- **Électronique** — Améliorations — Plateforme agréée et format structuré (Factur-X, UBL ou CII)

- Une PME doit pouvoir **recevoir** des factures électroniques depuis le 1er septembre 2026 et les **émettre** au plus tard le 1er septembre 2027.
- En transport routier, le délai de paiement est de 30 jours maximum après l’émission.

## 9. Amendes et infractions

### 9.1 Le besoin

Retrouver **qui conduisait quel véhicule à la date et à l’heure de l’infraction**, et ne manquer aucun délai.

### 9.2 Parcours

1. Saisie de l’avis : numéro, date et heure, lieu, immatriculation, type, montant, date d’envoi, scan.
2. L’outil **propose automatiquement le conducteur** à partir des missions et des prises et restitutions du véhicule.
3. Le responsable vérifie les preuves (mission, feuille de prise en charge, télématique).
4. Désignation, contestation ou paiement, avec justificatif.
5. Clôture et notification de la personne concernée.

**Statuts :** reçue → conducteur proposé → vérifiée → désigné / contestée / réglée → clôturée.

Pour que la recherche fonctionne, **chaque utilisation d’un véhicule est enregistrée** (début et fin), même hors mission.

### 9.3 Points légaux

- Pour les infractions concernées (radars notamment), une société doit désigner le conducteur **dans les 45 jours** suivant l’envoi de l’avis (art. L121-6 du code de la route).
- Il faut **désigner avant de payer**. La non-désignation d’une personne morale coûte en principe 675 € (450 € minorée, 1 875 € majorée).
- Alertes [P] : à la saisie, puis 15, 7 et 2 jours avant l’échéance.
- L’employeur ne doit pas retenir une amende sur le salaire : à confirmer avec un juriste avant toute règle de refacturation.
- Données sensibles : accès réservé, durée de conservation limitée.

## 10. Stockage, retours, dépenses, sécurité

**Stockage :** réception, quantités réservées, livrées et disponibles, bons de livraison, contrat (assurance, responsabilité), facturation séparée [H].

**Retours :** refus, dommage, reprise, fin de collection. Cycle : déclaré → en transit → réceptionné → remis en stock ou restitué.

**Dépenses :** carte DKV (gazole, AdBlue, lave-glace), péage, recharge électrique. Chaque dépense indique la personne, la date, le véhicule, la mission, le montant et le justificatif.

**Sécurité véhicule :** verrouillage à distance et alerte danger, via un boîtier télématique du marché [H]. Jamais de coupure ou de verrouillage d’un véhicule en mouvement.

**Réclamations :** véhicule, retard, chauffeur, livraison, matériel manquant, avec priorité, gravité et photo.

**Tableau de bord :** missions du jour, retards, incidents, documents à renouveler, amendes à échéance, coûts, chiffre d’affaires et impayés.

## 11. Notifications et journal des actions

### 11.1 Notifications (système existant)

Pas de messagerie : uniquement des notifications reçues par chaque utilisateur.

- **Planning créé, modifié, annulé (existant)** — Destinataire — Équipe concernée
- **Mission extra proposée ou validée** — Destinataire — Chauffeur, exploitant
- **Incident, panne, alerte danger** — Destinataire — Exploitant
- **Devis accepté** — Destinataire — Commercial, exploitant
- **Document ou carte bientôt expiré** — Destinataire — Personne, gestionnaire
- **Amende reçue ou échéance proche** — Destinataire — Gestionnaire
- **Retour déclaré, écart de stock** — Destinataire — Exploitant
- **Rapport hebdomadaire à remettre** — Destinataire — Chauffeur, rippeur
- **Facture en retard** — Destinataire — Comptable

Prévoir : lu et non lu, lien vers l’objet, priorité, historique. E-mail ou push pour les urgences [P].

### 11.2 Journal des actions

**Est-ce professionnel ? Oui.** Un journal d’audit (« audit trail ») est une pratique courante et attendue dans un logiciel de gestion. Ce n’est pas une norme unique valable partout, mais il répond aux exigences de sécurité, de litige et de comptabilité.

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

## 13. Règles, recette, feuille de route

### 13.1 Règles principales


Le [registre métier](REGLES_METIER.md) centralise RG-01 à RG-08 et les cas limites. Les règles proposées restent séparées jusqu’à validation.

### 13.2 Recette

- **Saisir une amende avec plaque, date, heure** — Résultat attendu — Le bon conducteur est proposé, ou « aucun » est signalé
- **Affecter un chauffeur sans carte valide sur un véhicule soumis au tachygraphe** — Résultat attendu — Refus avec message
- **Modifier un planning** — Résultat attendu — Équipe notifiée et action journalisée
- **Réserver deux fois le même stock en même temps** — Résultat attendu — Le disponible n’est jamais dépassé
- **Accepter un devis deux fois** — Résultat attendu — Une seule commande

### 13.3 Feuille de route [P]

- **1. Stabiliser** — Contenu — Sécurité, tests, journal des actions
- **2. Améliorer l’existant** — Contenu — Section 4, dont stockage et notifications
- **3. Conformité et terrain** — Contenu — Documents, tachygraphe, amendes, rippeurs, preuve de livraison
- **4. Facturation** — Contenu — À livrer avant le 1er septembre 2027 (à avancer si nécessaire)
- **5. Dépenses et retours** — Contenu — DKV, péage, rapport hebdomadaire
- **6. Avancé** — Contenu — Opérations, télématique, tableaux de bord

Les amendes et les documents expirés créent un risque immédiat : en attendant la phase 3, les suivre dans un tableau simple [P].

---

## 14. Formulaire à remplir

Écrivez après « Réponse : ». « Je ne sais pas » est une réponse acceptable.

**Équipe**
1. Que signifie le niveau « crieu » ? Quels niveaux garder ?
Réponse :
2. Qui peut donner un feedback, et qui peut le lire ?
Réponse :
3. Une mission extra doit-elle être validée par un responsable ?
Réponse :
4. L’heure de début est-elle fixe ou variable ?
Réponse :

**Flotte et tachygraphe**

5. Combien de véhicules par catégorie, avec quel PTAC ?
Réponse :
6. Faites-vous des trajets hors de France ?
Réponse :
7. Utilisez-vous déjà un logiciel de tachygraphe ?
Réponse :
8. Avez-vous un boîtier de géolocalisation ou de sécurité ? Lequel ?
Réponse :
9. Autonomie des véhicules électriques et bornes au dépôt ?
Réponse :

**Amendes**

10. Combien d’amendes par mois, et qui les traite ?
Réponse :
11. Les prises et restitutions de véhicule sont-elles notées aujourd’hui ?
Réponse :
12. Qui peut voir les amendes d’un chauffeur ?
Réponse :

**Dépenses**

13. La carte DKV est-elle liée au chauffeur ou au véhicule ? Et le badge de péage ?
Réponse :
14. Import des relevés ou saisie manuelle ?
Réponse :

**Commercial et facturation**

15. Qui facturez-vous : le donneur d’ordre ou le client final ?
Réponse :
16. Facturation par mission, par semaine ou par mois ?
Réponse :
17. Comment est tarifé le stockage ?
Réponse :
18. Taille de l’entreprise, et plateforme agréée choisie ?
Réponse :

**Exploitation**

19. Les retours sont-ils surtout des refus ou des reprises prévues ?
Réponse :
20. Une opération spéciale a-t-elle son propre devis ? Combien de camions au maximum ?
Réponse :

**Projet**

21. Classez vos 3 priorités : amendes, facturation, stock, planning, dépenses, autre.
Réponse :
22. Combien d’utilisateurs, combien de développeurs, quel budget et quelle date souhaitée ?
Réponse :
23. Le logiciel sera-t-il revendu à d’autres sociétés ?
Réponse :

**Validation**

- **Direction** — Nom — ________ · Date — ________ · Signature — ________
- **Exploitation** — Nom — ________ · Date — ________ · Signature — ________
- **Comptabilité** — Nom — ________ · Date — ________ · Signature — ________

---


## 15. Annexe interne — constats historiques à vérifier

Audit de la branche `feature-stock`.

- **Critique :** clés Flickr dans Git (à révoquer et purger de l’historique) • pas de `@Version` • pas de profil de production.
- **Important :** fichier `application-devyml.yml` contradictoire • migration Flyway vide • jetons non révocables • CORS mal configuré par défaut.
- **Qualité :** pas de tests d’intégration, pas de couverture mesurée, CI limitée à une branche, pas de supervision, pas de limitation des tentatives, références basées sur l’horloge, code mort.
- **Si revente :** séparation des données par société, versionnement de l’API, choix de la licence.
