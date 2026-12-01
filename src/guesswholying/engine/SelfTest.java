package guesswholying.engine;

import java.util.*;

import static guesswholying.engine.GameEngine.*;

/** Proves the generator: every level must give exactly one possible liar. */
public final class SelfTest {
    private SelfTest() { }

    public static void run() {
        Random r = new Random(7); int bad = 0;
        for (int lvl = 1; lvl <= 100; lvl++) for (int rep = 0; rep < 20; rep++) {
            Case c = generate(lvl, r); List<Integer> cand = candidates(c);
            if (cand.size() != 1 || cand.get(0) != c.liar) { bad++; System.out.println("PROBLEM at level " + lvl); }
        }
        System.out.println("Checked 100 levels x 20 random cases each. Unsolvable/ambiguous cases: " + bad);
    }
}
