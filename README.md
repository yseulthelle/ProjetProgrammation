# PROJET PAA - Organisation des chambres pour un voyage de groupe

## Partie 1

### Présentation du projet
Ce programme permet de configurer un groupe de personnes, de leur attribuer des chambres en tenant compte de leurs préférences et de calculer le coût d'une affectation, qui correspond au nombre de personnes jalouses.

### Exécution du programme
La méthode main se trouve dans la classe Main (fichier Main.java), appartenant au package up.mi.jgm.Partie1.
Pour compiler le programme depuis le dossier contenant les fichiers Java : 
javac -encoding UTF-8 -d bin *.java
Pour exécuter le programme : 
java -cp bin up.mi.jgm.Partie1.Main

### Fonctionnalités implémentées 
- Création d'un groupe de 1 à 26 personnes
- Ajout de relations symétriques entre les personnes
- Saisie et validation des préférences de chaque personne
- Vérification que toutes les préférences sont renseignées
- Génération automatique d'une affectation naïve des chambres
- Échange manuel des chambres entre deux personnes
- Calcul et affichage du nombre de personnes jalouses
- Affichage des affectations après chaque action
- Gestion des erreurs de saisie : personnes inexistantes, préférences incorrectes, doublons, choix de menu invalides et saisies de mauvais type

### Tests réalisés
Le programme a été compilé et exécuté avec succès. Plusieurs tests manuels ont été réalisés afin de vérifier les affectations, les échanges de chambres, le calcul du nombre de personnes jalouses et la gestion des saisies incorrectes.

### Fonctionnalités manquantes
Toutes les fonctionnalités demandées pour la partie 1 ont été implémentées. Aucun problème bloquant n'a été constaté lors des tests réalisés.
Les fonctionnalités spécifiques à la partie 2 ne sont pas encore implémentées.
