package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
/**
 * Reusable Gradient + Rounded Button for RSSM Library System.
 * Use this instead of plain JButton across all pages.
 */
public class GradientButton extends JButton {
    private final Color c1, c2, hover1, hover2;
    private boolean hovered = false;
    /**
     * @param text   Button label
     * @param c1     Normal gradient top color
     * @param c2     Normal gradient bottom color
     * @param hover1 Hover gradient top color
     * @param hover2 Hover gradient bottom color
     */
    public GradientButton(String text, Color c1, Color c2, Color hover1, Color hover2) {
        super(text);
        this.c1 = c1; this.c2 = c2;
        this.hover1 = hover1; this.hover2 = hover2;

        setOpaque(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));


        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
           public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Drop shadow
        g2.setColor(new Color(0, 0, 0, 70));
        g2.fill(new RoundRectangle2D.Float(3, 6, getWidth() - 4, getHeight() - 6, 16, 16));

        // Gradient fill
        GradientPaint gp = new GradientPaint(
            0, 0,           hovered ? hover1 : c1,
            0, getHeight(), hovered ? hover2 : c2
        );
        g2.setPaint(gp);
        g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 3, getHeight() - 5, 16, 16));

        // Top shine
        g2.setColor(new Color(255, 255, 255, 28));
        g2.fill(new RoundRectangle2D.Float(2, 2, getWidth() - 7, (getHeight() - 5) / 2f, 14, 14));

        // Border
        g2.setColor(new Color(0, 0, 0, 60));
        g2.setStroke(new BasicStroke(1.2f));
        g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 4, getHeight() - 5, 16, 16));

        g2.dispose();
        super.paintComponent(g);
    }

    // ── Preset factory methods ──────────────────────────────────────────────

    /** Green — confirm / issue / create / login */
    public static GradientButton green(String text) {
        return new GradientButton(text,
            new Color(0, 160, 100), new Color(0, 110, 65),
            new Color(0, 195, 125), new Color(0, 145, 85));
    }

    /** Blue — navigate / submit / library */
    public static GradientButton blue(String text) {
        return new GradientButton(text,
            new Color(0, 140, 200), new Color(0, 100, 160),
            new Color(0, 170, 230), new Color(0, 130, 190));
    }

    /** Teal — return / secondary action */
    public static GradientButton teal(String text) {
        return new GradientButton(text,
            new Color(0, 160, 140), new Color(0, 115, 100),
            new Color(0, 190, 165), new Color(0, 145, 125));
    }

    /** Red — back / logout / cancel */
    public static GradientButton red(String text) {
        return new GradientButton(text,
            new Color(200, 60, 50), new Color(160, 30, 20),
            new Color(225, 80, 70), new Color(185, 50, 40));
    }

    /** Navy — home / neutral */
    public static GradientButton navy(String text) {
        return new GradientButton(text,
            new Color(60, 80, 140), new Color(35, 55, 110),
            new Color(80, 105, 170), new Color(55, 75, 135));
    }

   /** Purple — copy / misc */
    public static GradientButton purple(String text) {
       return new GradientButton(text,
           new Color(100, 70, 190), new Color(70, 45, 155),
           new Color(125, 95, 215), new Color(90, 65, 175));
   }
}