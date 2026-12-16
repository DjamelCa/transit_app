package com.transit.trip;

import com.transit.map.MapGenerator;
import com.transit.model.BusLine;
import com.transit.model.CityMap;
import com.transit.model.TestMaps;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.assertSame;
class TripPlannerTest {

    private static final int TRANSFER_MINUTES = 5;

    @Test
    void directTripIsASingleRide() {
        TripPlanner planner = new TripPlanner(TestMaps.cross(), TRANSFER_MINUTES);
        assertEquals(List.of(new BusRide(5, 0, 3)), planner.planByBus(0, 3));
        assertEquals(List.of(new BusRide(5, 3, 0)), planner.planByBus(3, 0));
    }

    @Test
    void chainsTwoLinesThroughTheSharedStop() {
        TripPlanner planner = new TripPlanner(TestMaps.cross(), TRANSFER_MINUTES);
        assertEquals(List.of(new BusRide(5, 0, 2), new BusRide(7, 2, 6)), planner.planByBus(0, 6));
        assertEquals(List.of(new BusRide(7, 6, 2), new BusRide(5, 2, 0)), planner.planByBus(6, 0));
    }

    @Test
    void noItineraryForTheSameStopOrANonStop() {
        TripPlanner planner = new TripPlanner(TestMaps.cross(), TRANSFER_MINUTES);
        assertEquals(List.of(), planner.planByBus(0, 0));
        assertEquals(List.of(), planner.planByBus(0, 1)); // 1 est un point de route
    }

    @Test
    void everyPairOfStopsIsConnectedByAWellFormedItinerary() {
        CityMap map = TestMaps.defaultCity();
        TripPlanner planner = new TripPlanner(map, TRANSFER_MINUTES);
        List<Integer> stops = map.intersectionIds().stream().filter(map::isStop).toList();
        int maxRides = 0;

        for (int origin : stops) {
            for (int destination : stops) {
                if (origin == destination) {
                    continue;
                }
                List<BusRide> rides = planner.planByBus(origin, destination);
                assertTrue(!rides.isEmpty(), origin + " -> " + destination + " unreachable");
                assertEquals(origin, rides.getFirst().from());
                assertEquals(destination, rides.getLast().to());
                for (int i = 0; i < rides.size(); i++) {
                    BusRide ride = rides.get(i);
                    assertNotEquals(ride.from(), ride.to());
                    assertTrue(map.linesAt(ride.from()).contains(ride.line()), ride + ": line does not stop at boarding stop");
                    assertTrue(map.linesAt(ride.to()).contains(ride.line()), ride + ": line does not stop at alighting stop");
                    if (i > 0) {
                        assertEquals(rides.get(i - 1).to(), ride.from(), "rides must chain");
                        assertTrue(map.isTransferStop(ride.from()));
                    }
                }
                maxRides = Math.max(maxRides, rides.size());
            }
        }
        assertTrue(maxRides >= 3, "the default city should need several transfers for some trips");
    }

    @Test
    void prefersADirectRideWhenATransferWouldNotSaveEnoughTime() {
        CityMap map = TestMaps.defaultCity();
        TripPlanner planner = new TripPlanner(map, TRANSFER_MINUTES);
        BusLine line = map.busLines().getFirst();
        List<Integer> lineStops = line.nodeIds().stream().filter(map::isStop).toList();
        int a = lineStops.get(0), b = lineStops.get(1);
        assertEquals(List.of(new BusRide(line.number(), a, b)), planner.planByBus(a, b));
    }
    @Test
    void cacheReusesSameRoute() {
        TripPlanner planner = new TripPlanner(
                TestMaps.cross(), TRANSFER_MINUTES);

        List<BusRide> first = planner.planByBus(0, 3);
        List<BusRide> second = planner.planByBus(0, 3);

        assertEquals(first, second);
        assertSame(first, second);
    }

    @Test
    void compareCachePerformance() {
        CityMap map = TestMaps.defaultCity();
        TripPlanner planner = new TripPlanner(map, TRANSFER_MINUTES);

        List<Integer> stops = map.intersectionIds()
                .stream()
                .filter(map::isStop)
                .toList();

        Random random = new Random(42);
        int[][] routes = new int[10_000][2];

        for (int i = 0; i < routes.length; i++) {
            routes[i][0] = stops.get(random.nextInt(stops.size()));
            routes[i][1] = stops.get(random.nextInt(stops.size()));
        }

        // Échauffement
        for (int i = 0; i < 1000; i++) {
            planner.planByBusWithoutCache(routes[i][0], routes[i][1]);
        }

        long start = System.nanoTime();

        for (int[] route : routes) {
            planner.planByBusWithoutCache(route[0], route[1]);
        }

        long withoutCache = System.nanoTime() - start;

        start = System.nanoTime();

        for (int[] route : routes) {
            planner.planByBus(route[0], route[1]);
        }

        long withCache = System.nanoTime() - start;

        System.out.printf("Sans cache : %.2f ms%n",
                withoutCache / 1_000_000.0);

        System.out.printf("Avec cache : %.2f ms%n",
                withCache / 1_000_000.0);

        System.out.printf("Gain : %.2f fois%n",
                (double) withoutCache / withCache);

        for (int[] route : routes) {
            assertEquals(
                    planner.planByBusWithoutCache(route[0], route[1]),
                    planner.planByBus(route[0], route[1])
            );
        }
    }
}
