package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
public class Login {
    private boolean isPasswordVisible = false;
    public Login() {
        // ===================== MAIN FRAME =====================
        JFrame f = new JFrame("RSSM Library - Login");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        // ===================== BACKGROUND (light, airy gradient) =====================
        JPanel background = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, new Color(248, 250, 255),
                                                     0, getHeight(), new Color(225, 233, 248));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // subtle soft accent circles for depth
                g2.setColor(new Color(210, 224, 250, 110));
                g2.fillOval(-120, -120, 360, 360);
                g2.setColor(new Color(225, 235, 255, 130));
                g2.fillOval(getWidth() - 260, getHeight() - 260, 380, 380);
            }
        };
        background.setLayout(new BorderLayout());
        background.setOpaque(false);
        f.setContentPane(background);

        // ===================== HEADER (soft light bar, not heavy navy) =====================
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 0, 3)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 255, 255),
                                                     0, getHeight(), new Color(238, 244, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setOpaque(false);
        headerPanel.setPreferredSize(new Dimension(0, 88));
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)
        ));

        JLabel headerLabel = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(new Color(40, 65, 140));

        JLabel subHeaderLabel = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        subHeaderLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subHeaderLabel.setForeground(new Color(110, 130, 175));

        headerPanel.add(headerLabel);
        headerPanel.add(subHeaderLabel);
        background.add(headerPanel, BorderLayout.NORTH);

        // ===================== CENTER WRAPPER =====================
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        // ===================== CARD — white glass, soft shadow =====================
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int arc = 26;
                int w = getWidth(), h = getHeight();

                // Soft layered drop shadow (lighter than before)
                for (int i = 14; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 5, w - i * 2, h - i * 2, arc, arc));
                }

                // Card background — near-white glass
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));

                // Top accent stripe — soft pastel gradient
                GradientPaint stripe = new GradientPaint(0, 0, new Color(120, 165, 255),
                                                         w, 0, new Color(160, 200, 255));
                g2.setPaint(stripe);
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, 5, arc, arc));
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fillRect(0, 5, w - 8, 10);

                // Thin outer border for definition
                g2.setColor(new Color(225, 234, 250));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 9, h - 9, arc, arc));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(38, 46, 38, 46));
        card.setPreferredSize(new Dimension(440, 440));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // ---- TITLE ----
        JLabel title = new JLabel("Library Login", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(title, gbc);

        // ---- SUBTITLE ----
        JLabel subtitle = new JLabel("Sign in with your admin credentials", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 22, 0);
        card.add(subtitle, gbc);

        // ---- DIVIDER ----
        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 22, 0);
        card.add(div, gbc);

        // ---- ADMIN ID LABEL ----
        JLabel userLabel = new JLabel("Admin ID");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        userLabel.setForeground(new Color(90, 115, 180));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 5, 0);
        card.add(userLabel, gbc);

        // ---- ADMIN ID FIELD ----
        JTextField t1 = makeInputField();
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 16, 0);
        card.add(t1, gbc);

        // ---- PASSWORD LABEL ----
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        passLabel.setForeground(new Color(90, 115, 180));
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 5, 0);
        card.add(passLabel, gbc);

        // ---- PASSWORD ROW ----
        JPanel passRow = new JPanel(new BorderLayout(6, 0));
        passRow.setOpaque(false);

        JPasswordField t2 = new JPasswordField();
        styleInputField(t2);

        // Show/Hide button — soft light pill style
        JButton viewPassBtn = new JButton("Show") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Soft shadow
                g2.setColor(new Color(150, 175, 220, 60));
                g2.fill(new RoundRectangle2D.Float(2, 3, getWidth() - 2, getHeight() - 2, 12, 12));
                // Body gradient — light pastel
                GradientPaint gp = new GradientPaint(0, 0, new Color(240, 245, 255),
                                                     0, getHeight(), new Color(222, 232, 250));
                g2.setPaint(gp);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 2, getHeight() - 3, 12, 12));
                // Border
                g2.setColor(new Color(195, 212, 240));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 3, getHeight() - 4, 12, 12));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        viewPassBtn.setPreferredSize(new Dimension(64, 44));
        viewPassBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        viewPassBtn.setForeground(new Color(60, 95, 180));
        viewPassBtn.setOpaque(false);
        viewPassBtn.setContentAreaFilled(false);
        viewPassBtn.setFocusPainted(false);
        viewPassBtn.setBorderPainted(false);
        viewPassBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        passRow.add(t2, BorderLayout.CENTER);
        passRow.add(viewPassBtn, BorderLayout.EAST);

        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 32, 0);
        card.add(passRow, gbc);

        // ---- LOGIN BUTTON — light-bright gradient (uses shared GradientButton.java) ----
        GradientButton loginBtn = new GradientButton(
            "Sign In",
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255)
        );
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setPreferredSize(new Dimension(0, 52));
        loginBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 14, 20));

        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(loginBtn, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);

        // ===================== FOOTER =====================
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);
        footer.setPreferredSize(new Dimension(0, 38));
        JLabel footerLabel = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(120, 140, 185));
        footer.add(footerLabel);
        background.add(footer, BorderLayout.SOUTH);

        // ===================== LOGIC (unchanged) =====================
        Runnable loginAction = () -> {
            String admin    = t1.getText().trim();
            String password = new String(t2.getPassword());
            if (admin.equals("RSSM") && password.equals("suraj@1")) {
                new Dashboard();
                f.dispose();
            } else {
                JOptionPane.showMessageDialog(f, "Wrong ID or Password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        };

        loginBtn.addActionListener(e -> loginAction.run());

        KeyAdapter enterKey = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) loginAction.run();
            }
        };
        t1.addKeyListener(enterKey);
        t2.addKeyListener(enterKey);

        viewPassBtn.addActionListener(e -> {
            if (isPasswordVisible) {
                t2.setEchoChar('\u2022');
                viewPassBtn.setText("Show");
                isPasswordVisible = false;
            } else {
                t2.setEchoChar((char) 0);
                viewPassBtn.setText("Hide");
                isPasswordVisible = true;
            }
        });

        // ===================== FRAME SETTINGS =====================
        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(800, 600));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ===================== INPUT FIELD FACTORY =====================
    private JTextField makeInputField() {
        JTextField tf = new JTextField();
        styleInputField(tf);
        return tf;
    }

    private void styleInputField(JTextField tf) {
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setForeground(new Color(45, 65, 120));
        tf.setCaretColor(new Color(90, 140, 255));
        tf.setBackground(new Color(248, 250, 255));
        tf.setOpaque(true);
        tf.setPreferredSize(new Dimension(0, 44));
        tf.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(new Color(210, 222, 245), new Color(180, 198, 235), 12),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBackground(new Color(241, 246, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(new Color(120, 165, 255), new Color(95, 145, 245), 12),
                    BorderFactory.createEmptyBorder(5, 11, 5, 11)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBackground(new Color(248, 250, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(new Color(210, 222, 245), new Color(180, 198, 235), 12),
                    BorderFactory.createEmptyBorder(6, 12, 6, 12)));
            }
        });
    }

    // ===================== ROUNDED BORDER =====================
    static class RoundedBorder extends AbstractBorder {
        private final Color color, shadow;
        private final int radius;

        RoundedBorder(Color color, Color shadow, int radius) {
            this.color = color; this.shadow = shadow; this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(shadow);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new RoundRectangle2D.Float(x + 1, y + 1, w - 3, h - 3, radius, radius));
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1f));
            g2.draw(new RoundRectangle2D.Float(x, y, w - 2, h - 2, radius, radius));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }
    }

    // ===================== DROP SHADOW BORDER =====================
    public static class DropShadowBorder extends AbstractBorder {
        private final int shadowSize;
        public DropShadowBorder(int shadowSize) { this.shadowSize = shadowSize; }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 0; i < shadowSize; i++) {
                g2d.setColor(new Color(0, 0, 0, (shadowSize - i) * 3));
                g2d.drawRoundRect(x + i, y + i, width - 1 - (i * 2), height - 1 - (i * 2), 10, 10);
            }
            g2d.dispose();
        }
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(shadowSize, shadowSize, shadowSize, shadowSize);
        }
    }
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        SwingUtilities.invokeLater(Login::new);
    }
}