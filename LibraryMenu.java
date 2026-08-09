package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
public class LibraryMenu {
    public LibraryMenu() {
        JFrame f = new JFrame("Library Menu - RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        // ── Light gradient background — matches Login/Dashboard ──
        JPanel background = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                g2.setPaint(new GradientPaint(0, 0, new Color(248, 250, 255),
                                              0, getHeight(), new Color(225, 233, 248)));
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(210, 224, 250, 110));
                g2.fillOval(-120, -120, 360, 360);
                g2.setColor(new Color(225, 235, 255, 130));
                g2.fillOval(getWidth() - 260, getHeight() - 260, 380, 380);
            }
        };
        background.setOpaque(false);
        f.setContentPane(background);

        background.add(buildHeader(), BorderLayout.NORTH);

        // ===================== CENTER =====================
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        // ── Glassmorphism card — white, soft shadow ──
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 24, w = getWidth(), h = getHeight();

                // Soft drop shadow layers
                for (int i = 12; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 4, w - i * 2, h - i * 2, arc, arc));
                }

                // White card body
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));

                // Pastel blue top accent bar
                g2.setPaint(new GradientPaint(0, 0, new Color(120, 165, 255), w, 0, new Color(160, 200, 255)));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, 5, arc, arc));
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fillRect(0, 5, w - 8, 10);

                // Thin border
                g2.setColor(new Color(225, 234, 250));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 9, h - 9, arc, arc));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(38, 50, 38, 50));
        card.setPreferredSize(new Dimension(420, 430));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        // ── Title ──
        JLabel title = new JLabel("Library Menu", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(8, 0, 5, 0);
        card.add(title, gbc);

        // ── Subtitle ──
        JLabel subtitle = new JLabel("Choose an action to proceed", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 22, 0);
        card.add(subtitle, gbc);

        // ── Divider ──
        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 26, 0);
        card.add(div, gbc);

        // ── Section label ──
        JLabel sectionLbl = new JLabel("ACTIONS", JLabel.CENTER);
        sectionLbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        sectionLbl.setForeground(new Color(120, 140, 185));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(sectionLbl, gbc);

        // ── Issue Book ──
        GradientButton issue = makeBtn("Issue Book",
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255));
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(issue, gbc);

        // ── Return Book ──
        GradientButton ret = makeBtn("Return Book",
            new Color(60, 175, 175), new Color(35, 145, 145),
            new Color(95, 205, 205), new Color(60, 175, 175));
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 26, 0);
        card.add(ret, gbc);

        // ── Divider before back ──
        JSeparator div2 = new JSeparator();
        div2.setForeground(new Color(228, 235, 250));
        div2.setBackground(new Color(228, 235, 250));
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div2, gbc);

        // ── Back to Dashboard ──
        GradientButton back = makeBtn("Back to Dashboard",
            new Color(225, 110, 100), new Color(195, 80, 75),
            new Color(240, 140, 130), new Color(220, 105, 95));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(back, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== ACTIONS (unchanged) =====================
        issue.addActionListener(e -> { new IssueBook();  f.dispose(); });
        ret.addActionListener(e ->   { new ReturnBook(); f.dispose(); });
        back.addActionListener(e ->  { new Dashboard();  f.dispose(); });

        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(800, 600));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ===================== UI HELPERS =====================

    private GradientButton makeBtn(String text, Color c1, Color c2, Color h1, Color h2) {
        GradientButton btn = new GradientButton(text, c1, c2, h1, h2);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(0, 50));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
        return btn;
    }

    private JPanel buildHeader() {
        JPanel h = new JPanel(new GridLayout(2, 1, 0, 3)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255),
                                              0, getHeight(), new Color(238, 244, 255)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setOpaque(false);
        h.setPreferredSize(new Dimension(0, 88));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)));
        JLabel l1 = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        l1.setForeground(new Color(40, 65, 140));
        JLabel l2 = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l2.setForeground(new Color(110, 130, 175));
        h.add(l1); h.add(l2);
        return h;
    }

    private JPanel buildFooter() {
        JPanel fp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fp.setOpaque(false);
        fp.setPreferredSize(new Dimension(0, 38));

        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(120, 140, 185));
        fp.add(fl);
        return fp;
    }
}