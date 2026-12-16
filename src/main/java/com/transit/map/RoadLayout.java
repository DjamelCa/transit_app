package com.transit.map;

import com.transit.model.Edge;
import com.transit.settings.Settings;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Les intersections et les routes qui les relient,
 * avant le découpage en tronçons.
 */
record RoadLayout(List<Point> intersections, List<Edge> roads) {

    static final double MARGIN = 150;
    static final int SAMPLING_ATTEMPTS = 30_000;
    static final double GRID_JITTER_RATIO = 0.03;

    record Point(double x, double y) {
        double distanceTo(Point o) {
            return Math.hypot(x - o.x, y - o.y);
        }
    }

    // FAIT Q15 (★★★) : génération organique ou en damier
    static RoadLayout generate(Settings.City city, Random rng) {
        if (city.roadLayout().equals("damier")) {
            return generateGrid(city, rng);
        }

        List<Point> intersections = sampleIntersections(city, rng);
        return new RoadLayout(intersections, gabrielGraph(intersections));
    }

    /**
     * Génère une grille d'intersections légèrement décalées,
     * reliées horizontalement et verticalement.
     */
    static RoadLayout generateGrid(Settings.City city, Random rng) {
        double spacing = city.intersectionSpacing();
        double jitter = spacing * GRID_JITTER_RATIO;

        int columns = (int) ((city.width() - 2 * MARGIN) / spacing) + 1;
        int rows = (int) ((city.height() - 2 * MARGIN) / spacing) + 1;

        int[][] grid = new int[rows][columns];

        List<Point> intersections = new ArrayList<>();
        List<Edge> roads = new ArrayList<>();

        // Création des intersections
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                grid[row][col] = intersections.size();

                double x = MARGIN + col * spacing;
                double y = MARGIN + row * spacing;

                x += (rng.nextDouble() * 2 - 1) * jitter;
                y += (rng.nextDouble() * 2 - 1) * jitter;

                x = Math.clamp(x, MARGIN, city.width() - MARGIN);
                y = Math.clamp(y, MARGIN, city.height() - MARGIN);

                intersections.add(new Point(x, y));
            }
        }

        // Création des routes horizontales et verticales
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                int current = grid[row][col];

                if (col + 1 < columns) {
                    roads.add(new Edge(current, grid[row][col + 1]));
                }

                if (row + 1 < rows) {
                    roads.add(new Edge(current, grid[row + 1][col]));
                }
            }
        }

        return new RoadLayout(intersections, roads);
    }

    /**
     * Échantillonnage de Poisson par lancer de fléchettes :
     * on garde un point seulement s'il est loin des autres.
     */
    static List<Point> sampleIntersections(Settings.City city, Random rng) {
        List<Point> points = new ArrayList<>();

        double minX = MARGIN, maxX = city.width() - MARGIN;
        double minY = MARGIN, maxY = city.height() - MARGIN;

        for (int attempt = 0; attempt < SAMPLING_ATTEMPTS; attempt++) {
            Point candidate = new Point(
                    minX + rng.nextDouble() * (maxX - minX),
                    minY + rng.nextDouble() * (maxY - minY));

            if (points.stream().allMatch(
                    p -> p.distanceTo(candidate) >= city.intersectionSpacing())) {
                points.add(candidate);
            }
        }

        return points;
    }

    /**
     * La route (i, j) existe si aucun autre point
     * n'est dans le cercle de diamètre [i, j].
     * Le résultat est planaire et connexe.
     */
    static List<Edge> gabrielGraph(List<Point> points) {
        List<Edge> roads = new ArrayList<>();

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                if (circleIsEmpty(points, i, j)) {
                    roads.add(new Edge(i, j));
                }
            }
        }

        return roads;
    }

    /**
     * Test de Gabriel : aucun autre point dans le cercle.
     */
    private static boolean circleIsEmpty(List<Point> points, int i, int j) {
        Point p = points.get(i), q = points.get(j);

        Point center = new Point(
                (p.x() + q.x()) / 2,
                (p.y() + q.y()) / 2);

        double radius = p.distanceTo(q) / 2;

        for (int k = 0; k < points.size(); k++) {
            if (k != i && k != j
                    && points.get(k).distanceTo(center) < radius) {
                return false;
            }
        }

        return true;
    }
}