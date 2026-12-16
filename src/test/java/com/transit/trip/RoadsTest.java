package com.transit.trip;

import com.transit.model.CityMap;
import com.transit.model.TestMaps;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoadsTest {

    @Test
    void streetRouteIsCorrect() {
        CityMap map = TestMaps.street();

        assertEquals(
                List.of(4, 2, 1, 0),
                Roads.bfsRoute(map, 4, 0)
        );

        assertEquals(
                List.of(0),
                Roads.bfsRoute(map, 0, 0)
        );
    }

    @Test
    void bfsMatchesDijkstraOn100Routes() {
        CityMap map = TestMaps.defaultCity();
        Random random = new Random(42);

        int size = map.nodes().size();

        for (int i = 0; i < 100; i++) {
            int from = random.nextInt(size);
            int to = random.nextInt(size);

            List<Integer> bfs = Roads.bfsRoute(map, from, to);
            List<Integer> dijkstra = Roads.dijkstraRoute(map, from, to);

            assertEquals(dijkstra.size(), bfs.size());
            assertEquals(from, bfs.getFirst());
            assertEquals(to, bfs.getLast());
        }
    }

    @Test
    void comparePerformance() {
        CityMap map = TestMaps.defaultCity();
        Random random = new Random(42);

        int size = map.nodes().size();
        int[][] routes = new int[1000][2];

        for (int i = 0; i < routes.length; i++) {
            routes[i][0] = random.nextInt(size);
            routes[i][1] = random.nextInt(size);
        }

        // Échauffement de la JVM
        for (int[] route : routes) {
            Roads.bfsRoute(map, route[0], route[1]);
            Roads.dijkstraRoute(map, route[0], route[1]);
        }

        long start = System.nanoTime();

        for (int[] route : routes) {
            Roads.dijkstraRoute(map, route[0], route[1]);
        }

        long dijkstraTime = System.nanoTime() - start;

        start = System.nanoTime();

        for (int[] route : routes) {
            Roads.bfsRoute(map, route[0], route[1]);
        }

        long bfsTime = System.nanoTime() - start;

        System.out.printf("Dijkstra : %.2f ms%n",
                dijkstraTime / 1_000_000.0);

        System.out.printf("BFS : %.2f ms%n",
                bfsTime / 1_000_000.0);

        System.out.printf("Gain : %.2f fois%n",
                (double) dijkstraTime / bfsTime);
    }
}