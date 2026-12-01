package guesswholying.ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

import static guesswholying.ui.Theme.*;

/** Full-window gradient background panel. */
public class Screen extends JPanel {
    public Screen(LayoutManager lm) { super(lm); setBorder(new EmptyBorder(16, 24, 16, 24)); }
    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g; g2.setPaint(new GradientPaint(0, 0, BG1, 0, getHeight(), BG2)); g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
