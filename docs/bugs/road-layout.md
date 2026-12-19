# Bug — Type de ville organique refusé

**Trouvé par :** Djamel Eddine Benaros

**Corrigé par :** Djamel Eddine Benaros

**Commit de la correction :** La correction initiale n'a pas
fait l'objet d'un commit séparé.

**Commit du test de non-régression :** `da18dbb`

## Symptôme

Pendant le développement de la question 15, les tests de génération de la carte échouaient. Le programme refusait le type de ville organique.

## Étapes pour reproduire

1. Utiliser la valeur `city.roadLayout = organique` dans le fichier de configuration.
2. Utiliser l'ancienne condition contenant `organic` dans la méthode `readRoadLayout()`.
3. Lancer les tests de `SettingsTest`.

## Résultat attendu / obtenu

- Attendu : le programme accepte le type de ville organique.
- Obtenu : une exception `IllegalArgumentException` est déclenchée.

## Recherche

En regardant le message d'erreur et la trace d'exécution dans IntelliJ, j'ai identifié la méthode `readRoadLayout()` à la ligne 120 de `Settings.java`.

## Cause

La condition utilisait le mot `organic` en anglais, alors que le fichier de configuration utilisait `organique` en français.

## Correction

J'ai remplacé `organic` par `organique` dans la condition. Le programme accepte maintenant les deux types de ville : organique et damier.

## Test de non-régression

J'ai ajouté le test `organicRoadLayoutIsAccepted()` dans `SettingsTest.java`.

Ce test crée un fichier de configuration temporaire contenant le type de ville organique et vérifie que cette valeur est acceptée.

Pour vérifier le test, j'ai reproduit temporairement le bug après sa correction initiale.

- Avant correction : 6 tests échoués et 1 réussi.
- Après correction : 7 tests réussis sur 7.

Ce test permet de détecter le problème si la même erreur revient dans le futur.!
Image:![apres-correction-bug.png](apres-correction-bug.png)
Image:![avant-correction-bug.png](avant-correction-bug.png)