# Patron Décorateur - Exemple du cours

## Le but du patron

- Ajouter dynamiquement des responsabilités à un objet.
- Offrir une alternative souple à l'héritage pour étendre un comportement.
- Éviter de créer une classe pour chaque combinaison (`FenetreAvecCurseurVertical`, `FenetreAvecCurseurEtLuminosite`, etc.).

## Les rôles dans l'exemple

| Rôle | Classe | Explication |
|---|---|---|
| Composant | `Fenetre` | Déclare `dessiner()` et `decrire()` |
| Composant concret | `FenetreSimple` | La fenêtre de base, sans décoration |
| Décorateur | `DecorateurFenetre` | Est une `Fenetre` et contient une `Fenetre` à laquelle il transmet les appels |
| Décorateurs concrets | `DecorateurCurseurVertical`, `DecorateurCurseurHorizontal`, `DecorateurAgLuminosite`, `DecorateurDmLuminosite` | Ajoutent chacun un comportement |
| Client | `App` | Emboîte les décorateurs autour d'une fenêtre simple |

## Comment ça fonctionne

```
              Fenetre
                 ^
        ---------+---------
        |                 |
  FenetreSimple    DecorateurFenetre  ---- contient ---->  Fenetre
                          ^
                          |
   CurseurVertical, CurseurHorizontal, AgLuminosite, DmLuminosite
```

1. Le décorateur hérite de `Fenetre` : on peut donc le passer partout où une `Fenetre` est attendue, y compris dans un autre décorateur.
2. Le décorateur reçoit une `Fenetre` dans son constructeur et la garde en attribut.
3. Quand on appelle `dessiner()`, le décorateur transmet d'abord l'appel à la fenêtre qu'il contient, puis ajoute son propre comportement.

```java
Fenetre decoree = new DecorateurAgLuminosite(
                      new DecorateurCurseurHorizontal(
                          new DecorateurCurseurVertical(
                              new FenetreSimple())));
```

```
App appelle decoree.dessiner()
  -> AgLuminosite transmet à CurseurHorizontal
    -> CurseurHorizontal transmet à CurseurVertical
      -> CurseurVertical transmet à FenetreSimple
         FenetreSimple dessine la fenêtre
      <- CurseurVertical dessine le curseur vertical
    <- CurseurHorizontal dessine le curseur horizontal
  <- AgLuminosite augmente la luminosité
```

L'appel descend jusqu'à la fenêtre simple, puis chaque décorateur ajoute son comportement en remontant.
