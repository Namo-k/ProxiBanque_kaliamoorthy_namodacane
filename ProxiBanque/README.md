# ProxiBanque

Au départ, je voulais faire une feature complète : Client, Compte, CompteCourant et CompteEpargne. Le conseiller aurait créé le client, modifié ses informations, et associé un compte courant et un compte épargne. Comme il restait peu de temps, j'ai simplifié. Seul le virement est codé, avec une seule classe CompteCourant.

## Ce qui est codé

CompteCourant a un numéro, un solde, une date d'ouverture et un découvert de 1 000 euros.

CompteCourantRepository enregistre et retrouve les comptes.

POST /virements reçoit un VirementRequest (compte source, compte destinataire, montant) et renvoie un VirementResponse avec les deux soldes après le virement.

Le service refuse le virement si le montant est négatif ou nul, si un compte n'existe pas, si le compte vire vers lui-même, ou si le débit dépasse le découvert.

Au démarrage, deux comptes de démo sont créés : le compte 1 avec 500 euros, le compte 2 avec 100 euros.

## Lancer le projet

Dans le dossier du projet, lancer :

    ./mvnw spring-boot:run

On peut aussi lancer la classe ProxiBanqueApplication depuis l'éditeur.

L'application démarre sur http://localhost:8080. Le virement se teste avec POST http://localhost:8080/virements.

____

## Plan de conception (Brouillon)

### Analyse des objets

Une banque est un réseau d'agences.

Une agence a un numéro d'identification de 5 caractères alphanumériques et une date de création. Elle est dirigée par un gérant.

Un client a un nom, un prénom, une adresse, un code postal, une ville et un téléphone. Il peut avoir un compte courant, un compte épargne, et des cartes bancaires.

Un compte bancaire a un numéro de compte, un solde et une date d'ouverture.

Le compte courant a un découvert de 1 000 euros. Le compte épargne a un taux de rémunération de 3 %.

Les cartes bancaires sont la Visa Electron et la Visa Premier.

**UML simplifié :** 

Banque 1—* Agence

Agence 1—1 Gerant

Agence 1—* Conseiller

Conseiller 1—* Client

Client 1—0..1 CompteCourant

Client 1—0..1 CompteEpargne

CompteCourant et CompteEpargne sont des Comptes (hiérarchie)

Client — cartes : Visa Electron, Visa Premier

**Conseiller client**

-> créer, modifier, supprimer et lire les infos du client

-> faire des virements compte à compte

-> simulation de crédit conso ou crédit immo

-> gestion patrimoine (pour client >500.000e) = placement bourse


Audit chaque agence

-> analyse compte de chaque client

| --> vérifie qu’aucun compte particulier découvert > 5000e

| --> vérifie qu’aucun compte entreprise découvert > 50000e


### Plan d'implémentation

1) Créer le projet

Feature 1, virement entre deux comptes bancaires

1) Faire l'objet Conseiller, Client, Compte, CompteCourant, CompteEpargne
2) Faire les méthodes créer le client, modifier le client et lister ses informations dans le conseiller
3) Créer les comptes et pouvoir les associer au client
4) Faire le virement

Feature 2, audit de chaque agence

1) Faire la liste des comptes à découvert
