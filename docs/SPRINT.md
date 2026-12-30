# DeliverySystem — Sprint et backlog

[Retour au contexte](CONTEXT.md) · Version 3.4 · 30 décembre 2026

## Reprise en une minute

**Ticket actif — [DS-6 · Première connexion du chauffeur](https://ahmed-bejaoui.atlassian.net/browse/DS-6).** L’envoi asynchrone après validation de la transaction est testé. Le 28 décembre à 18 h 43, Ahmed a obtenu 16 tests réussis, dont 7 pour `AccountAccessServiceIT`.

**Dernière archive examinée** — `dashboard-delivery-system-fix-DS-2-driver-update (2).zip` · `1822380805f8c0e44592695767e920ac7928d3de`. Les tests locaux plus récents ne figurent pas tous dans cette archive.

**Prochaine action** — Vérifier sur la révision locale le parcours « Première connexion » depuis Angular jusqu’à la connexion effective du chauffeur. Relever le premier blocage, en vérifiant notamment les routes REST et le traitement du lien reçu.

### Vérification du 30 décembre

[DS-11](https://ahmed-bejaoui.atlassian.net/browse/DS-11) est la sous-tâche Spring Boot de DS-6. Lors de la consultation de Jira, DS-11 était à faire et DS-6 en cours. Les [résultats des tests](HISTORY.md) concernent la révision testée le 28 décembre.

- [ ] Créer une fiche sans envoi automatique et vérifier le refus de connexion avant activation.
- [ ] Demander le lien depuis Angular et comparer les routes de l’API avec le lien reçu dans Mailpit.
- [ ] Définir le mot de passe, se connecter puis vérifier le refus du même lien.
- [ ] Consigner la révision et les résultats des contrôles, y compris les liens expirés ou remplacés.

### DS-6 — Activation à la demande

Voir le [parcours attendu](BUSINESS_RULES.md) et les [indicateurs du compte](ARCHITECTURE.md).

- **Périmètre MVP** — Vérifier l’API, les écrans Angular et le parcours complet avant clôture. Les finitions HTML de 12C peuvent attendre si le lien en texte brut fonctionne.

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

| Parcours | Constat dans le ZIP (2) | Résultat à vérifier |
|---|---|---|
| Client, prestation et devis | Les écrans et services existent. Les contrôles de modification utilisent en partie le statut transmis par le client. | Contrôler le statut enregistré et figer les prix acceptés. |
| Devis → commande | Aucun lien direct identifié entre `Quote` et `Order`. Les écritures de l’en-tête, des lignes et des totaux n’ont pas de transaction globale visible dans les services. | Deux validations concurrentes produisent une seule commande. Une erreur sur une ligne annule toute l’opération. |
| Commande → missions | `Mission` référence une destination sans lien direct identifié avec la commande. | Retrouver la ligne commandée depuis chaque mission et distinguer le réalisé du reste à planifier. |
| Planning et flotte | Les contrôles de chevauchement existent. La prise en compte des immobilisations pour réparation reste à vérifier. | Refuser un véhicule immobilisé et accepter deux créneaux consécutifs sans chevauchement. |
| Livraison | Les arrêts existent. La preuve signée manque dans `StopPoint`. | Enregistrer réceptionnaire, heure, signature et réserves, ou documenter l’échec avec un motif. |
| Facturation | Aucun module de facture ou de paiement identifié. | Rattacher les prestations réalisées à une facture, éviter la double facturation et suivre le règlement. |
| Frais de trajet | La saisie existe côté mission. Le formulaire dédié `NewExpenseComponent.onSubmit()` est vide. | Vérifier qu’un frais saisi rejoint la bonne mission une seule fois. |
| Réclamations et feedback | Services Java présents, aucun écran dédié repéré. | Rattacher les retours à la mission concernée. |

**Tests dans l’archive** — Plusieurs classes Java contiennent des tests commentés. Les trois annotations `@Test` actives repérées concernent le statut du chauffeur à l’affectation. Le bilan local plus récent est consigné sous DS-6.

### Ordre de travail proposé pour le MVP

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
4. Si une écriture est demandée, relire chaque ticket modifié, enregistrer sa clé, son lien et son statut réels. En cas d’échec, laisser le brouillon en attente. Ne jamais inventer un lien ou une transition.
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
