package com.transit.trip;

import com.transit.graph.ShortestPath;
import com.transit.graph.ShortestPath.Step;
import com.transit.model.CityMap;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class Roads {

    private Roads() {
    }

    // FAIT Q14 : trouver la route avec BFS
    public static List<Integer> fastestRoute(
            CityMap map, int from, int to) {

        return bfsRoute(map, from, to);
    }

    /** Trouve un plus court chemin par parcours en largeur. */
    public static List<Integer> bfsRoute(
            CityMap map, int from, int to) {

        int[] previous = new int[map.nodes().size()];
        Arrays.fill(previous, -1);

        ArrayDeque<Integer> queue = new ArrayDeque<>();

        previous[from] = from;
        queue.addLast(from);

        while (!queue.isEmpty()) {

            int current = queue.removeFirst();

            if (current == to) {
                break;
            }

            for (int next : map.neighbors(current)) {

                if (previous[next] == -1) {
                    previous[next] = current;
                    queue.addLast(next);
                }
            }
        }

        if (previous[to] == -1) {
            throw new IllegalStateException("Aucun chemin trouvé");
        }

        List<Integer> path = new ArrayList<>();

        int current = to;

        while (current != from) {
            path.add(current);
            current = previous[current];
        }

        path.add(from);
        Collections.reverse(path);

        return List.copyOf(path);
    }

    /** Ancien algorithme conservé pour comparer les performances. */
    public static List<Integer> dijkstraRoute(
            CityMap map, int from, int to) {

        return ShortestPath.find(
                List.of(from),
                n -> n == to,
                n -> steps(map, n)
        ).orElseThrow().nodes();
    }

    private static List<Step<Integer>> steps(
            CityMap map, int node) {

        List<Step<Integer>> steps = new ArrayList<>();

        for (int next : map.neighbors(node)) {
            steps.add(new Step<>(next, 1));
        }

        return steps;
    }
}