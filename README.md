# Cryptographie classique en Java

Travaux pratiques de cryptographie classique : trois chiffrements historiques
implémentés en Java, en mode console interactif (saisie au clavier via
`Scanner`). Objectif pédagogique : comprendre les principes, pas protéger de
vraies données — ces algorithmes sont cassés depuis longtemps.

## Les trois programmes

### `CesarEncryption.java` — Chiffrement de César

Chiffrement par substitution monoalphabétique : chaque lettre est décalée
d'un nombre fixe de positions (la clé) dans l'alphabet. Le programme demande
un message et une clé `n > 0`, affiche le message chiffré, puis le déchiffre
en appliquant le décalage inverse.

### `vigenere.java` — Chiffrement de Vigenère

Chiffrement polyalphabétique : un mot-clé est répété le long du message et
chaque lettre du message est décalée selon la lettre correspondante de la clé
(table de Vigenère). Le programme demande la clé et le texte, affiche le
message chiffré puis le message déchiffré.

### `Hill.java` — Chiffrement de Hill (matrice 2×2)

Chiffrement par blocs fondé sur l'algèbre linéaire : le message est découpé
en blocs de 2 lettres, converti en vecteurs et multiplié par une matrice-clé
2×2 modulo 26. Le programme propose un menu chiffrer / déchiffrer, demande
les éléments de la matrice, vérifie sa validité (déterminant inversible
modulo 26) et, pour le déchiffrement, calcule et affiche la matrice inverse.

## Compiler et lancer

Prérequis : un JDK installé (`javac` et `java` dans le PATH).

```bash
javac CesarEncryption.java
java CesarEncryption

javac vigenere.java
java vigenere

javac Hill.java
java Hill
```

Chaque programme est autonome (une seule classe publique, méthode `main`)
et ne dépend d'aucune bibliothèque externe.

## Note

Le nom de chaque classe publique correspond exactement au nom de son fichier
(`CesarEncryption`, `vigenere` en minuscules, `Hill`), condition nécessaire
pour la compilation Java.
