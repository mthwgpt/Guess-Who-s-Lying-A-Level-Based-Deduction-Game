package guesswholying.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/** Small Swing factory helpers (labels, text areas, heart icon). */
public final class UiKit {
    public static JLabel lbl(String s, Font f, Color c) { JLabel l = new JLabel(s); l.setFont(f); l.setForeground(c); return l; }
    public static JTextArea area(Font f, Color c) {
        JTextArea a = new JTextArea(); a.setEditable(false); a.setLineWrap(true); a.setWrapStyleWord(true); a.setOpaque(false);
        a.setFont(f); a.setForeground(c); a.setFocusable(false); a.setBorder(null); return a;
    }
    public static void heart(Graphics2D g, double cx, double cy, double s, Color c) {
        Path2D p = new Path2D.Double(); p.moveTo(cx, cy + s * 0.9);
        p.curveTo(cx - s * 1.4, cy + s * 0.1, cx - s * 0.8, cy - s * 0.9, cx, cy - s * 0.3);
        p.curveTo(cx + s * 0.8, cy - s * 0.9, cx + s * 1.4, cy + s * 0.1, cx, cy + s * 0.9); g.setColor(c); g.fill(p);
    }
}
