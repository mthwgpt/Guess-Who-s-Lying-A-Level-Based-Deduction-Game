package guesswholying;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import guesswholying.engine.SelfTest;
import guesswholying.screens.GuessWhosLying;

/** Entry point. Run: java -cp out guesswholying.Main   (add --selftest to verify the generator) */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--selftest")) { SelfTest.run(); return; }
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new GuessWhosLying().setVisible(true));
    }
}
