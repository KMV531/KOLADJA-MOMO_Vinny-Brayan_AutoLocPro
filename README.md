# AutoLoc Pro

Système de gestion d'une agence de location de véhicules multi-catégories.

**Module** : XTI310-INFO — Java 1  
**Établissement** : EFREI  
**Auteurs** : KOLADJA Vinny — MOMO Brayan  
**Dépôt** : [Lien du dépôt Git](https://github.com/KMV531/KOLADJA-MOMO_Vinny-Brayan_AutoLocPro.git)

---

## Structure du projet

```
src/
├── interfaces/     Assurable, Maintenable, Reservable
├── vehicules/      Vehicule (abstraite), Voiture, Moto, Utilitaire, VehiculeLuxe, EtatVehicule
├── clients/        Client, Particulier, Entreprise
├── contrats/       ContratLocation
├── agence/         AgenceLocation
├── menu/           MenuPrincipal
└── test/           TestVehicules, TestClients, TestAgence
doc/                Documentation Javadoc générée
```

## Compilation et exécution

```bash
# Compiler
javac -d out -sourcepath src src/menu/MenuPrincipal.java

# Lancer le menu interactif
java -cp out menu.MenuPrincipal

# Générer la Javadoc
javadoc -d doc -sourcepath src -subpackages vehicules:clients:interfaces:contrats:agence:menu
```

## Historique des commits

| Hash | Message |
|------|---------|
| `a189877` | Ajout de la documentation Javadoc |
| `fc5de95` | Étape 6 : menu interactif et finalisation |
| `ad0034b` | Étape 5 : gestion collective de l'agence (ContratLocation, AgenceLocation) |
| `891af31` | Étape 4 : classes abstraites et interfaces (Assurable, Maintenable, Reservable) |
| `1ab21a1` | Étape 3 : héritage et polymorphisme (Voiture, Moto, Utilitaire, VehiculeLuxe, Particulier, Entreprise) |
| `2d7252d` | Étape 2 : ajout de l'encapsulation, des accesseurs et des redéfinitions |
| `56a07d9` | Étape 1 : ajout des classes Vehicule et Client avec leurs 3 constructeurs et classes de test |
| `138eb43` | Création de l'arborescence du projet et du .gitignore |
| `1f55705` | Initial commit |
