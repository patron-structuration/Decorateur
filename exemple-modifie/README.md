# Patron Décorateur - Exemple modifié (Bordure)

Reprise de l'exemple du cours avec **un nouveau décorateur**.

## Ce qui a été ajouté

| Classe | Rôle dans le patron |
|---|---|
| `DecorateurBordure` *(nouvelle)* | **Décorateur concret** : hérite de `DecorateurFenetre` et ajoute une bordure à la fenêtre |

`App` a été complétée pour tester la bordure seule et combinée avec les autres décorateurs. Les autres classes n'ont pas été modifiées.

## Comment ça fonctionne

```
              Fenetre
                 ^
        ---------+---------
        |                 |
  FenetreSimple    DecorateurFenetre  ---- contient ---->  Fenetre
                          ^
                          |
   CurseurVertical, CurseurHorizontal, AgLuminosite, DmLuminosite, Bordure
```

```java
Fenetre complete = new DecorateurBordure(
                       new DecorateurAgLuminosite(
                           new DecorateurCurseurHorizontal(
                               new DecorateurCurseurVertical(
                                   new FenetreSimple()))));
```

```
App appelle complete.dessiner()
  -> Bordure transmet à AgLuminosite
    -> AgLuminosite transmet à CurseurHorizontal
      -> CurseurHorizontal transmet à CurseurVertical
        -> CurseurVertical transmet à FenetreSimple
           FenetreSimple dessine la fenêtre
        <- CurseurVertical dessine le curseur vertical
      <- CurseurHorizontal dessine le curseur horizontal
    <- AgLuminosite augmente la luminosité
  <- Bordure dessine la bordure
```

## L'intérêt du patron

- Pour ajouter la bordure, il a suffi d'écrire une seule classe. Aucune classe existante n'a été modifiée (principe ouvert/fermé).
- La bordure se combine tout de suite avec tous les décorateurs existants, dans n'importe quel ordre.
- Avec l'héritage seul, il faudrait une classe par combinaison (`FenetreAvecBordure`, `FenetreAvecBordureEtCurseur`, etc.).
