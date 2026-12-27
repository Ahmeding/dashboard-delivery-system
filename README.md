# DeliverySystem

Application de gestion du transport et de la logistique. L’exploitant prépare les tournées du lendemain, affecte les équipes et les véhicules, puis suit les livraisons et les incidents.

## Où commencer

- [Contexte pour ChatGPT et Claude](DeliverySystem-CONTEXT.md) — reprendre le ticket actif, retrouver les chemins du code et préparer le prochain changement.
- [Cahier des charges](docs/CAHIER_DES_CHARGES.md) — comprendre les parcours métier, les modules prévus, les hypothèses et les questions à trancher.
- [Règles métier](docs/REGLES_METIER.md) — vérifier une décision et ses cas limites avant de modifier le code.
- [Tableau des tickets Jira DS](https://ahmed-bejaoui.atlassian.net/issues/?jql=project%20%3D%20DS%20ORDER%20BY%20key%20ASC) — consulter les statuts à jour.

## Organisation du dépôt

Placer ce guide et le contexte à la racine, au même niveau que les deux modules. Conserver les deux autres fichiers dans `docs/`. Si le dépôt contient déjà un README, fusionner les rubriques utiles pour préserver les instructions locales.

- `delivery-system-api/` — API Java 17 et Spring Boot. Vérifier les versions dans `pom.xml` et les profils disponibles avant le démarrage.
- `delivery-dashboard-ui/` — interface Angular 16. Vérifier les scripts dans `package.json` et la configuration de l’API avant de régénérer le client.
- `docs/` — spécifications et règles de référence. L’annexe technique du cahier est réservée à l’équipe.

## Reprendre une session avec une IA

Donner accès aux documents et à la révision concernée, sans secrets ni données RH réelles. Utiliser ce message de départ.

> Lis DeliverySystem-CONTEXT.md et applique ses consignes. Vérifie la révision du code et l’état de Jira si tu y as accès. Résume les écarts et propose une première action vérifiable. À la fin de la séance, consolide le contexte dans le même fichier, sous 5 000 mots. Si tu ne peux pas l’enregistrer, fournis la copie complète à remplacer.

## Exemple de vérification métier

Une tournée se termine à 10 h et la suivante débute à 10 h. RG-03 autorise cet enchaînement. Vérifier ensuite les documents et les autres contraintes de la mission. Pour isoler le contrôle de chevauchement, rejouer le scénario avec un départ à 09 h 59 et vérifier le refus.

## Avant de terminer une évolution

- [ ] Relier la modification au ticket et à la règle concernés.
- [ ] Vérifier le scénario principal et un cas limite. Indiquer les tests non exécutés.
- [ ] Si l’API change, comparer la réponse HTTP, OpenAPI et le client Angular régénéré.
- [ ] Actualiser les documents concernés et remplacer la synthèse de reprise.
- [ ] Relire les différences Git et vérifier qu’aucun secret ni justificatif personnel n’est inclus.

Git conserve les révisions. Jira conserve l’historique des tâches. Une mise à jour du contexte nécessite une session avec accès en écriture ou le remplacement manuel du fichier.
