# GRASP Patterns - Démo Expert, Creator, Controller

![Java](https://img.shields.io/badge/Java-21%2B-orange)
![Patterns](https://img.shields.io/badge/Patterns-GRASP-green)

Une démonstration pratique et exécutable des patterns **GRASP** (General Responsibility Assignment Software Patterns) à travers un système de gestion de commandes pour une pizzeria.

## Objectif

Ce projet démontre l'application concrète de trois patterns GRASP fondamentaux : **Expert**, **Creator** et **Controller**. À travers un cas d'usage simple — une pizzeria qui gère des commandes — chaque classe illustre une responsabilité unique et clairement attribuée selon les principes de conception orientée objet.

L'objectif est pédagogique : comprendre **qui** fait **quoi** et **pourquoi** dans une architecture bien conçue.

## Patterns implémentés

| Pattern | Classe(s) responsable(s) | Rôle |
|---------|--------------------------|------|
| **Expert** | `Article` | Calcule son propre prix total (prix × quantité − réduction) |
| **Expert** | `Commande` | Calcule le total TTC (somme des articles + TVA) |
| **Creator** | `CommandeFactory` | Crée les commandes avec numérotation centralisée |
| **Creator** | `Client` | Crée les articles qu'il commande |
| **Controller** | `CommandeService` | Traite tous les événements système (validation, paiement, rapports) |


## Architecture

Main (Vue) → CommandeService (Controller) → Commande (Expert) → Article (Expert)
                            ↓
                     CommandeFactory (Creator)
                            ↓
                       Client (Creator)

- **Le Main** orchestre l'affichage et ne contient **aucune logique métier**
- **Le CommandeService** est le point d'entrée unique pour tous les traitements
- **Chaque classe** possède exactement les données dont elle a besoin pour remplir sa responsabilité


## Structure du projet

grasp_presentation/

├── src/main/java/com/groupeisi/

│   ├── Article.java            # Pattern EXPERT

│   ├── Client.java             # Pattern CREATOR

│   ├── Commande.java           # Pattern EXPERT

│   ├── CommandeFactory.java    # Pattern CREATOR

│   ├── CommandeService.java    # Pattern CONTROLLER

│   └── Main.java               # Point d'entrée (vue console)

└── README.md


##  Exécution

### Prérequis

- **Java 11** ou supérieur
- Un IDE (IntelliJ IDEA, Eclipse, VS Code) ou un terminal

### Avec un IDE

1. Cloner le projet
2. Ouvrir le dossier dans l'IDE
3. Exécuter Main.java

### En ligne de commande


javac com/groupeisi/*.java
java com.groupeisi.Main

## Scénario de démonstration

Le programme simule **3 clients** qui passent commande :

| Client | Commande | Articles commandés | Total TTC |
|--------|----------|--------------------|-----------|
| Marie Dupont | CMD-1 | Margherita ×2, Pepperoni ×1, Coca-Cola ×3 | 52,35€ (TVA 20%) |
| Jean Martin | CMD-2 | Quatre Fromages ×1, Eau ×2 | 18,90€ (TVA 20%) |
| Sophie Leroy | CMD-3 | Salade César ×2, Jus d'orange ×1 | 23,21€ (TVA 5,5%) |

### Étapes exécutées

1. **Création** des commandes via la Factory (Creator)
2. **Ajout** des articles par les clients (Creator)
3. **Calcul** automatique des prix par les articles et commandes (Expert)
4. **Validation** de chaque commande par le service (Controller)
5. **Paiement** avec vérification du montant (Controller)
6. **Rapport final** des ventes avec total, moyenne et nombre de commandes (Controller)
7. **Résumé** des patterns appliqués

## Pourquoi ces patterns ?

### EXPERT (Information Expert)

**Principe :** attribuer une responsabilité à la classe qui possède les données nécessaires pour l'exécuter.

**Avantage :** pas de calculs baladeurs dans des classes qui n'ont pas les données. L'encapsulation est respectée, le couplage est réduit.

**Dans ce projet :** Article est le seul à connaître son prix unitaire, sa quantité et sa réduction — c'est donc lui qui calcule son prix. Commande possède la liste d'articles et le taux de TVA - c'est elle qui calcule le total.


### CREATOR

**Principe :** une classe B crée une classe A si B contient, agrège, enregistre ou utilise étroitement A.

**Avantage :** la création est centralisée là où elle a du sens métier. Pas de new éparpillés dans tout le code.

**Dans ce projet :** CommandeFactory centralise la numérotation des commandes. Client crée ses propres articles car il est responsable de ce qu'il commande.


### CONTROLLER

**Principe :** créer une classe dédiée pour traiter les événements du système, séparée de l'interface utilisateur.

**Avantage :** la logique métier est isolée et réutilisable. Changer l'interface (console → web → mobile) ne touche pas au contrôleur.

**Dans ce projet :** CommandeService gère la validation, le paiement et les rapports. Le Main ne fait qu'appeler ces méthodes - il ne contient aucune règle métier.


## Stack technique

- **Java 21**
- **Maven** (optionnel, pour la gestion des dépendances)
- Aucun framework - Java standard pour une démo épurée



## Auteur

**Jean-Léon KABOBI** - Étudiant en Génie Logiciel - Groupe ISI


*Si ce projet vous a aidé à comprendre les patterns GRASP, n'hésitez pas à lui donner une étoile !*
