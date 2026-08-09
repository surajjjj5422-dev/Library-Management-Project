package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentLogin {

    public StudentLogin() {

        JFrame f = new JFrame("Student Login - RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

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

        // ===================== CARD =====================
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 24, w = getWidth(), h = getHeight();

                for (int i = 12; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new java.awt.geom.RoundRectangle2D.Float(i, i + 4, w - i * 2, h - i * 2, arc, arc));
                }

                g2.setColor(new Color(255, 255, 255, 245));
                g2.fill(new java.awt.geom.RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));

                g2.setPaint(new GradientPaint(0, 0, new Color(120, 165, 255), w, 0, new Color(160, 200, 255)));
                g2.fill(new java.awt.geom.RoundRectangle2D.Float(0, 0, w - 8, 5, arc, arc));
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fillRect(0, 5, w - 8, 10);

                g2.setColor(new Color(225, 234, 250));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new java.awt.geom.RoundRectangle2D.Float(0, 0, w - 9, h - 9, arc, arc));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        card.setPreferredSize(new Dimension(420, 360));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        // Title
        JLabel title = new JLabel("STUDENT LOGIN", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(8, 0, 2, 0);
        card.add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("Enter your Student ID to login", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(subtitle, gbc);

        // Divider
        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div, gbc);

        // Student ID field
        JLabel l1 = makeLabel("STUDENT ID");
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(l1, gbc);

        JTextField t1 = makeField();
        t1.setPreferredSize(new Dimension(0, 42));
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(t1, gbc);

        // Forgot ID link
        JLabel forgetLink = new JLabel("Forgot Student ID? Click here", JLabel.RIGHT);
        forgetLink.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        forgetLink.setForeground(new Color(70, 120, 230));
        forgetLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 22, 0);
        card.add(forgetLink, gbc);

        // Buttons
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);

        GradientButton loginBtn = makeBlueBtn("LOGIN");
        GradientButton backBtn  = makeRedBtn("BACK");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setForeground(Color.WHITE);
        backBtn.setForeground(Color.WHITE);
        loginBtn.setPreferredSize(new Dimension(0, 50));
        backBtn.setPreferredSize(new Dimension(0, 50));
        loginBtn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
        backBtn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));

        btnRow.add(loginBtn);
        btnRow.add(backBtn);
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnRow, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== LOGIC (unchanged) =====================
        Runnable doLogin = () -> {
            String sid = t1.getText().trim();
            if (sid.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please enter Student ID!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("SELECT * FROM students WHERE student_id = ?");
                pst.setString(1, sid);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    new StudentProfile(
                        sid,
                        rs.getString("student_name"),
                        rs.getString("course"),
                        rs.getString("semester"),
                        rs.getString("age"),
                        rs.getString("mobile"),
                        rs.getString("email")
                    );
                    f.dispose();
                } else {
                    JOptionPane.showMessageDialog(f, "Student ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "DB Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        };

        loginBtn.addActionListener(e -> doLogin.run());
        t1.addActionListener(e -> doLogin.run());
        t1.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin.run();
            }
        });
        backBtn.addActionListener(e -> { new Dashboard(); f.dispose(); });

        forgetLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { showForgetDialog(f); }
            public void mouseEntered(MouseEvent e) { forgetLink.setForeground(new Color(100, 150, 255)); }
            public void mouseExited(MouseEvent e)  { forgetLink.setForeground(new Color(70, 120, 230)); }
        });

        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(800, 600));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ===================== FORGOT ID DIALOG =====================
    private void showForgetDialog(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Forgot Student ID", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(460, 380);
        dialog.setLocationRelativeTo(parent);
        dialog.getContentPane().setBackground(new Color(245, 248, 255));

        // Dialog header
        JPanel dHeader = new JPanel(new FlowLayout(FlowLayout.CENTER)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255),
                                              0, getHeight(), new Color(238, 244, 255)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        dHeader.setOpaque(false);
        dHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)));
        dHeader.setPreferredSize(new Dimension(0, 52));
        JLabel dTitle = new JLabel("Recover Student ID");
        dTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        dTitle.setForeground(new Color(40, 65, 140));
        dHeader.add(dTitle);
        dialog.add(dHeader, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(new Color(245, 248, 255));
        content.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel info = new JLabel("Enter your details to find your Student ID", JLabel.CENTER);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        info.setForeground(new Color(120, 140, 180));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 16, 0);
        content.add(info, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 3, 0);
        content.add(makeLabel("STUDENT NAME"), gbc);
        JTextField fn = makeField();
        fn.setPreferredSize(new Dimension(0, 38));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 10, 0);
        content.add(fn, gbc);

        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 3, 0);
        content.add(makeLabel("MOBILE"), gbc);
        JTextField fm = makeField();
        fm.setPreferredSize(new Dimension(0, 38));
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 10, 0);
        content.add(fm, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 3, 0);
        content.add(makeLabel("AGE"), gbc);
        JTextField fa = makeField();
        fa.setPreferredSize(new Dimension(0, 38));
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 16, 0);
        content.add(fa, gbc);

        // Result label
        JLabel resultLabel = new JLabel("", JLabel.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 14, 0);
        content.add(resultLabel, gbc);

        // Dialog buttons
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);

        GradientButton findBtn  = makeBlueBtn("FIND ID");
        GradientButton closeBtn = makeRedBtn("CLOSE");
        findBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        findBtn.setForeground(Color.WHITE);
        closeBtn.setForeground(Color.WHITE);
        findBtn.setPreferredSize(new Dimension(0, 44));
        closeBtn.setPreferredSize(new Dimension(0, 44));
        findBtn.setBorder(BorderFactory.createEmptyBorder(5, 14, 10, 14));
        closeBtn.setBorder(BorderFactory.createEmptyBorder(5, 14, 10, 14));

        btnRow.add(findBtn);
        btnRow.add(closeBtn);
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 0, 0);
        content.add(btnRow, gbc);

        dialog.add(content, BorderLayout.CENTER);
        closeBtn.addActionListener(e -> dialog.dispose());

        findBtn.addActionListener(e -> {
            String name   = fn.getText().trim();
            String mobile = fm.getText().trim();
            String age    = fa.getText().trim();

            if (name.isEmpty() || mobile.isEmpty() || age.isEmpty()) {
                resultLabel.setText("All fields required!");
                resultLabel.setForeground(new Color(210, 140, 30));
                return;
            }
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(
                    "SELECT student_id FROM students WHERE student_name=? AND mobile=? AND age=?");
                pst.setString(1, name);
                pst.setString(2, mobile);
                pst.setString(3, age);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    resultLabel.setText("Your ID:  " + rs.getString("student_id"));
                    resultLabel.setForeground(new Color(40, 160, 100));
                } else {
                    resultLabel.setText("No match found!");
                    resultLabel.setForeground(new Color(210, 70, 70));
                }
            } catch (Exception ex) {
                resultLabel.setText("DB Error: " + ex.getMessage());
                resultLabel.setForeground(new Color(210, 140, 30));
            }
        });

        dialog.setVisible(true);
    }

    // ===================== UI HELPERS =====================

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
        h.setPreferredSize(new Dimension(0, 82));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        JLabel l1 = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 20)); l1.setForeground(new Color(40, 65, 140));
        JLabel l2 = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12)); l2.setForeground(new Color(110, 130, 175));
        h.add(l1); h.add(l2);
        return h;
    }

    private JPanel buildFooter() {
        JPanel fp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fp.setOpaque(false);
        fp.setPreferredSize(new Dimension(0, 36));
        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(120, 140, 185));
        fp.add(fl);
        return fp;
    }

    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(90, 115, 180));
        return lbl;
    }

    private JTextField makeField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(new Color(45, 65, 120));
        tf.setCaretColor(new Color(90, 140, 255));
        tf.setBackground(new Color(248, 250, 255));
        tf.setOpaque(true);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 222, 245), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBackground(new Color(241, 246, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(120, 165, 255), 2),
                    BorderFactory.createEmptyBorder(3, 9, 3, 9)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBackground(new Color(248, 250, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(210, 222, 245), 1),
                    BorderFactory.createEmptyBorder(4, 10, 4, 10)));
            }
        });
        return tf;
    }

    // ===================== BUTTON FACTORIES =====================
    private GradientButton makeBlueBtn(String text) {
        return new GradientButton(text,
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255));
    }

    private GradientButton makeRedBtn(String text) {
        return new GradientButton(text,
            new Color(225, 110, 100), new Color(195, 80, 75),
            new Color(240, 140, 130), new Color(220, 105, 95));
    }
}