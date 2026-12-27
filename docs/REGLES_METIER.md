# DeliverySystem — Règles métier

[Accueil](../README.md) · [Contexte](../DeliverySystem-CONTEXT.md) · [Cahier des charges](CAHIER_DES_CHARGES.md)

Ce registre conserve les identifiants du cahier V4. Les exemples décrivent les résultats attendus. L’implémentation et l’exécution des tests restent à vérifier. Les décisions explicites d’Ahmed précisent RG-03 et RG-06.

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

Pour déclarer un arrêt livré, enregistrer le nom du réceptionnaire, l’heure, sa signature et les éventuelles réserves. Une photo seule ne valide pas la livraison. Documenter toute exception future avant de l’activer.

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
