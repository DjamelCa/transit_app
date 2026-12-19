# Rapport de projet — CarNBus

## Partie A — Expérimentation

### 1. Méthodologie

Nous avons expérimenté les différents scénarios de CarNBus afin d'étudier les effets de la capacité des bus, du nombre d'Uber, de la densité de la ville et de la demande des clients.

Les simulations ont été exécutées à la vitesse ×16, généralement jusqu'à 16 h passées. Les résultats ont été relevés directement dans le tableau de bord et dans la console IntelliJ.

### 2. Fiche d'expérience

| Scénario | Heure | Attente totale | File Uber | Bus FULL | Attente moyenne (min) | Trajet (min) | Prix moyen |
|---|---|---:|---:|---:|---:|---:|---:|
| defaut | 16:12 | 40 | 2 | 1 | 28,7 | 90,9 | 6,51 $ |
| sans-uber | 16:16 | 49 | 0 | 2 | 28,9 | 102,7 | 3,50 $ |
| flotte-uber (5) | 16:34 | 152 | 140 | 0 | 53,8 | 120,9 | 10,59 $ |
| flotte-uber (20) | 16:18 | 18 | 7 | 0 | 25,5 | 68,5 | 12,83 $ |
| terminus-populaires | 16:18 | 41 | 3 | 0 | 26,5 | 88,2 | 6,40 $ |
| ville-dense | 16:18 | 39 | 3 | 1 | 29,5 | 99,1 | 5,41 $ |
| grande-ville | 16:42 | 95 | 1 | 0 | 25,5 | 96,4 | 4,45 $ |
| stress-test | 16:25 | 956 | 707 | 0 | 13,1 | 81,3 | 5,36 $ |
| equilibre | 16:49 | 15 | 3 | 0 | 12,1 | 61,7 | 5,87 $ |

Les heures de relevé ne sont pas exactement identiques. Certaines simulations étaient en pause au moment de la capture, ce qui explique pourquoi leur rythme moteur n'a pas été retenu.

### 3. Performances des cartes

| Scénario | Nœuds | Arêtes | Lignes | Essai 1 | Essai 2 | Moyenne |
|---|---:|---:|---:|---:|---:|---:|
| defaut | 811 | 917 | 7 | 250 ms | 278 ms | 264 ms |
| ville-dense | 1178 | 1430 | 7 | 258 ms | 303 ms | 280,5 ms |
| grande-ville | 901 | 1021 | 8 | 255 ms | 265 ms | 260 ms |
| stress-test | 2303 | 2619 | 14 | 302 ms | 277 ms | 289,5 ms |

### 4. Questions de discussion

#### Scénario defaut

À 16 h 12, 340 clients sur 401 sont arrivés à destination. Il reste 40 clients en attente et un bus plein. La file Uber contient seulement deux clients.

Les files jaunes apparaissent notamment aux arrêts desservis par plusieurs lignes. Les correspondances peuvent concentrer les clients. Une seule mesure ne permet cependant pas de confirmer une stabilisation définitive des files.

#### Scénario gros-bus

Augmenter la capacité des bus permet de réduire le risque qu'un client ne puisse pas monter dans un bus plein.

Cependant, une capacité élevée ne réduit pas nécessairement le temps entre deux passages. Un bus de 40 places régulièrement à moitié vide peut représenter un mauvais investissement si sa capacité n'est pas utilisée.

Les essais de capacité montrent que l'absence de bus pleins ne garantit pas l'absence de clients en attente. Il faut observer les files sur une durée plus longue pour déterminer une capacité minimale stable.

#### Scénario plus-de-bus

Augmenter le nombre de bus par ligne réduit normalement le temps entre deux passages. À capacité totale identique, plusieurs petits bus peuvent donc être plus efficaces qu'un nombre réduit de gros bus.

La capacité permet de transporter davantage de clients à chaque passage, tandis que la fréquence réduit directement le temps d'attente.

#### Scénario sans-uber

Sans Uber, le prix moyen descend à 3,50 $, contre 6,51 $ dans notre expérience par défaut.

Cependant, la durée moyenne du trajet augmente de 90,9 à 102,7 minutes. Deux bus sont pleins et 49 clients attendent.

La disparition des Uber réduit les possibilités de déplacement. Dans ce scénario, les clients hors réseau ne sont plus générés, ce qui empêche de mesurer directement leur désavantage.

#### Scénario flotte-uber

Nous avons testé plusieurs quantités d'Uber en conservant une proportion de 60 % de clients hors réseau.

| Nombre d'Uber | Clients dans la file Uber |
|---:|---:|
| 5 | 140 |
| 8 | 90 |
| 10 | 49 |
| 12 | 24 |
| 15 | 11 |
| 20 | 7 |

Avec 20 Uber, la file d'attente diminue de 95 % par rapport à la flotte de cinq véhicules.

À 18 h 16, la file contient neuf clients. Cela suggère que 20 Uber permettent de maintenir une file relativement stable dans les conditions expérimentées.

Le seuil n'est pas nécessairement proportionnel à la demande, car les Uber doivent aussi se déplacer jusqu'aux clients avant de les transporter.

#### Scénario correspondances-cheres

Lorsque le coût estimé d'une correspondance passe à 30 minutes, le planificateur peut favoriser les trajets comportant moins de changements de ligne.

Un trajet géographiquement plus long peut alors être préféré à un trajet comportant plusieurs correspondances.

Cela montre que le coût perçu d'un déplacement dépend aussi de l'attente et des changements de véhicule, et pas uniquement de la distance.

#### Scénario terminus-populaires

Lorsque 90 % des clients en bus se dirigent vers les terminus, la demande devient déséquilibrée.

Nous avons observé 41 clients en attente, aucun bus plein et une durée moyenne de trajet de 88,2 minutes.

Une société de transport pourrait adapter les fréquences et les horaires selon la direction de la demande. Nos relevés ne permettent toutefois pas de confirmer le taux d'occupation des bus pendant leur retour.

#### Scénario ville-dense

La distance minimale entre les intersections passe de 150 à 100 pixels.

Le nombre de nœuds augmente de 811 à 1178, soit une augmentation de 45,3 %. Le nombre d'arêtes augmente également de 55,9 %.

Le temps de chargement moyen passe de 264 à 280,5 ms.

Le moteur atteint 320,4 ticks/s, ce qui correspond pratiquement à la cible de 320 ticks/s. La durée moyenne des trajets atteint 99,1 minutes.

#### Scénario grande-ville

La carte possède 901 nœuds, 1021 arêtes et huit lignes de bus.

Malgré les bus de 40 places, 95 clients sont en attente et aucun bus n'est plein. La capacité ne semble donc pas être le principal problème à cet instant.

Pour mesurer la qualité de la desserte, il faudrait considérer la couverture du réseau, la fréquence des passages et le temps moyen d'attente.

#### Scénario stress-test

Le scénario contient 2303 nœuds, 2619 arêtes, 14 lignes de bus, 112 bus et 40 Uber.

À 16 h 25, 8319 clients ont été générés et 6724 sont arrivés à destination.

Le moteur maintient 319,9 ticks/s sur les 320 demandés. Cependant, la file Uber contient 707 clients et le client le plus ancien attend depuis 605 minutes.

Le tri des demandes par les Uber représente une source potentielle de ralentissement. L'accumulation des clients peut aussi augmenter la consommation de mémoire. Un profilage serait nécessaire pour confirmer ces hypothèses.

### 5. Scénario personnalisé : equilibre

Notre scénario personnalisé cherche à améliorer l'équilibre entre l'offre de transport et la demande.

| Indicateur | defaut | equilibre |
|---|---:|---:|
| Clients en attente | 40 | 15 |
| Bus FULL | 1 | 0 |
| Attente moyenne | 28,7 min | 12,1 min |
| Trajet porte-à-porte | 90,9 min | 61,7 min |
| Prix moyen | 6,51 $ | 5,87 $ |

L'attente moyenne diminue de 57,8 % et la durée moyenne des trajets diminue de 32,1 %.

Ces résultats suggèrent que notre scénario personnalisé améliore la qualité du transport dans les conditions testées.

### 6. Limites du modèle

#### Absence de circulation

Tous les véhicules roulent à la même vitesse. Le modèle ne représente donc pas les embouteillages.

Cela peut sous-estimer la durée réelle des trajets.

Une amélioration serait d'adapter la vitesse de chaque tronçon selon le nombre de véhicules présents.

#### Absence de marche à pied

Les clients hors réseau utilisent un Uber pour tout leur trajet, même lorsqu'un arrêt de bus est proche.

Cela peut surestimer la demande d'Uber.

Une amélioration serait de permettre aux clients de marcher jusqu'à un arrêt.

#### Trajets non modifiables

Les clients choisissent leur trajet au départ et ne peuvent plus le modifier.

Un client peut donc rester longtemps bloqué devant des bus pleins.

Une amélioration serait de recalculer son itinéraire lorsque son attente dépasse une certaine durée.

#### Attribution des Uber

Chaque Uber recherche individuellement un client proche. Les clients éloignés peuvent donc attendre très longtemps.

Le stress-test illustre ce problème avec une attente maximale observée de 605 minutes.

Une amélioration serait d'utiliser un système centralisé d'attribution ou de donner une priorité aux clients qui attendent depuis longtemps.

#### Tarifs fixes

Les tarifs ne changent pas selon la demande.

Le modèle ne représente donc pas la tarification dynamique des services de transport.

Une amélioration serait d'ajuster les tarifs Uber selon la longueur de la file d'attente.

### 7. Conclusion

Les expériences montrent que la capacité, la fréquence des bus et le nombre d'Uber influencent fortement la qualité du transport.

Notre scénario personnalisé equilibre présente des résultats encourageants concernant le temps d'attente et la durée des trajets.

Le moteur conserve également de bonnes performances dans les scénarios complexes testés. Toutefois, les limites du modèle et le nombre réduit de mesures empêchent de généraliser directement ces résultats à une véritable ville.

Partie B — Exploration du code
## Partie B — Exploration du code

### 1. Model — Les données de la ville

**Question 1**

La classe `CityMap` utilise un tableau à deux dimensions `int[][] neighbors`. Chaque indice correspond à l'identifiant d'un nœud et contient un tableau avec les identifiants de ses voisins.

La méthode `buildAdjacency()` fonctionne en deux passes :

1. Compter le nombre de voisins de chaque nœud pour créer des tableaux de la bonne taille.
2. Remplir les tableaux avec les identifiants des voisins.

Pour trouver les voisins d'un nœud, il suffit d'accéder à `neighbors[id]`.

L'utilisation de `int[][]` plutôt que `List<List<Integer>>` permet de réduire la consommation de mémoire et d'éviter la conversion des `int` en objets `Integer`.

La complexité temporelle et mémoire de la construction est de O(V + E), où V représente le nombre de nœuds et E le nombre d'arêtes.

**Question 2**

L'absence de setters et l'utilisation de `List.copyOf()` empêchent la modification des listes de la carte après sa construction.

Le paquetage `ui` profite de cette immutabilité. L'interface graphique utilise la carte sur le thread EDT (`AWT-EventQueue-0`), tandis que le moteur l'utilise sur le thread `simulation-engine`.

Les deux threads peuvent donc lire la même carte sans avoir besoin de verrou. Cependant, les tableaux de voisins restent modifiables en Java et ne doivent pas être modifiés après leur construction.

**Question 3**

- Un arrêt est une intersection desservie par au moins une ligne de bus. Il est reconnu avec `isStop(id)`.
- Un arrêt de correspondance est un arrêt desservi par au moins deux lignes de bus. Il est reconnu avec `isTransferStop(id)`.
- Un terminus est le premier ou le dernier nœud d'une ligne de bus. Il est reconnu avec `terminals().contains(id)`.

Un terminus peut également être un arrêt de correspondance.

**Question 4 — Expérience avec le débogueur**

J'ai lancé le scénario par défaut en mode Debug dans IntelliJ et placé un point d'arrêt à la fin du constructeur de `CityMap`.

J'ai obtenu les résultats suivants :

- Nombre de nœuds : 811.
- Valeur de `neighbors[0].length` : 5.
- Degré du nœud 0 : 5.

Le nœud 0 possède donc cinq voisins dans le graphe de la ville.
### 2. Settings — Les réglages Partie B

**Question 1**


**Question 2**



**Question 3 — Expérience**



### 3. Graph — Dijkstra générique

**Question 1**

Dans `ShortestPath.find()`, la `PriorityQueue` permet de traiter en premier le nœud ayant le coût cumulé le plus faible. Chaque entrée est représentée par un record `Entry<N>` contenant un nœud et son coût depuis le départ. La méthode `queue.poll()` récupère et retire l'entrée la moins coûteuse.

**Question 2**

Une entrée périmée est une entrée pour laquelle un chemin moins coûteux a été découvert après son insertion dans la file.

Par exemple, si un nœud est accessible avec un coût de 5, puis qu'un meilleur chemin de coût 2 est découvert, l'ancienne entrée de coût 5 devient périmée.

Dans `ShortestPath.find()`, la condition `head.cost() > cost.get(head.node())` permet d'ignorer ces entrées.

Cette méthode évite de rechercher et de supprimer une entrée particulière dans la file de priorité, une opération qui pourrait coûter O(n).

**Question 3**

Nous avons utilisé Alt + F7 dans IntelliJ sur la méthode `ShortestPath.find()` et trouvé trois utilisations.

| Méthode | Nœud | Coût d'un pas |
|---|---|---|
| `Roads.fastestRoute()` | Nœud du réseau routier | Une minute simulée par tronçon |
| `TripPlanner.planByBus()` | Paire (arrêt, ligne), représentée par un `Boarding` | Temps de déplacement et d'arrêt, ou temps estimé de correspondance |
| `BusLinePlanner.drawCandidate()` | Intersection | Longueur de la route multipliée par une pénalité de réutilisation |

Dans `Roads.steps()`, chaque déplacement vers un voisin coûte 1.

Dans `BusNetwork.addRides()`, le coût est calculé avec `(i - previousIndex) + DWELL_MINUTES`. Dans `BusNetwork.addTransfers()`, le coût d'un changement de ligne correspond à `transferMinutes`.

Dans `BusLinePlanner.steps()`, le coût est calculé avec `length * (1 + REUSE_PENALTY * usage)`, où la pénalité vaut 3.0. Cela favorise les routes qui ne sont pas déjà utilisées par d'autres lignes.

**Question 4**

La complexité temporelle de `ShortestPath.find()` est O((V + E) log(V + E)), où V représente le nombre de nœuds et E le nombre de pas du graphe.

Les accès aux HashMap coûtent O(1) en moyenne. Les insertions et les retraits dans la PriorityQueue sont logarithmiques. Comme plusieurs entrées peuvent correspondre au même nœud, la file peut contenir des entrées périmées.

Pour un graphe simple, cette complexité peut être exprimée sous la forme O((V + E) log V).

### 4. Trip — Les trajets

**Question 1**

Un `Boarding` est un record contenant deux entiers : `stop` et `line`. Il représente un arrêt sur une ligne de bus particulière.

Il est nécessaire de représenter une paire (arrêt, ligne) plutôt qu'un simple arrêt pour distinguer les déplacements sur une même ligne des changements de ligne.

Par exemple, si l'arrêt 15 est desservi par les lignes 3 et 7, `Boarding(15, 3)` et `Boarding(15, 7)` sont deux nœuds différents. Passer de l'un à l'autre représente une correspondance dont le coût est `transferMinutes`.

**Question 2**

La méthode `TripPlanner.toRides()` transforme une liste de `Boarding` en une liste de `BusRide`.

Elle conserve le début de la course dans `rideStart` et parcourt les nœuds du chemin. Lorsqu'elle détecte un changement de ligne, elle crée un `BusRide` pour terminer la course précédente et commence une nouvelle course. Après la boucle, elle ajoute la dernière course.

Par exemple, pour le chemin suivant :

- Boarding(1, 3)
- Boarding(2, 3)
- Boarding(5, 3)
- Boarding(5, 7)
- Boarding(8, 7)

Le résultat est :

- BusRide(3, 1, 5)
- BusRide(7, 5, 8)

Le client effectue donc une correspondance à l'arrêt 5.

**Question 3**

L'interface `Ride` est déclarée `sealed` pour limiter ses implémentations aux deux types de courses autorisés : `BusRide` et `UberRide`.

Dans la méthode `Snapshot.view(Customer c)` du paquetage `engine`, un switch traite ces deux types :

```java
return switch (c.currentRide()) {
    case BusRide ride -> new CustomerView(
        c.id(), ride.from(), CustomerView.Mode.BUS,
        ride.line(), c.waitingSince());
    case UberRide ride -> new CustomerView(
        c.id(), ride.from(), CustomerView.Mode.UBER,
        0, c.waitingSince());
};
```

Grâce à l'interface sealed, le compilateur sait que tous les types possibles sont traités. Il n'est donc pas nécessaire d'ajouter un cas default.

**Question 4**

La classe `Fares` conserve les montants en cents dans des variables de type `long` pour éviter l'accumulation des erreurs d'arrondi liées au type `double`.

Par exemple, en Java, 0.1 + 0.2 donne 0.30000000000000004 avec des double, alors que 10 + 20 donne exactement 30 cents avec des long.

La méthode `cents()` convertit les dollars en cents avec `Math.round(dollars * CENTS_PER_DOLLAR)`.

La méthode `uberRideCents()` calcule le prix d'une course Uber selon sa durée et arrondit la partie variable au cent avant de l'ajouter au prix de base.

### 5. Agent — Les agents et la concurrence

**Question 1**

Le bus utilise deux variables pour se déplacer sur sa ligne : `index`, qui représente sa position dans la liste des nœuds, et `direction`, qui vaut 1 à l'aller et -1 au retour.

Dans `update()`, le bus attend la fin de son temps d'arrêt avant d'appeler `departToNextNode()`.

Cette méthode vérifie si `index + direction` dépasse les limites de la liste. Si c'est le cas, elle inverse la direction avec `direction = -direction`.

Par exemple, pour une ligne de cinq nœuds, si index vaut 4 et direction vaut 1, le prochain indice serait 5. Le bus inverse alors sa direction et repart vers l'indice 3.

La méthode `movement.step()` fait avancer le bus et, lorsqu'un tronçon est terminé, son indice est mis à jour.

**Question 2**

Le client possède quatre états :

- WAITING : le client attend un véhicule.
- ASSIGNED : un Uber a réservé le client.
- IN_TRANSIT : le client est dans un véhicule.
- ARRIVED : le client a terminé son trajet.

Diagramme des transitions :

```text
WAITING ── tryClaim() ──> ASSIGNED
   │                         │
   │ tryToBoard()            │ pickedUp()
   │                         │
   └──────> IN_TRANSIT <─────┘
                 │
                 │ finishRide()
                 │
                 ├──> ARRIVED (trajet terminé)
                 │
                 └──> WAITING (course suivante)
```

Pour un trajet en bus, le client contrôle sa montée avec `tryToBoard()` et sa descente avec `getOffAtLastStop()`.

Pour un trajet en Uber, c'est l'Uber qui appelle `tryClaim()` depuis `claimNearestRequest()`, puis `pickedUp()` et `droppedOff()` depuis `arrive()`.

La méthode `finishRide()` détermine si le client est arrivé à sa destination finale ou s'il doit attendre une autre course.

**Question 3**

Les classes `Bus` et `Uber` utilisent la composition plutôt que l'héritage. Elles possèdent chacune un attribut `private final Movement movement`.

La classe `Movement` centralise les déplacements, la vérification des nœuds voisins, la progression entre deux nœuds et le calcul des coordonnées interpolées.

Cette approche évite la duplication du code sans imposer une classe mère `Vehicle`. Les deux agents peuvent conserver des comportements différents : le bus suit une ligne fixe, tandis que l'Uber recherche des clients et calcule ses itinéraires dynamiquement.

**Question 4**

La méthode `Bus.tryBoard()` utilise un `AtomicInteger` et une boucle avec `compareAndSet()` pour éviter les problèmes de concurrence.

Sans cette protection, deux clients pourraient lire simultanément un compteur de 29 passagers dans un bus de 30 places. Les deux constateraient qu'une place est disponible et pourraient être acceptés, alors qu'il ne reste qu'une seule place.

Avec `compareAndSet(29, 30)`, un seul thread réussit. L'autre recommence la boucle, lit la nouvelle valeur de 30 et retourne false.

La boucle garantit ainsi que la capacité du bus est respectée, même lorsque plusieurs clients essaient de monter simultanément.

La méthode `alight()` utilise également une opération atomique, `decrementAndGet()`, pour libérer une place.

**Question 5**

Deux Uber peuvent essayer de réserver le même client pendant un même tick.

La méthode `Customer.tryClaim()` utilise :

```java
return state.compareAndSet(State.WAITING, State.ASSIGNED);
```

L'état du client est stocké dans un `AtomicReference<State>`.

Un seul Uber peut réussir la transition atomique de WAITING vers ASSIGNED. Si un deuxième Uber tente de réserver le même client, son opération échoue, car l'état n'est plus WAITING.

Dans `Uber.claimNearestRequest()`, l'Uber qui échoue continue de rechercher un autre client.

Sans cette protection, deux Uber pourraient prendre en charge le même client.

**Question 6**

`VehicleView` et `CustomerView` sont des records immuables contenant uniquement les informations nécessaires à l'interface graphique.

`VehicleView` contient notamment le type du véhicule, sa position actuelle et précédente, son nombre de passagers, sa capacité et sa disponibilité.

`CustomerView` contient l'identifiant du client, son nœud d'attente, son mode de transport, sa ligne et le tick depuis lequel il attend.

La méthode `Snapshot.capture()` récupère ces informations à la fin d'un tick. Les listes sont ensuite protégées contre les modifications avec `List.copyOf()`.

L'interface graphique ne lit donc pas directement les objets mutables `Bus`, `Uber` ou `Customer`. Elle utilise une photographie cohérente et immuable du monde, ce qui évite les lectures concurrentes d'un état en cours de modification.

### 6. Metrics — Les compteurs concurrents

**Question 1**

L'opération `long++` n'est pas atomique. Elle se décompose en trois étapes : lire la valeur actuelle, ajouter 1 et enregistrer la nouvelle valeur.

Par exemple, si deux threads lisent simultanément un compteur qui vaut 100, ils peuvent tous les deux calculer 101 et enregistrer cette valeur. Le résultat final sera 101 au lieu de 102.

Une incrémentation est donc perdue. C'est une condition de concurrence (race condition).

**Question 2**

La classe `Metrics` utilise des `LongAdder` plutôt que des `AtomicLong`, car plusieurs threads mettent à jour les compteurs simultanément.

Un `AtomicLong` utilise une seule valeur partagée, tandis qu'un `LongAdder` peut répartir les mises à jour sur plusieurs cellules afin de réduire la contention entre les threads.

La méthode `sum()` additionne ensuite ces cellules. Elle ne garantit pas une photographie atomique pendant des modifications concurrentes, mais cela convient à la simulation puisque les statistiques sont récupérées à la fin du tick.

Un `AtomicLong` serait préférable lorsqu'une opération atomique doit être effectuée sur une valeur unique, par exemple pour conserver le plus long temps d'attente avec `accumulateAndGet()`.

**Question 3 — Expérience pratique**

J'ai exécuté les tests `MetricsRaceTest` et `BoardingRaceTest` dans IntelliJ.

| Test | Résultat | Durée |
|---|---|---|
| MetricsRaceTest original | Réussi | 99 ms |
| BoardingRaceTest original | Réussi | 125 ms |
| MetricsRaceTest avec un long | Échec | 103 ms |
| MetricsRaceTest après restauration | Réussi | 119 ms |

Le test `MetricsRaceTest` utilise huit threads qui effectuent chacun 100 000 itérations, soit un total attendu de 800 000 arrivées.

J'ai temporairement remplacé le compteur `LongAdder delivered` par un simple `long` et remplacé `delivered.increment()` par `delivered++`.

Le test a échoué à la ligne 44 de `MetricsRaceTest.java`, sur l'assertion suivante :

```java
assertEquals(expected, metrics.delivered());
```

Résultats observés :

- Nombre d'arrivées attendu : 800 000.
- Nombre d'arrivées obtenu : 443 706.
- Nombre d'incrémentations perdues : 356 294.
- Pourcentage de pertes : 44,54 %.

Cette expérience démontre que l'utilisation d'un simple long provoque des pertes de mises à jour lorsque plusieurs threads modifient simultanément le compteur.

J'ai ensuite restauré le fichier `Metrics.java` avec Git et relancé le test. Celui-ci a réussi en 119 ms, confirmant que le LongAdder corrige le problème observé.

La modification temporaire n'est pas destinée à être conservée dans le projet.

### 7. Engine — Le moteur de simulation

**Question 1 — Les quatre phases d'un tick**

La méthode `Simulation.tick()` comporte quatre phases :

1. Les bus avancent séquentiellement sur le thread du moteur. Les bus présents aux arrêts sont ensuite actualisés.
2. Les Uber agissent en parallèle avec `parallelStream()` et essaient de réserver les clients disponibles.
3. Les clients sont traités en parallèle. Tous les clients qui doivent descendre sont traités avant ceux qui souhaitent monter.
4. Le moteur retire les clients arrivés, crée de nouveaux clients et publie un Snapshot immuable.

L'ordre des phases est important pour garantir la cohérence de la simulation. Par exemple, les descentes doivent être terminées avant les montées afin de libérer les places dans les bus.

**Question 2 — Le rythme du moteur**

La méthode `Simulation.run()` utilise `System.nanoTime()` pour déterminer le moment prévu du prochain tick.

La durée d'un tick est calculée en divisant un milliard de nanosecondes par le nombre de ticks par seconde multiplié par la vitesse choisie.

Lorsque le moteur est en avance, `LockSupport.parkNanos(wait)` lui permet d'attendre.

La constante `MAX_LAG_NANOS` vaut 250 000 000 nanosecondes, soit 250 ms. Si le moteur dépasse ce retard, il réinitialise le moment prévu du prochain tick pour éviter d'accumuler un retard trop important.

**Question 3 — Mesure du rythme réel**

Dans `DashboardPanel.refresh()`, le rythme réel est calculé avec la formule suivante :

```java
measuredTicksPerSecond =
    (snapshot.tick() - lastTick) * 1e9
    / (now - lastMeasureNanos);
```

Cette mesure est effectuée à des intervalles d'au moins une seconde réelle.

Le rythme visé correspond à `simulation.ticksPerSecond() * simulation.speed()`.

Si le rythme réel reste inférieur au rythme visé alors que la simulation n'est pas en pause, cela signifie que le moteur n'arrive pas à suivre la vitesse demandée.

**Question 4 — Expérience avec le débogueur**

J'ai lancé la simulation en mode Debug dans IntelliJ avec le scénario default.

J'ai placé un point d'arrêt dans `Customer.boardIfPossible()`, à la ligne 84, car dans cette version du programme, `Simulation.tick()` appelle directement cette méthode plutôt que `Customer.update()`.

Le point d'arrêt a été atteint au tick 19.

J'ai observé les threads suivants :

- `simulation-engine` : thread principal du moteur.
- `AWT-EventQueue-0` : thread de l'interface graphique Swing.
- Plusieurs threads `ForkJoinPool.commonPool...` : threads utilisés pour les traitements parallèles.

Le thread `simulation-engine` exécutait la méthode `Customer.boardIfPossible()`, appelée depuis `Simulation.tick()`, à la ligne 128.

Le thread `AWT-EventQueue-0` exécutait notamment `DashboardPanel.refresh()`.

Certains threads du ForkJoinPool étaient en attente. Cette expérience montre que le moteur et l'interface graphique utilisent des threads distincts et que le thread du moteur peut également participer aux opérations parallèles.

**Question 5 — Les données partagées**

| Donnée | Écriture | Lecture | Protection |
|---|---|---|---|
| Bus.passengers | Clients | Clients et moteur | AtomicInteger |
| Customer.state | Clients et Uber | Clients, Uber et moteur | AtomicReference |
| Compteurs Metrics | Agents et moteur | Moteur | LongAdder |
| Simulation.snapshot | Moteur | Interface graphique | volatile et immutabilité |
| Simulation.speed | Interface graphique | Moteur et interface | volatile |
| Simulation.paused | Interface graphique | Moteur et interface | volatile |

Ces mécanismes permettent de partager les données entre les threads tout en évitant les problèmes de concurrence et de visibilité.

**Question 6 — Le Snapshot**

Le Snapshot est déclaré volatile dans la classe Simulation :

```java
private volatile Snapshot snapshot;
```

Le mot-clé `volatile` garantit la visibilité du nouveau Snapshot entre le moteur et l'interface graphique.

Le Snapshot est également immuable. Ses listes sont protégées avec `List.copyOf()` et ses données sont représentées par des records immuables.

Sans volatile, l'interface pourrait continuer à lire une ancienne version du Snapshot.

Si le Snapshot était mutable et modifié simultanément, l'interface pourrait afficher des données incohérentes.

La combinaison de volatile et de l'immutabilité permet donc au moteur et à l'interface de partager un état cohérent sans utiliser de verrou explicite.

### 8. UI — Interface graphique

**Question 1 — Optimisation du dessin de la carte**

La classe `MapRenderer` dessine les routes, les lignes de bus, les arrêts et les numéros de ligne dans un `BufferedImage`.

Puisque la carte est statique, il est inutile de recalculer son dessin à chaque rafraîchissement.

Avec 1 000 tronçons et 60 images par seconde, redessiner la carte nécessiterait 60 000 dessins de tronçons par seconde.

La classe `SimulationPanel` conserve donc cette image dans `mapImage` et la réutilise avec `g.drawImage()`. Elle est recréée uniquement lorsque la taille du panneau change ou lors du premier affichage.

Cette technique réduit la charge de calcul et améliore la fluidité de l'interface.

**Question 2 — Interpolation des véhicules**

Dans `SimulationPanel.drawVehicles()`, le coefficient `alpha` est calculé en divisant le temps écoulé depuis la publication du Snapshot par la durée d'un tick.

La méthode `Math.clamp()` limite ce coefficient entre 0 et 1.

La position affichée est calculée avec les formules suivantes :

```java
double x = v.previousX() + (v.x() - v.previousX()) * alpha;
double y = v.previousY() + (v.y() - v.previousY()) * alpha;
```

À 20 ticks par seconde, un tick dure 50 ms. Après 25 ms, alpha vaut 0,5 et le véhicule est affiché à mi-chemin entre sa position précédente et sa position actuelle.

Cette interpolation permet d'afficher des déplacements fluides même lorsque le moteur fonctionne à une fréquence inférieure à celle de l'interface graphique.

**Question 3 — Rafraîchissement du tableau de bord**

La méthode `DashboardPanel.refresh()` est appelée régulièrement par un minuteur Swing créé dans le constructeur de `MainWindow`.

```java
new Timer(FRAME_MILLIS, e -> {
    canvas.repaint();
    dashboard.refresh();
}).start();
```

La constante `FRAME_MILLIS` vaut 16 ms, ce qui correspond théoriquement à 62,5 rafraîchissements par seconde, soit environ 60.

Ces opérations sont exécutées sur l'EDT (Event Dispatch Thread), indépendamment du thread du moteur.

Lors de l'expérience avec le débogueur, j'ai également observé que le thread `AWT-EventQueue-0` exécutait `DashboardPanel.refresh()`.

**Question 4 — Ajouter une nouvelle statistique**

Pour ajouter une nouvelle statistique, par exemple le plus long temps d'attente avant de monter dans un véhicule, il faut suivre les étapes suivantes :

1. Ajouter un compteur dans `Metrics.java`, par exemple un `AtomicLong` pour conserver l'attente maximale.
2. Mettre à jour ce compteur dans `Metrics.recordBoarding()` avec `accumulateAndGet()` et `Math::max`.
3. Ajouter une méthode permettant de récupérer cette valeur.
4. Ajouter un champ correspondant dans le record `Snapshot.Stats`.
5. Récupérer la valeur dans `Snapshot.capture()` lors du bilan du moteur.
6. Dans `StudentPanel.refresh()`, lire la statistique depuis `snapshot.stats()` et ajouter le texte correspondant à la liste `lines`.

La méthode `show()` de StudentPanel se charge ensuite d'afficher les lignes dans des JLabel.

Cette organisation respecte la séparation entre le moteur et l'interface graphique. Le moteur calcule les statistiques et l'interface lit uniquement les données immuables du Snapshot.

### 9. Map — Génération et persistance de la carte

**Question 1 — Échantillonnage de Poisson**

La méthode `RoadLayout.sampleIntersections()` utilise un échantillonnage de Poisson par lancer de fléchettes.

Elle effectue 30 000 tentatives de placement aléatoire. Chaque intersection candidate est acceptée uniquement si sa distance avec toutes les intersections existantes est supérieure ou égale à `city.intersectionSpacing()`.

Cette vérification est réalisée avec `points.stream().allMatch()`.

Contrairement à un placement entièrement aléatoire, cette méthode évite les regroupements d'intersections trop proches et permet une meilleure répartition sur la carte. Une marge de 150 pixels est également respectée autour de la ville.

**Question 2 — Graphe de Gabriel**

La méthode `gabrielGraph()` examine toutes les paires d'intersections. Une route est créée entre deux intersections uniquement si aucun autre point ne se trouve strictement à l'intérieur du cercle dont ces deux intersections forment le diamètre.

Cette règle permet d'obtenir un graphe connexe et planaire dans les conditions normales de génération de la carte. Le graphe contient notamment l'arbre couvrant minimal.

Dans `MapGeneratorTest`, deux tests vérifient ces propriétés :

- `graphIsConnected()` : utilise un parcours en largeur (BFS) avec un `HashSet` et une `ArrayDeque`. Le test vérifie que le nombre de nœuds accessibles depuis le nœud 0 correspond au nombre total de nœuds.
- `roadsNeverCrossOutsideIntersections()` : compare les paires de tronçons qui ne partagent pas de nœud. La méthode `properlyIntersect()` utilise des produits vectoriels pour détecter les croisements stricts.

Ces tests vérifient les propriétés de la carte générée avec les paramètres et la graine par défaut.

**Question 3 — Régénération de transit.db**

La classe `MapStore` utilise la méthode `loadOrGenerate()` pour charger ou générer la carte.

Le contenu de la carte est régénéré dans les situations suivantes :

- Le fichier `transit.db` n'existe pas.
- La version du schéma a changé.
- La graine de génération a changé.
- Les paramètres de la ville ont changé.
- L'empreinte enregistrée est absente ou différente.

L'empreinte, appelée `fingerprint`, est une chaîne de caractères composée de `SCHEMA_VERSION`, de la graine et des paramètres de la ville.

Elle est enregistrée dans la table `meta`, avec la clé `fingerprint`.

Si l'empreinte calculée est différente de celle enregistrée, `MapGenerator.generate()` génère une nouvelle carte et `MapStore.save()` remplace les tables de la carte dans une seule transaction SQL.

Sinon, la carte existante est simplement chargée avec `MapStore.load()`.

**Question 4 — Absence de requêtes SQLite pendant la simulation**

SQLite sert à conserver la carte entre les exécutions du programme.

Au démarrage, la méthode `MapStore.load()` charge les nœuds, les tronçons et les lignes de bus dans un objet `CityMap`. La connexion à la base est ensuite fermée automatiquement.

Pendant la simulation, le moteur utilise directement les structures de données en mémoire, notamment les listes et les tableaux de voisins.

Cette organisation évite les requêtes SQL répétitives, réduit les accès au disque et évite les problèmes de concurrence liés aux accès à la base pendant les ticks.

Elle permet au moteur de fonctionner plus rapidement et de maintenir un rythme de simulation régulier.

### 10. Questions transversales

**Question 1 — Dépendances entre les paquetages**

Les neuf paquetages du projet sont organisés selon leurs responsabilités.

Voici les principales dépendances observées :

- `model` : indépendant des autres paquetages.
- `settings` : gestion des paramètres de simulation.
- `graph` : algorithmes génériques de recherche de chemins.
- `map` → `model`, `settings`, `graph`.
- `trip` → `model`, `graph`.
- `metrics` : gestion des statistiques.
- `agent` → `model`, `trip`, `metrics`.
- `engine` → `agent`, `model`, `settings`, `trip`, `metrics`.
- `ui` → `engine`, `agent`, `model`, `settings`.

Les flèches représentent les dépendances entre les paquetages.

Aucun des huit autres paquetages ne dépend de `ui`. L'interface graphique utilise le moteur, mais le moteur n'a pas besoin de connaître l'interface graphique.

Cette séparation permet de tester le moteur sans ouvrir de fenêtre, de modifier l'interface sans modifier la logique de simulation et de réduire le couplage entre les classes.

**Question 2 — Analyse de la qualité du code**

La classe que je trouve bien conçue est `Movement`.

Elle possède une responsabilité précise : gérer les déplacements des véhicules. Les classes `Bus` et `Uber` possèdent chacune un objet `Movement`, ce qui permet de réutiliser le même code sans utiliser l'héritage.

Cette organisation respecte deux règles de clean code présentées dans `ETUDIANTS.md` : une classe correspond à une idée et la composition est privilégiée par rapport à l'héritage.

La classe que je trouve plus difficile à comprendre est `Customer`.

Elle doit gérer plusieurs états (`WAITING`, `ASSIGNED`, `IN_TRANSIT` et `ARRIVED`), les correspondances, les interactions avec les véhicules et les accès concurrents.

L'utilisation d'un `AtomicReference` et de `compareAndSet()` demande également de comprendre la programmation concurrente.

Cependant, les noms des méthodes comme `tryClaim()`, `pickedUp()` et `droppedOff()` facilitent la compréhension du code en utilisant le vocabulaire du domaine du transport.

**Question 3 — Ajouter un mode de transport à vélo**

Pour ajouter un nouveau mode de transport à vélo, je créerais les classes suivantes :

- `BikeRide` dans `trip` : représente un déplacement à vélo.
- `Bike` dans `agent` : représente un vélo et gère son déplacement en réutilisant la classe `Movement`.

Je modifierais également les classes suivantes :

- `Ride` : autoriser `BikeRide` dans l'interface sealed.
- `TripPlanner` : permettre de choisir un trajet à vélo.
- `Customer` : gérer les déplacements à vélo et les changements d'état associés.
- `Settings` : ajouter les paramètres des vélos, comme leur vitesse et leur nombre.
- `Simulation` : créer et mettre à jour les vélos à chaque tick.
- `Metrics` : enregistrer les statistiques liées aux vélos.
- `VehicleView` et `CustomerView` : représenter ce nouveau mode de transport.
- `Snapshot` : transmettre les informations des vélos à l'interface.
- `VehicleRenderer` : dessiner les vélos sur la carte.
- `SimulationPanel` et `DashboardPanel` : afficher les informations du nouveau mode de transport.

Il faudrait également ajouter des tests unitaires pour vérifier les itinéraires, les déplacements et les statistiques des vélos.

Cette proposition respecte l'architecture actuelle en conservant la séparation entre le modèle, les agents, le moteur et l'interface graphique.

### Partie C — Développement

#### Q1 — La plus longue attente (★)

**Réalisé par : Djamel Eddine Benaros**

J'ai utilisé un `AtomicLong` pour conserver la plus longue attente avant une montée. Avec un simple `long`, deux threads peuvent lire un record de 20, puis vouloir écrire respectivement 50 et 30. Si le deuxième écrit en dernier, le record de 50 est perdu.

La méthode `accumulateAndGet` évite ce problème grâce à une boucle de `compareAndSet` qui garantit une mise à jour atomique du maximum. Un `LongAdder` ne convient pas, car il sert à additionner des valeurs et non à conserver un maximum global.

La complexité temporelle est de O(1) sans contention, avec de possibles répétitions en cas de concurrence. La complexité mémoire est de O(1).

La valeur est transmise à `Snapshot`, puis affichée dans `StudentPanel`. La simulation a affiché un record de 77 minutes. Le test de concurrence avec 8 threads et 800 000 attentes a réussi, en conservant exactement le maximum attendu de 999 999 ticks.

#### Q2 — Les clients par ligne (★)

**Réalisé par : Djamel Eddine Benaros**

J'ai utilisé une `HashMap<Integer, Integer>` pour associer chaque numéro de ligne au nombre de clients en attente. La méthode `merge()` permet d'incrémenter le compteur de chaque ligne pendant un seul parcours des clients. Les clients Uber sont exclus.

Le comptage possède une complexité temporelle moyenne de O(n) et une complexité mémoire de O(k), où n représente le nombre de clients et k le nombre de lignes présentes dans la table.

La méthode `Map.copyOf()` rend la table immuable. Une `TreeMap` permet ensuite de trier les lignes pour l'affichage, avec un coût de O(k log k). Les lignes sans client ne sont pas affichées.

La simulation a confirmé le résultat : 5 clients attendent un bus et 1 client attend un Uber, pour un total de 6 clients.
#### Q14 — La route des Uber par parcours en largeur (★★★)

**Réalisé par : Djamel Eddine Benaros**

J'ai remplacé Dijkstra par un parcours en largeur (BFS) utilisant une `ArrayDeque` et un tableau de prédécesseurs. Le chemin est reconstruit depuis la destination jusqu'au départ, puis inversé.

Le BFS trouve un plus court chemin lorsque toutes les arêtes ont le même coût. Par exemple, si A → B coûte 10 et que A → C → B coûte 2 au total, le BFS choisira A → B, car ce chemin contient moins d'arêtes, contrairement à Dijkstra.

La complexité temporelle du BFS est de O(V + E), contre O((V + E) log V) pour Dijkstra sur un graphe simple. Le BFS utilise une mémoire supplémentaire de O(V).

Les 100 trajets aléatoires comparés possèdent la même longueur avec les deux algorithmes. Le trajet de 4 à 0 donne correctement [4, 2, 1, 0].

Sur 1 000 trajets identiques, Dijkstra prend 78,73 ms et le BFS 7,80 ms. Le BFS est donc 10,09 fois plus rapide lors de cette mesure. Les trois tests de RoadsTest ont réussi.

#### Q7 — Mémoriser les itinéraires (★★)

**Réalisé par : Djamel Eddine Benaros**

J'ai utilisé une `HashMap<StopPair, List<BusRide>>` pour mémoriser les itinéraires. Le record `StopPair` représente une paire départ-arrivée immuable. La méthode `computeIfAbsent()` lance Dijkstra uniquement lorsqu'un trajet est absent du cache.

La recherche dans le cache possède une complexité moyenne de O(1). Avec 51 arrêts, il existe au maximum 51 × 50 = 2 550 paires distinctes, puisque les trajets vers le même arrêt sont exclus. La mémoire dépend du nombre de paires mémorisées et du nombre de courses par itinéraire.

La méthode `synchronized` protège la HashMap contre les accès concurrents. Les listes mémorisées sont rendues immuables avec `List.copyOf()`.

Sur 10 000 appels identiques pour les deux versions, le temps sans cache est de 87,68 ms, contre 15,45 ms avec cache, soit une accélération mesurée de 5,67 fois. Les sept tests de TripPlannerTest ont réussi et les itinéraires restent identiques.

#### Q15 — Une ville en damier (★★★)

**Réalisé par : Djamel Eddine Benaros**

J'ai ajouté un deuxième mode de génération de ville à l'aide d'un tableau bidimensionnel `int[][]`. Chaque case contient l'identifiant d'une intersection. Pour une grille de C colonnes, l'identifiant est calculé par `id = row * C + col`. Inversement, la rangée est obtenue avec `id / C` et la colonne avec `id % C`.

Chaque intersection est reliée à celle de droite et à celle du dessous, ce qui évite les routes en double. Un léger décalage aléatoire de 3 % de l'espacement rend la ville moins artificielle.

Pour R rangées et C colonnes, le nombre d'intersections est R × C et le nombre de routes avant subdivision est R × (C − 1) + C × (R − 1). La complexité temporelle et spatiale de la génération de la grille est O(R × C).

Le paramètre `city.roadLayout` permet de choisir entre `organique` et `damier`. Le mode organique reste celui par défaut.

| Critère | Organique | Damier |
|---|---:|---:|
| Heure simulée | 17:02 | 17:21 |
| Nœuds | 811 | 813 |
| Arêtes | 917 | 916 |
| Lignes de bus | 7 | 7 |
| Clients arrivés | 363 | 347 |
| Attente moyenne | 30,2 min | 36,3 min |
| Trajet moyen | 94,9 min | 113,2 min |

Dans cette expérience, la ville organique offre des trajets plus courts et une attente moyenne inférieure. Le damier impose principalement des déplacements horizontaux et verticaux, ce qui peut allonger certains itinéraires. Les heures de mesure diffèrent de 19 minutes, ce qui limite la précision de la comparaison.

Trois tests unitaires ont été ajoutés pour vérifier la connexité du damier, l'absence de croisements incorrects et le nombre attendu d'intersections et de routes. Les 11 tests de `MapGeneratorTest` ont réussi.b

## Partie D — Tests et débogage

### 1. Tests unitaires

**Test 1 — Paquetage agent**

- Comportement vérifié : la position précédente du véhicule est égale à sa position actuelle après un tick à l'arrêt.
- Cas limite : un véhicule qui vient de terminer son déplacement et reste immobile.

**Test 2 — Paquetage trip**

- Comportement vérifié : les trajets en bus et en Uber sont gratuits lorsque tous les tarifs sont à zéro.
- Cas limite : une course Uber de zéro minute et une course de dix minutes avec des tarifs nuls.

**Test 3 — Paquetage settings**

- Comportement vérifié : une valeur non numérique est refusée avec un message indiquant le nom du paramètre et la raison de l'erreur.
- Cas limite : la valeur « abc » pour le paramètre fleet.busCapacity.

### 2. Bug et correction

Le rapport du bug et les captures d'écran sont disponibles
dans le fichier [road-layout.md](bugs/road-layout.md).