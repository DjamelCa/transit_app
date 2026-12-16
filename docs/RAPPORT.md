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