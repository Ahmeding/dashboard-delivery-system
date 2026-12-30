# DeliverySystem — Règles métier

[Retour au contexte](CONTEXT.md) · Version 3.4 · 30 décembre 2026

## 3. Produit et règles métier

L’exploitant prépare aujourd’hui les tournées de demain. Il doit identifier les personnes, véhicules et équipements compatibles, comprendre les exclusions, publier le planning et traiter les imprévus. Conserver les missions longue distance existantes pendant l’ajout des tournées locales, transferts et opérations événementielles.

### Registre unique à maintenir

Ce fichier sert de registre des règles métier. Garder les identifiants stables, relier chaque règle à son ticket et à sa vérification. La présence d’une règle dans la V4 ne prouve pas son implémentation.

- **RG-01** — Un devis accepté est figé et produit une seule commande. · Une seconde validation ne crée aucun doublon.
- **RG-02** — Une facture émise est figée. Une correction passe par un avoir. · La facture initiale reste intacte.
- **RG-03** — Une personne ou un véhicule ne peut avoir deux affectations qui se chevauchent. · 06 h–10 h puis 10 h–13 h acceptées pour ce contrôle. Un début à 09 h 59 bloque.
- **RG-04** — Les permis et documents requis doivent être valides à la date de mission. · Vérifier aussi la politique d’expiration en cours de trajet.
- **RG-05** — Au-delà de 2 000 km aller-retour, prévoir deux chauffeurs par camion. · À 2 000 km exactement, ce seuil seul ne déclenche rien. À 2 001 km, deux camions nécessitent quatre chauffeurs.
- **RG-06** — Clôture avec preuve ou motif d’échec. · Signature du destinataire pour une livraison réussie selon Ahmed. Échec motivé enregistré séparément.
- **RG-07** — Un humain confirme le conducteur proposé pour une amende. · La suggestion seule ne valide rien.
- **RG-08** — Le journal des actions est non modifiable. · Une correction ajoute une entrée et préserve l’original.

**Décisions et limites.** Ahmed accepte les créneaux contigus. Utiliser des intervalles semi-ouverts et vérifier séparément les autres contraintes, dont le repos. La V4 évoque aussi une photo comme preuve. Garder la signature comme référence et faire valider les exceptions. Les seuils de 120 km à destination et de 2 000 km aller-retour sont paramétrables dans la cible V4. Les obligations de transport et de conservation doivent être validées avant paramétrage.

## Première connexion du chauffeur · DS-6

- Le manager crée une fiche sans choisir de mot de passe. Le chauffeur demande un lien depuis « Première connexion ». Aucun envoi automatique à la création. Prévoir un lien temporaire à usage unique et refuser les liens expirés, utilisés ou remplacés. Distinguer activation et réinitialisation.

Les indicateurs de connexion et de disponibilité sont décrits dans [ARCHITECTURE.md](ARCHITECTURE.md).

## Décisions ouvertes, dans l’ordre utile

1. Pour le champ `secuNbr`, quel format accepter à la création et comment traiter une ancienne fiche à 13 chiffres ?
2. Qui approuve les compétences, les absences et les dérogations internes ?
3. Quelles compétences sont impératives par activité ? Quels niveaux conserver et comment migrer les anciennes valeurs ?
4. Qui autorise la remise en service ? Quelles options de sécurité et marges d’accès appliquer par véhicule et par site ?
5. Qui valide les extras, quelles exceptions à la signature sont admises et quelles données alimentent les indicateurs ?
