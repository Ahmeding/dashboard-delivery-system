# DeliverySystem — Règles métier

[Retour au contexte](CONTEXT.md) · Version 3.22 · 1er janvier 2027

## 3. Produit et règles métier

L’exploitant prépare aujourd’hui les tournées de demain. Il doit identifier les personnes, véhicules et équipements compatibles, comprendre les exclusions, publier le planning et traiter les imprévus. Conserver les missions longue distance existantes pendant l’ajout des tournées locales, transferts et opérations événementielles.

### Besoins confirmés et critères de recette proposés · 1er janvier 2027

Les exemples décrivent les opérations communiquées par Ahmed. La dernière colonne indique comment tester le résultat attendu. Elle ne constitue pas un compte rendu de tests exécutés.

| Domaine | Besoin métier | Vérification proposée |
|---|---|---|
| DS-27 · Dossier client | Après acceptation du client, enregistrer ses points dans leurs destinations avec adresse, contact, horaires et contraintes d’accès. | Rouvrir le dossier et retrouver les données. Refuser un point étranger au client. |
| DS-27 · Marques | Une marque appartient à un seul client. Un client ayant une activité de distribution de marques en gère une ou plusieurs. Un point ne peut recevoir que les marques de son client. Une marque peut desservir plusieurs boutiques et ateliers. Plusieurs marques peuvent arriver sur un même site. | Retrouver les marques de GL Femme et les autres sites de l’une de ces marques sans dupliquer l’adresse pour chaque lot. |
| DS-40 · Client A | À Paris, un chauffeur et un rippeur sont exigés par camion. Le nombre de camions varie avec la charge. | Affecter un camion à GL Femme et un autre à GL Homme au même horaire. Signaler l’absence du second rippeur. Accepter le chargement de plusieurs marques si les capacités le permettent. |
| DS-40 · Client B | Deux camions dans l’exemple, plusieurs boutiques et ateliers, plusieurs marques. | Répartir les quantités par arrêt sans perte ni double comptage. Ne pas appliquer automatiquement les exigences du client A. |
| DS-28 · Prix | Le prix peut être commun à tous, négocié, lié à la gamme, à l’activité ou à la distance. | Vérifier un forfait commun avec plusieurs marques, un prix kilométrique et un enlèvement de déchets du bâtiment sans marque. Conserver le prix accepté. |
| DS-46 · Planning | Permettre les prestations fixes et occasionnelles. | Déplacer une occurrence sans changer les suivantes. Conserver une mission ponctuelle indépendante. |
| Événementiel | Une opération peut durer un jour, trois jours, une ou trois semaines. | Sur trois semaines, planifier séparément installation et reprise. Laisser libres les créneaux intermédiaires sauf réservation continue explicite. |
| DS-54 · Dépôt | Accepter la garde de meubles ou marchandises d’un client. | Enregistrer une entrée sans imposer de tournée. Vérifier la restitution partielle et le solde de chaque client. |

### Exigences, chiffrage et qualité de service

**Besoin confirmé le 1er janvier.** Les exigences dépendent du client et de la prestation. Elles doivent orienter la préparation des ressources, le chiffrage du devis et la mesure du service rendu. Les modalités ci-dessous sont proposées pour validation.

| Étape | Exemple de contrôle pour A à Paris | Preuve attendue |
|---|---|---|
| Engagement | Un chauffeur et un rippeur par camion, y compris si plusieurs marques partagent le véhicule | Fiche de prestation applicable à la date du devis |
| Chiffrage | Pour deux véhicules simultanés, prévoir deux chauffeurs et deux rippeurs. Chiffrer le temps de chacun et le coût des véhicules, sans compter deux fois une charge déjà incluse. | Détail du coût estimé et tarif de vente accepté, avec son unité |
| Planning | Détecter un camion sans rippeur et le cas d’un même rippeur réservé simultanément sur deux camions | Affectations datées et contrôle des disponibilités |
| Réalisation | Vérifier les présences réelles à chaque départ, y compris les remplacements | Équipage constaté, date, auteur et justificatif ou motif de l’écart |
| Suivi | Comparer les résultats par client, prestation et période. Relier les écarts à une action, un responsable et une échéance si nécessaire. | Départs conformes, non conformes et non vérifiés, avec accès au détail |

**Indicateur proposé.** Compter une fois chaque départ réalisé soumis à l’exigence, indépendamment du nombre de marques. Exclure les départs annulés. Sur dix départs, huit conformes, un écart et un non vérifié donnent 80 % de conformité démontrée et 90 % de couverture des contrôles. Ne pas traiter l’absence de preuve comme une conformité ou un manquement établi. Afficher « sans objet » en l’absence de départ applicable. Les valeurs sont illustratives, aucun objectif contractuel n’est fixé.

**Tarif.** Pour A à Paris, intégrer le coût de chaque équipage au calcul interne. Chauffeur et rippeur sont inclus dans le forfait. Un écart opérationnel seul ne déclenche ni facturation ni pénalité automatique.

### Décisions de terrain du 1er janvier 2027

| Sujet | Réponse métier | Application proposée |
|---|---|---|
| Q1 · DS-27 et DS-36 | Chaque marque a son réceptionnaire aux Galeries Lafayette. Au Bon Marché, un stockiste signe pour plusieurs marques. | Un arrêt peut avoir plusieurs remises. Relier chaque preuve aux seuls lots concernés. |
| Q2 · DS-28 | Forfait par tournée selon le véhicule convenu. | Distinguer VL 20 m³, PL, semi-remorque, fourgon 17 m³, fourgon 1 m³ (volume indiqué à vérifier avant paramétrage) et van. |
| Q3 · DS-28 | Forfait pour le camion multigamme décrit. | Ne pas cumuler les tarifs par marque. |
| Q4 · DS-28 et DS-40 | Un camion supplémentaire est facturable. | Préciser son prix et qui autorise le supplément. Vérifier les moyens déjà inclus avant validation. |
| Q5 · DS-28 | Chauffeur et rippeur inclus dans le prix. | Suivre leurs coûts pour chaque camion sans les refacturer séparément. |

**Exemple de calcul HT.** Deux tournées du même VL 20 m³ et une tournée PL donnent deux fois le forfait VL 20 m³ plus une fois le forfait PL. Les marques et signatures ne multiplient pas le tarif. Pour plusieurs véhicules sur une même tournée, vérifier le périmètre du forfait et le supplément validé. Éviter de compter le même renfort comme supplément et comme tournée distincte.

### Registre unique à maintenir

Ce fichier sert de registre des règles métier. Garder les identifiants stables, relier chaque règle à son ticket et à sa vérification. La présence d’une règle dans la V4 ne prouve pas son implémentation.

## RG-01 — Accepter un devis une seule fois

Figer les données du devis accepté et lui associer une seule commande. Si deux utilisateurs valident simultanément le même devis, une seule commande doit exister après les deux requêtes. Vérifier également une nouvelle tentative après une interruption réseau.

## RG-02 — Corriger une facture émise

Préserver la facture originale et rattacher la correction à un avoir. Pour une facture de 500 € et une correction de 50 €, retrouver la facture de 500 € et l’avoir de 50 € dans l’historique.

## RG-03 — Éviter les doubles affectations

Contrôler chaque personne et chaque véhicule sur le créneau demandé. Utiliser des intervalles de début inclus et de fin exclue. Deux créneaux se chevauchent si `débutA < finB && débutB < finA`.

- Une première mission de 06 h à 10 h autorise un départ à 10 h pour ce seul contrôle.
- Un départ à 09 h 59 bloque l’affectation de la même ressource.
- En modification, exclure l’affectation éditée de la comparaison. Deux réservations concurrentes incompatibles ne peuvent pas être confirmées ensemble.
- Vérifier séparément le repos, le temps de transfert et la disponibilité opérationnelle.

## RG-04 — Vérifier les documents nécessaires

Exiger les permis, catégories et documents applicables à la mission. Si la carte conducteur est requise et manque ou a expiré, refuser l’affectation et préciser le document concerné. Si la carte est facultative, son absence seule ne bloque rien.

**À arbitrer** — Cas d’un document qui expire entre le départ et le retour. Définir aussi qui contrôle les justificatifs et comment dater la vérification.

## RG-05 — Dimensionner l’équipe longue distance

Au-delà de 2 000 km aller-retour, prévoir deux chauffeurs par camion. Ce seuil métier est paramétrable. La classification longue distance repose sur une autre mesure, la distance jusqu’à destination, avec un seuil proposé de 120 km inclus.

- À 2 000 km exactement, le seuil de renfort ne s’applique pas.
- À 2 001 km avec deux camions, prévoir quatre chauffeurs.
- Évaluer indépendamment les contraintes de conduite et de repos.

## RG-06 — Justifier le résultat d’un arrêt

Pour chaque remise, enregistrer les lots, le nom du réceptionnaire, l’heure, sa signature et les éventuelles réserves. Une photo seule ne valide pas la livraison. En cas de refus partiel, conserver les lots acceptés et identifier les refusés avec leur motif. Déclarer l’arrêt entièrement livré seulement lorsque tous les lots attendus sont acceptés avec preuve.

En cas d’échec, exiger un motif et conserver un statut distinct. Un destinataire absent avec motif renseigné compte comme échec documenté. Un arrêt sans signature et sans motif reste à traiter.

## RG-07 — Confirmer le conducteur d’une amende

Chercher les affectations à partir de la plaque, de la date et de l’heure. Afficher le candidat ou signaler l’absence de correspondance. En cas d’ambiguïté, demander une vérification. Même avec un seul candidat, attendre une confirmation humaine et tracer la décision.

## RG-08 — Préserver le journal des actions

Conserver chaque entrée d’origine. Pour corriger une erreur, ajouter une entrée liée avec l’auteur, la date et l’action. Vérifier que l’entrée initiale reste consultable après correction. Écarter les secrets et les pièces personnelles du journal.

## Propositions à valider avant attribution d’un numéro RG

- **Flotte · FLT-02** — Une immobilisation de 08 h à 12 h bloque une tournée à 10 h. À 12 h, exiger la confirmation de remise en service. Une panne sans fin connue reste bloquante. Une intervention sans immobilisation laisse le véhicule disponible sous réserve des autres contrôles.
- **Équipements · EQ-01** — Réserver les quantités de matériel réutilisable sur un créneau et décompter séparément les consommables. Si le dernier transpalette est demandé simultanément, confirmer une seule réservation.
- **Planning J+1 · PLAN-03** — Après publication, signaler toute nouvelle indisponibilité, identifier les missions touchées et contrôler le remplaçant avant confirmation.

## Entretien du registre

Conserver chaque identifiant. Lors d’un arbitrage, préciser la décision, sa date, le ticket Jira vérifié et un exemple de recette. Ajouter le chemin du test lorsqu’il existe. Garder les anciennes formulations dans Git.

**Décisions et limites.** Ahmed accepte les créneaux contigus. Utiliser des intervalles semi-ouverts et vérifier séparément les autres contraintes, dont le repos. La V4 évoque aussi une photo comme preuve. Garder la signature comme référence et faire valider les exceptions. Les seuils de 120 km à destination et de 2 000 km aller-retour sont paramétrables dans la cible V4. Les obligations de transport et de conservation doivent être validées avant paramétrage.

## Première connexion du chauffeur · DS-6

- Le manager crée une fiche sans choisir de mot de passe. Le chauffeur demande un lien depuis « Première connexion ». Aucun envoi automatique à la création. Prévoir un lien temporaire à usage unique et refuser les liens expirés, utilisés ou remplacés. Distinguer activation et réinitialisation.

### Affectation avant la première connexion · Décision MVP

Le responsable d’exploitation peut affecter un chauffeur autorisé à travailler même si son compte attend encore son activation, sous réserve des contrôles habituels de disponibilité, de permis et de compatibilité. L’attente d’activation seule ne bloque pas la planification. L’avertissement informatif est prévu pour l’interface et reste à vérifier lors de son intégration.

| Situation du chauffeur | Résultat attendu |
|---|---|
| Autorisé à travailler, activation en attente | Affectation possible. Prévenir l’exploitant que le chauffeur ne peut pas encore consulter son planning. |
| Non autorisé à travailler, compte activé | Affectation refusée. |
| Première activation du compte | L’autorisation opérationnelle existante est conservée, qu’elle soit active ou inactive. |

Les indicateurs de connexion et de disponibilité sont décrits dans [ARCHITECTURE.md](ARCHITECTURE.md).

## Décisions ouvertes, dans l’ordre utile

1. Pour le champ `secuNbr`, quel format accepter à la création et comment traiter une ancienne fiche à 13 chiffres ?
2. Qui approuve les compétences, les absences et les dérogations internes ?
3. Quelles compétences sont impératives par activité ? Quels niveaux conserver et comment migrer les anciennes valeurs ?
4. Qui autorise la remise en service ? Quelles options de sécurité et marges d’accès appliquer par véhicule et par site ?
5. Qui valide les extras, quelles exceptions à la signature sont admises et quelles données alimentent les indicateurs ?

## Parcours et besoins issus de la V4

Ces besoins servent à préparer la recette. [H] indique une hypothèse, [P] une proposition et [Q n] une question du formulaire. Les décisions du [MVP](CONTEXT.md) et les règles RG ci-dessus priment. Le portail client reste hors du MVP. Toute dérogation liée au niveau d’expérience reste à arbitrer. Les mentions réglementaires, montants, dates et durées sont repris pour mémoire et nécessitent une validation avant utilisation.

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

### 7.1 Activités confirmées le 1er janvier 2027

Après acceptation du client logistique, enregistrer ses points de livraison. Chaque point appartient à une destination, qui peut regrouper plusieurs points. Un client peut desservir plusieurs marques. Exemple donné par Ahmed, un même client dessert six points Gucci, huit YSL et sept Bottega Veneta à Paris. La définition exacte du périmètre d’une destination reste ouverte (DS-27).

Les missions peuvent être fixes ou occasionnelles. Distinguer les activités locales et longue distance, les opérations événementielles et les ressources mobilisées (VL, PL, tracteur avec semi-remorque). Les horaires, lieux, volumes et particularités des opérations Fnac et Nature & Découvertes restent à recueillir. Le transport de plusieurs marques dans un camion est confirmé. Les restrictions éventuelles dépendent de la prestation.

### Exemples de missions

- **Locale quotidienne** — Particularités — Exemple de tournée fixe en Île-de-France
- **Longue distance** — Particularités — Destination à 120 km minimum
- **Transfert** — Particularités — Entrepôt client ↔ notre entrepôt ↔ site client
- **Opération spéciale** — Particularités — Durée variable, par exemple un jour, trois jours, une ou trois semaines. Pas de plafond métier confirmé. Plusieurs rotations possibles
- **Extra** — Particularités — Mission supplémentaire volontaire

### 7.2 Exemple : textile à Paris

**Client A · Paris.** Le nombre de véhicules dépend des quantités. Sur cette prestation, chaque camion doit avoir un chauffeur et un rippeur. Un camion peut desservir les Galeries Lafayette Femme avec cinq ou six marques et un autre les Galeries Lafayette Homme avec plusieurs marques. Ce sont deux points opérationnels dans cet exemple. Prévoir une remise par marque aux Galeries Lafayette.

**Client B · Paris.** Deux camions dans l’exemple, plusieurs marques réparties entre boutiques et ateliers. Une marque peut être livrée à plusieurs points. Ne pas déduire les exigences d’équipage de B à partir de celles de A.

**Portée.** Des départs de Lognes ou Pantin et des tournées de un à huit points ont été cités. Ce ne sont pas des plafonds universels. Vérifier la capacité et les contraintes de chaque tournée. Voir DS-27 et DS-40.

### 7.3 Dimensionnement

- Volume supérieur à la capacité utile : un camion supplémentaire est proposé.
- Aller-retour supérieur à 2 000 km : deux chauffeurs par camion.
- Les seuils (120 km, 2 000 km) sont des **paramètres modifiables**.
- La règle des 2 000 km ne remplace pas les temps de conduite et de repos légaux.

### 7.4 Cycle et preuve de livraison


Planifiée → chargement → en livraison → terminée, en incident ou annulée.

Pour chaque arrêt, appliquer RG-06 ci-dessus. La signature du destinataire est exigée pour une livraison réussie. La photo peut compléter la preuve.

Récurrence : ponctuelle, quotidienne ou hebdomadaire, avec date de fin et exceptions.

## 8. Devis, commandes, facturation

### Tarifs confirmés et arbitrages ouverts · DS-28

Un forfait peut s’appliquer quels que soient le client et la marque. D’autres prix sont négociés sur mesure ou calculés selon la distance. La catégorie commerciale peut distinguer haut et moyen de gamme. Une activité comme l’enlèvement de déchets du bâtiment ou de la décoration peut avoir un tarif particulier sans marque. Un site regroupant plusieurs marques peut accueillir plusieurs gammes.

Pour le cas textile décrit, appliquer les décisions Q2 à Q5. Pour les autres prestations, préciser l’unité, les moyens inclus et les conditions du contrat. Aucun montant ni ordre de priorité général entre tarifs n’est confirmé.


**Parcours transport · Demande → devis → acceptation → commande → mission → preuve → préfacture → facture → paiement**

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

**Stockage client confirmé · DS-54.** La société garde au dépôt des meubles ou articles confiés par un client. Distinguer ces biens des pièces de l’atelier. Rattacher la garde au client. À préciser avec Ahmed, unité de facturation, dépôt et emplacements, durée, restitution partielle, assurance et preuve de remise.

**Recette proposée.** Recevoir dix chaises, en réserver trois, en remettre deux parmi ces trois. Il en reste huit au dépôt, dont une réservée et sept disponibles. Refuser une nouvelle réservation de huit. Un transfert pour livraison doit conserver la trace de la sortie et du résultat de la livraison.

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

Le journal des actions est détaillé dans [ARCHITECTURE.md](ARCHITECTURE.md). Les scénarios de recette transversaux figurent dans [SPRINT.md](SPRINT.md).

## 14. Questions initiales et validation métier

Formulaire initial vierge. Avant de solliciter une réponse, vérifier les décisions déjà consignées. Dater chaque nouvelle réponse et la relier à la règle concernée.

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
