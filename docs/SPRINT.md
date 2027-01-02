# DeliverySystem — Sprint et backlog

[Retour au contexte](CONTEXT.md) · Version 3.24 · 1er janvier 2027

**Suivi après push · 1er janvier 2027** — `feature/DS-11-driver-activation` sur [132a154](https://github.com/Ahmeding/dashboard-delivery-system/commit/132a154acfbe1e3deb255c7fed0a8517edb13495). GitHub vérifié et référence Bitbucket alignée selon le journal fourni. Quatre commits et onze fichiers par rapport à `devlop`. [PR nº 6](https://github.com/Ahmeding/dashboard-delivery-system/pull/6) ouverte par Ahmed vers `devlop` et vérifiée, sans fusion. [DS-11 en revue](https://ahmed-bejaoui.atlassian.net/browse/DS-11?focusedCommentId=10011).

**Décision du 1er janvier · [Suivi Jira](https://ahmed-bejaoui.atlassian.net/browse/DS-11?focusedCommentId=10010)** — Reporter à la prochaine séance la correction du doublon numérique 18001 dans ErrorCodes.java. Elle sort du périmètre de la PR DS-11. À la fin de la prochaine tâche Jira (DS-27 prévue), rapprocher ces documents des versions du dépôt et inclure les cinq documents actualisés de `docs/` dans le même commit que la tâche. Contrôler le diff indexé avant le push. Aucun commit documentaire séparé sur DS-11.

## Reprise en une minute

**Bilan du 1er janvier** — Séance commencée à 5 h selon Ahmed. Plus de cinq heures écoulées au dernier contrôle, sans mesure du temps de développement effectif. La première connexion chauffeur fonctionne.

**[DS-27 en cours](https://ahmed-bejaoui.atlassian.net/browse/DS-27?focusedCommentId=10014) · 1er janvier 2027** — Branche `feature/DS-27-delivery-services` issue de `devlop` à `604f5d2`. Le diagnostic de lecture est terminé. La prestation 3 dessert la destination 34 avec deux points du client 29. La prestation 2 dessert la destination 39 avec un point du client 30. La copie de travail examinée à la demande d’Ahmed est l’archive du matin `96b2f36`. Vérifier les fichiers concernés sur la branche avant intégration.

**Précision terrain · 1er janvier** — Plusieurs marques peuvent partager un camion et un lieu de remise. Le client A exige un chauffeur et un rippeur par camion pour la prestation parisienne. Le nombre de véhicules dépend des quantités. Une marque peut desservir plusieurs points. Aucun changement de code ni de base. Voir BUSINESS_RULES.md §7.2 et §8, ARCHITECTURE.md et les tickets DS-27, DS-28 et DS-40.

**DS-27 · Contrôle du propriétaire.** Compilation et test local confirmés par Ahmed sur la branche de travail. DeliveryPointServiceImplTest simule une tentative de transfert du point 1 du client 29 au client 30. Refus avant mapping et sauvegarde. [Résultat Jira](https://ahmed-bejaoui.atlassian.net/browse/DS-27?focusedCommentId=10023) · 1 réussi, aucun échec, aucune erreur, aucun test ignoré. Révision Git des modifications à confirmer.

**DS-27 · Modèle des marques** — Ahmed confirme l’étape Brand, ReceptionMode, DeliveryPoint et BrandRepository. Pas de relevé SQL joint. [Suivi Jira](https://ahmed-bejaoui.atlassian.net/browse/DS-27?focusedCommentId=10025). Dernier relevé Maven de 2 tests réussis sans noms. Les trois scénarios de propriété et de PATCH restent à rapprocher de Surefire.

**Reprise du samedi 2 janvier 2027 · [DS-27](https://ahmed-bejaoui.atlassian.net/browse/DS-27?focusedCommentId=10026)** — Sur `feature/DS-27-delivery-services`, vérifier les fichiers avec `git status -sb`. BrandRequest, BrandResponse, BrandMapper, BrandService, BrandServiceImpl et les ajouts à ErrorCodes ont été proposés. Leur intégration et leur compilation restent à confirmer. Depuis delivery-system-api, compiler avec `.\mvnw.cmd clean compile`. Tester ensuite le refus complet d’une sélection de marques des clients 29 et 30 pour un point du client 29.

**Démonstration visée** — Affecter plusieurs marques du client 29 à un point, relire les associations en base puis refuser une marque du client 30 sans affectation partielle. Vérifier les deux modes de réception et le PATCH sans brandIds. Rapprocher les tests Surefire, compléter la recette Postman et le suivi avant commit et push sur les deux dépôts. DS-28 vient ensuite pour les devis.

**Suite des vérifications · DS-27** — Vérifier les points des clients 29 et 30 puis prévoir un mode de réception par point de la prestation. Aux Galeries Lafayette, chaque marque a son réceptionnaire. Au Bon Marché, le stockiste signe pour les lots regroupés. Vérifier la sauvegarde et la relecture des deux modes. La preuve effective relève de DS-36.

**DS-28** — Forfait par tournée selon le profil de véhicule convenu pour cette prestation textile. Chauffeur et rippeur inclus. Le commercial chiffre les tournées prévues. Pour un renfort facturable sur la même tournée, préciser les moyens inclus, le supplément et son approbateur.

### Cas pilote proposé · Équipage du client A à Paris

Éviter d’étendre DS-27 à la totalité du parcours qualité. Préparer la fiche d’exigence dans le modèle de prestation client. Les étapes suivantes sont des scénarios à valider avec les tickets concernés.

- **DS-27** — Retrouver l’exigence de A à Paris après rechargement. Vérifier qu’elle ne s’applique pas automatiquement à B.
- **DS-28** — Compter le coût interne de chaque équipage sans supplément de main-d’œuvre. Vérifier qu’un troisième camion est compté une seule fois.
- **DS-36** — Tester six remises distinctes à GL Femme, une remise groupée au Bon Marché et un refus partiel sans validation des lots refusés.
- **DS-40** — Détecter l’absence d’un rippeur dans le planning. À l’exécution, distinguer un remplacement valide, un départ incomplet et un départ non contrôlé.
- **Suivi qualité à cadrer** — Afficher les départs conformes, les écarts et les contrôles manquants par prestation. Relier les réclamations pertinentes à DS-48. Préparer un ticket distinct si aucun ticket ne couvre la mesure. Aucun nouveau ticket créé.

### Critères pour terminer DS-27

- [x] Documenter les deux modes de réception et les réponses tarifaires dans BUSINESS_RULES.md.
- [ ] Relire les deux configurations après sauvegarde sans dupliquer les points par marque. Tester aussi un point historique sans mode renseigné.
- [ ] Vérifier sur la branche de travail que le dossier du client conserve les points, adresses, contacts, horaires et contraintes d’accès après rechargement.
- [ ] Reprendre les cas SQL connus. Le client 29 doit retrouver les points 1 et 2 de la destination 34, le client 30 le point 3 de la destination 39. Vérifier l’absence de données étrangères dans les réponses et le refus d’une association étrangère en création et modification.
- [ ] Vérifier le cas multimarque et l’absence de marque pour une collecte. Consigner ce qui fonctionne déjà et ce qui demande du développement.
- [ ] Joindre à Jira une preuve reproductible et la révision testée, puis rapprocher les cinq documents du dépôt avant le commit. Les règles de prix et d’équipage relèvent de DS-28 et DS-40.

### Scénarios de validation proposés

| Ticket | Scénario | Résultat attendu |
|---|---|---|
| [DS-27](https://ahmed-bejaoui.atlassian.net/browse/DS-27?focusedCommentId=10017) | Deux marques au même point, dont une présente aussi dans un atelier | Retrouver les deux liens après rechargement. Refuser un point d’un autre client. |
| [DS-28](https://ahmed-bejaoui.atlassian.net/browse/DS-28?focusedCommentId=10022) | Deux tournées du même VL 20 m³ et une tournée PL | Deux forfaits VL et un forfait PL, quel que soit le nombre de marques. |
| [DS-40](https://ahmed-bejaoui.atlassian.net/browse/DS-40?focusedCommentId=10015) | GL Femme et GL Homme avec deux véhicules simultanés | Pour A, deux chauffeurs et deux rippeurs distincts. Signaler toute affectation incomplète. |

### Limites du travail DS-27

- Confirmer la définition de destination puis tester le filtrage sur les clients 29 et 30, y compris les identifiants imbriqués. Vérifier création et modification avec des points de clients différents. La lecture par client du ZIP utilise `findAll()` et la création recherche une destination par prestation seule.
- Rattachés au backlog existant, DS-46 couvre la récurrence, DS-40 la répartition sur plusieurs véhicules, DS-45 les ensembles tracteur et semi-remorque, DS-54 les biens clients. DS-50 concerne le comptage par activité. Le pilotage d’un événement sur plusieurs jours reste à cadrer séparément.

### Vue du MVP à présenter après chaque tâche

| Parcours restant | Tickets Jira | Résultat métier à démontrer |
|---|---|---|
| Client, prestations, devis et commandes | DS-27 à DS-29 | Reprendre la prestation dans un devis et créer une seule commande après acceptation |
| Missions, planning et livraison | DS-30 à DS-34, DS-36, DS-37 | Affecter les ressources sans conflit, exécuter la tournée et recueillir la preuve |
| Véhicules, réparations et stock | DS-12 à DS-26 | Écarter un véhicule immobilisé et tracer les pièces consommées |
| Contrats et personnel | DS-39 à DS-42 | Vérifier les qualifications, les absences et les contrats avant affectation |
| Facturation et dépenses | DS-35, DS-38, DS-47 | Facturer une fois et suivre les frais de trajet |
| Prestations fixes et événements | DS-46 et cadrage événementiel | Distinguer les occurrences récurrentes des interventions datées d’une opération |
| Stockage client | DS-54 | Retrouver le solde après une restitution partielle, séparément des pièces d’atelier |
| Réclamations et incidents | DS-48 | Suivre un incident jusqu’à sa résolution |

Revoir ces besoins avec le reste du backlog, dont la démonstration complète DS-59. Les statuts Jira ne mesurent pas la quantité de code existant.

### Travaux reportés

- [ ] **Prochaine séance · ErrorCodes.java** — DUPLICATE_DRIVING_LICENSE_EXCEPTION et DELIVERY_DESTINATION_NOT_VALID utilisent 18001. Examiner les usages numériques, choisir une valeur libre et vérifier l’unicité. Ne pas mêler cette correction Java à DS-27.

- [ ] **DS-11 · Postman multi-rôles** — Décision d’Ahmed du 1er janvier. Conserver le script actuel avec `ROLE_DRIVER`. Revoir un autre jour le paramétrage du rôle attendu par profil lors de la recette ADMIN ou MANAGER. Le test chauffeur fonctionne déjà.

### DS-11 · Acquis et critères encore ouverts

**Jira vérifié le 1er janvier 2027.** [DS-11](https://ahmed-bejaoui.atlassian.net/browse/DS-11) est en revue. [DS-6](https://ahmed-bejaoui.atlassian.net/browse/DS-6) reste en cours. La recette complète reste ouverte.

### Acquis à conserver

- [x] Colonnes `driver.operational_active` et `users.activation_pending` ajoutées manuellement sur la base d’Ahmed. Pour une autre base, voir [ARCHITECTURE.md](ARCHITECTURE.md).
- [x] Test de création sans demande d’envoi automatique, activation à la demande et maintien du statut opérationnel inactif. Les 17 tests ciblés ont réussi le 31 décembre. Voir [HISTORY.md](HISTORY.md).
- [x] Copie de référence DS-11 contrôlée le 1er janvier 2027 (`96b2f36`). DriverActivationIT vérifie aussi le maintien de ROLE_DRIVER. Les 17 tests précédents n’ont pas été relancés sur cette copie.

Recette locale du 1er janvier, avant publication de `132a154`, SHA de test non relevé. Refus avant activation (401), email reçu dans Mailpit, activation (204), compte activé confirmé en base, lien réutilisé refusé (400 BAD_TOKEN). Connexion réussie (200), deux jetons reçus et ROLE_DRIVER présent. Les trois contrôles Postman ont réussi.

**Points à surveiller pendant la recette** — Dans `96b2f36`, CanReadOwnMissions autorise ADMIN et MANAGER. MissionSpecification vise `chauffeurVehicleList` alors que MissionVehicle déclare `driverVehicles`. Vérifier le filtrage par chauffeur et les données renvoyées avant d’élargir les droits. Ces constats proviennent de la lecture du code. Aucun résultat HTTP n’a été observé.

**Avant clôture de DS-11** — Rattacher la recette à la révision locale, vérifier les liens expirés et remplacés sans changement de mot de passe et la conservation du statut opérationnel. La correction du doublon est suivie séparément.

**Contrôle manuel MVP** — Vérifier aussi qu’un chauffeur autorisé opérationnellement avant activation conserve cette autorisation après activation. Reporter la conversion en `@ParameterizedTest` après le MVP.

### Angular reporté · DS-10 et socle commun

Conserver [la décision d’architecture](ARCHITECTURE.md). Vérifier les routes publiques d’activation, le fragment du lien reçu dans Mailpit et les autorisations du planning pour `ROLE_DRIVER`. Valider le parcours du navigateur jusqu’au planning avant de clôturer DS-6. Les finitions de l’email peuvent attendre.

- [ ] Définir les couleurs, la typographie et les espacements communs.
- [ ] Préparer les écrans publics et le cadre connecté avec barre latérale rétractable, menu mobile, profil et notifications.
- [ ] Vérifier la navigation au clavier et l’affichage sur ordinateur, tablette et mobile. Contrôler les routes protégées et l’absence de débordement horizontal.

### Suite du lot P0

- **DS-7.** Dans le ZIP, `updateDriverInfo()` appelle `updateRole()`. Séparer l’administration des rôles et les coordonnées. Une modification de téléphone doit laisser les droits inchangés. Vérifier les autorisations côté serveur.
- **DS-8.** `DriverResponse` déclare `rib` et `secuNbr`. Contrôler les réponses réellement sérialisées. Proposer `DriverSummaryResponse`, `DriverDetailsResponse` et `DriverAdministrativeResponse`. Vérifier listes, recherche, détail, export et journal avec des profils différents.
- **DS-9.** Préparer avec Ahmed le premier cas de non-régression sur la modification d’un chauffeur existant. Vérifier l’ID et l’absence de création. Traiter ensuite les champs inchangés, la création, les validations et les erreurs. Écrire un seul test à la fois.

**Cas de contrôle pour DS-7.** Aujourd’hui le formulaire reprend les rôles du GET et les renvoie avec le permis, même si seul le téléphone change. Si un administrateur change les droits entre le GET et le PATCH, vérifier que l’ancien formulaire ne rétablit pas les anciens droits. Le résultat attendu est un nouveau téléphone avec les rôles les plus récents.

Attention au PATCH : `DriverUpdateRequest.roles` porte encore `@NotEmpty`. Avant une validation systématique, définir le comportement des champs omis et séparer les droits dans DS-7. Ne jamais copier de données RH réelles dans Jira.

## 5. Backlog proposé — références locales uniquement

Les propositions suivantes dépassent le périmètre du sprint en cours. Vérifier les correspondances dans Jira avant toute création.

Ces identifiants sont des suggestions de labels pour éviter les doublons. Aucun numéro Jira futur n’est réservé. P0 désigne un risque à traiter en priorité, P1 une capacité opérationnelle et P2 un enrichissement. Découper les lignes trop larges en stories avant création. Garder DS-1 centré sur la fiche et ses corrections.

### Revue globale du 28 décembre — écarts à traiter pour le MVP

| Parcours | Constat historique à revalider | Résultat à vérifier |
|---|---|---|
| Client, prestation et devis | Les écrans et services existent. Les contrôles de modification utilisent en partie le statut transmis par le client. | Contrôler le statut enregistré et figer les prix acceptés. |
| Devis → commande | Aucun lien direct identifié entre `Quote` et `Order`. Les écritures de l’en-tête, des lignes et des totaux n’ont pas de transaction globale visible dans les services. | Deux validations concurrentes produisent une seule commande. Une erreur sur une ligne annule toute l’opération. |
| Commande → missions | `Mission` référence une destination sans lien direct identifié avec la commande. | Retrouver la ligne commandée depuis chaque mission et distinguer le réalisé du reste à planifier. |
| Planning et flotte | Les contrôles de chevauchement existent. La prise en compte des immobilisations pour réparation reste à vérifier. | Refuser un véhicule immobilisé et accepter deux créneaux consécutifs sans chevauchement. |
| Livraison | Les arrêts existent. La preuve signée manque dans `StopPoint`. | Enregistrer réceptionnaire, heure, signature et réserves, ou documenter l’échec avec un motif. |
| Facturation | Aucun module de facture ou de paiement identifié. | Rattacher les prestations réalisées à une facture, éviter la double facturation et suivre le règlement. |
| Frais de trajet | La saisie existe côté mission. Le formulaire dédié `NewExpenseComponent.onSubmit()` est vide. | Vérifier qu’un frais saisi rejoint la bonne mission une seule fois. |
| Réclamations et feedback | Services Java présents, aucun écran dédié repéré. | Rattacher les retours à la mission concernée. |

**Tests dans l’archive (2) du 28 décembre** — Plusieurs classes Java contiennent des tests commentés. Les trois annotations `@Test` actives repérées concernent le statut du chauffeur à l’affectation. Le bilan local plus récent est consigné sous DS-6.

### Proposition initiale du 28 décembre · À réévaluer après chaque push

1. **Stabiliser la fiche** avec DS-6 à DS-9. Garder les correctifs de contrat, les droits et les données confidentielles vérifiables séparément.
2. **Relier les ventes à l’exploitation.** Convertir un devis accepté en commande unique, puis planifier une mission depuis une ligne de commande.
3. **Sécuriser le planning J+1.** Vérifier les disponibilités, les réparations et les affectations avec PLAN-01, PLAN-02 et FLT-02. Tester une mission existante puis une mission locale textile avec deux véhicules.
4. **Livrer et facturer.** Enregistrer la preuve ou le motif d’échec, puis suivre la facturation et le règlement des prestations réalisées.
5. **Suivre les coûts et la qualité.** Relier frais, réparations, rentabilité, réclamations et feedback aux missions réalisées.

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

**Écrans.** Créer le dossier en quatre étapes (identité, profil, permis et compétences, récapitulatif). Prévoir l’activation à la demande. Onglets proposés : synthèse, contrats, documents, compétences, planning, absences, missions, statistiques, évaluations, incidents et historique. Afficher les raisons de blocage en texte.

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
4. Avant chaque push, synchroniser automatiquement le suivi du ticket existant et les documents CONTEXT, SPRINT et HISTORY. Relire le statut et les commentaires après toute écriture. Enregistrer la clé, le lien et le résultat. Éviter les doublons et signaler toute synchronisation en attente.
5. Actualiser ce fichier à chaque séance. Consolider le journal de [HISTORY.md](HISTORY.md) pour garder ce dernier sous 5 000 mots. Remplacer les informations obsolètes et conserver le détail dans Git et Jira. Ne pas y copier de secret, pièce RH ou données personnelles de production.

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

## Réserve de critères de recette V4

Ces critères proviennent du cadrage initial. Ils ne modifient ni le sprint actif ni les priorités Jira. L’annexe historique figure dans [HISTORY.md](HISTORY.md). Les sections 8 et 11.1 sont dans [BUSINESS_RULES.md](BUSINESS_RULES.md).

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

## 13. Règles, recette, feuille de route

### 13.1 Règles principales


Le [registre métier](BUSINESS_RULES.md) centralise RG-01 à RG-08 et les cas limites. Les règles proposées restent séparées jusqu’à validation.

### 13.2 Recette

- **Saisir une amende avec plaque, date, heure** — Résultat attendu — Le bon conducteur est proposé, ou « aucun » est signalé
- **Affecter un chauffeur sans carte valide sur un véhicule soumis au tachygraphe** — Résultat attendu — Refus avec message
- **Modifier un planning** — Résultat attendu — Équipe notifiée et action journalisée
- **Réserver deux fois le même stock en même temps** — Résultat attendu — Le disponible n’est jamais dépassé
- **Accepter un devis deux fois** — Résultat attendu — Une seule commande
