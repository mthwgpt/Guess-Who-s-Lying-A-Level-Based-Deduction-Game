package guesswholying.screens;

import javax.swing.*;
import java.awt.*;

/** The game window. Launch it through {@code guesswholying.Main}. */
public class GuessWhosLying extends GameFlow {

    public GuessWhosLying() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadProgress(); loadLeaderboard();
        root.add(buildMenu(), "MENU");
        root.add(buildHowTo(), "HOWTO");
        root.add(buildSettings(), "SETTINGS");
        root.add(buildBriefing(), "BRIEF");
        root.add(buildInterrogation(), "INTERROGATE");
        root.add(buildResult(), "RESULT");
        root.add(buildGameOver(), "GAMEOVER");
        setContentPane(root);
        setSize(1120, 780); setMinimumSize(new Dimension(1020, 720)); setLocationRelativeTo(null);
        show("MENU");
    }
}
