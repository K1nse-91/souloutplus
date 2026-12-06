package com.souloutplus.movement;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import static com.souloutplus.movement.WalkingPathfinder.Point;

/** Dependency-free regression checks, run by Gradle checkWalking as part of check. */
public final class WalkingPathfinderTest {
    private static int checks;

    public static void main(String[] args) {
        Point start = new Point(0, 0, 0);
        Point goal = new Point(4, 0, 0);
        var flat = terrain(Set.of(), Set.of());
        check(WalkingPathfinder.find(start, goal, flat, 64, 4096).size() == 5, "straight route");
        check(WalkingPathfinder.find(start, start, flat, 64, 4096).equals(List.of(start)), "already there");

        var wall = terrain(Set.of(new Point(2, 0, 0)), Set.of());
        List<Point> detour = WalkingPathfinder.find(start, goal, wall, 64, 4096);
        check(detour.size() > 5 && !detour.contains(new Point(2, 0, 0)), "detour around obstacle");

        Set<Point> ledge = Set.of(start, new Point(1, 1, 0), new Point(2, 1, 0), new Point(3, 0, 0));
        var stairs = new WalkingPathfinder.Terrain() {
            public boolean canStand(Point p) { return ledge.contains(p); }
            public boolean canPass(Point a, Point b) { return true; }
        };
        check(WalkingPathfinder.find(start, new Point(3, 0, 0), stairs, 64, 100).size() == 4, "one-block ascent and descent");

        var cliff = new WalkingPathfinder.Terrain() {
            public boolean canStand(Point p) { return p.equals(start) || p.equals(new Point(1, -2, 0)); }
            public boolean canPass(Point a, Point b) { return true; }
        };
        check(WalkingPathfinder.find(start, new Point(1, -2, 0), cliff, 64, 100).isEmpty(), "reject two-block fall");
        check(WalkingPathfinder.find(start, goal, flat, 3, 4096).isEmpty(), "range limit");
        check(WalkingPathfinder.find(start, goal, flat, 64, 1).isEmpty(), "search budget");
        check(WalkingPathfinder.find(start, goal, terrain(Set.of(goal), Set.of()), 64, 4096).isEmpty(), "unsafe destination");

        Set<Point> sealed = new HashSet<>();
        sealed.add(new Point(1, 0, 0)); sealed.add(new Point(-1, 0, 0));
        sealed.add(new Point(0, 0, 1)); sealed.add(new Point(0, 0, -1));
        check(WalkingPathfinder.find(start, goal, terrain(sealed, Set.of()), 64, 100).isEmpty(), "unreachable goal");

        // canPass represents the body sweep, so a low ceiling can reject an otherwise valid landing.
        var lowCeiling = new WalkingPathfinder.Terrain() {
            public boolean canStand(Point p) { return ledge.contains(p); }
            public boolean canPass(Point a, Point b) { return b.y() <= a.y(); }
        };
        check(WalkingPathfinder.find(start, new Point(2, 1, 0), lowCeiling, 64, 100).isEmpty(), "jump headroom");
        System.out.println("Walking pathfinder: " + checks + " checks passed");
    }

    private static WalkingPathfinder.Terrain terrain(Set<Point> blocked, Set<Point> hazards) {
        return new WalkingPathfinder.Terrain() {
            public boolean canStand(Point p) { return p.y() == 0 && !blocked.contains(p) && !hazards.contains(p); }
            public boolean canPass(Point a, Point b) { return true; }
        };
    }

    private static void check(boolean result, String name) {
        if (!result) throw new AssertionError(name);
        checks++;
    }
}
