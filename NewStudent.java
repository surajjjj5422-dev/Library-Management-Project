package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;

public class NewStudent {

    public NewStudent() {

        JFrame f = new JFrame("New Student - RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        JPanel background = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, new Color(248, 250, 255), 0, getHeight(), new Color(225, 233, 248)));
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

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 24, w = getWidth(), h = getHeight();
                for (int i = 12; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 4, w - i * 2, h - i * 2, arc, arc));
                }
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));
                g2.setPaint(new GradientPaint(0, 0, new Color(120, 165, 255), w, 0, new Color(160, 200, 255)));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, 5, arc, arc));
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fillRect(0, 5, w - 8, 10);
                g2.setColor(new Color(225, 234, 250));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 9, h - 9, arc, arc));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(34, 44, 34, 44));
        card.setPreferredSize(new Dimension(450, 620));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel title = new JLabel("Create Student Account", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(8, 0, 4, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Fill all details to register student", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(subtitle, gbc);

        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div, gbc);

        String[] labels = {"STUDENT NAME", "COURSE", "SEMESTER", "AGE", "MOBILE", "EMAIL"};
        JTextField[] fields = new JTextField[6];

        for (int i = 0; i < 6; i++) {
            gbc.gridy = 3 + i * 2;
            gbc.insets = new Insets(0, 0, 3, 0);
            card.add(makeSmallLabel(labels[i]), gbc);

            fields[i] = makeField();

            // Mobile field: allow only digits, max 10
            if (i == 4) {
                fields[i].addKeyListener(new KeyAdapter() {
                    @Override public void keyTyped(KeyEvent e) {
                        char c = e.getKeyChar();
                        JTextField src = (JTextField) e.getSource();
                        // Only digits allowed
                        if (!Character.isDigit(c)) {
                            e.consume();
                            return;
                        }
                        // Max 10 digits
                        if (src.getText().length() >= 10) {
                            e.consume();
                        }
                    }
                });
            }

            gbc.gridy = 4 + i * 2;
            gbc.insets = new Insets(0, 0, i == 5 ? 22 : 10, 0);
            card.add(fields[i], gbc);
        }

        JLabel errorLabel = new JLabel("", JLabel.CENTER);
        errorLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        errorLabel.setForeground(new Color(210, 70, 70));
        gbc.gridy = 15; gbc.insets = new Insets(0, 0, 6, 0);
        card.add(errorLabel, gbc);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);

        GradientButton createBtn = makeDashBtn("CREATE",
            new Color(70, 180, 120), new Color(45, 150, 95),
            new Color(95, 205, 145), new Color(70, 180, 120));
        GradientButton backBtn = makeDashBtn("BACK",
            new Color(225, 110, 100), new Color(195, 80, 75),
            new Color(240, 140, 130), new Color(220, 105, 95));

        btnRow.add(createBtn);
        btnRow.add(backBtn);
        gbc.gridy = 16; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnRow, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== LOGIC (unchanged) =====================
        createBtn.addActionListener(e -> {
            errorLabel.setText("");

            // Empty check
            String[] fieldNames = {"Student Name", "Course", "Semester", "Age", "Mobile", "Email"};
            for (int i = 0; i < 6; i++) {
                if (fields[i].getText().trim().isEmpty()) {
                    errorLabel.setText(fieldNames[i] + " is required!");
                    fields[i].requestFocus();
                    return;
                }
            }

            // Mobile: exactly 10 digits (keyboard filter already blocks non-digits)
            String mobile = fields[4].getText().trim();
            if (mobile.length() != 10) {
                errorLabel.setText("Mobile number must be exactly 10 digits!");
                fields[4].requestFocus();
                return;
            }

            // Email: basic format validation
            String email = fields[5].getText().trim();
            if (!email.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$")) {
                errorLabel.setText("Enter a valid email (e.g. name@example.com)!");
                fields[5].requestFocus();
                return;
            }

            String uniqueID = "STU-" + ((int)(Math.random() * 9000) + 1000);
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO students(student_id, student_name, course, semester, age, mobile, email) VALUES(?,?,?,?,?,?,?)");
                pst.setString(1, uniqueID);
                for (int i = 0; i < 6; i++) pst.setString(i + 2, fields[i].getText().trim());
                pst.executeUpdate();
                EmailService.sendAccountCreatedEmail(
                                fields[5].getText().trim(),   // email field
                                fields[0].getText().trim(),   // student name field
                                uniqueID,
                                fields[1].getText().trim(),   // course field
                                fields[2].getText().trim()    // semester field
                            );
            } catch (Exception ex) {
                errorLabel.setText("DB Error: " + ex.getMessage());
                return;
            }
            showSuccessDialog(f, uniqueID, fields[0].getText().trim());
        });

        backBtn.addActionListener(e -> { new Dashboard(); f.dispose(); });

        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(800, 600));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ===================== SUCCESS DIALOG =====================
    private void showSuccessDialog(JFrame parent, String studentID, String studentName) {
        JDialog dialog = new JDialog(parent, "Registration Successful", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(430, 300);
        dialog.setLocationRelativeTo(parent);
        dialog.getContentPane().setBackground(new Color(245, 248, 255));

        JPanel dHeader = new JPanel(new FlowLayout(FlowLayout.CENTER)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255), 0, getHeight(), new Color(238, 244, 255)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        dHeader.setOpaque(false);
        dHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)));
        dHeader.setPreferredSize(new Dimension(0, 52));
        JLabel dTitle = new JLabel("Student Registered Successfully!");
        dTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        dTitle.setForeground(new Color(40, 65, 140));
        dHeader.add(dTitle);
        dialog.add(dHeader, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(new Color(250, 252, 255));
        content.setBorder(BorderFactory.createEmptyBorder(22, 32, 22, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel nameLabel = new JLabel("Name: " + studentName, JLabel.CENTER);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        nameLabel.setForeground(new Color(120, 140, 180));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 14, 0);
        content.add(nameLabel, gbc);

        JLabel idHeading = makeSmallLabel("YOUR STUDENT ID");
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 5, 0);
        content.add(idHeading, gbc);

        JPanel idRow = new JPanel(new BorderLayout(8, 0));
        idRow.setOpaque(false);

        JTextField idField = new JTextField(studentID);
        idField.setFont(new Font("Segoe UI", Font.BOLD, 16));
        idField.setForeground(new Color(50, 90, 210));
        idField.setBackground(new Color(241, 246, 255));
        idField.setOpaque(true);
        idField.setEditable(false);
        idField.setHorizontalAlignment(JTextField.CENTER);
        idField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 210, 250), 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        GradientButton copyBtn = new GradientButton("Copy",
            new Color(130, 110, 230), new Color(100, 80, 200),
            new Color(155, 135, 250), new Color(130, 110, 230));
        copyBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        copyBtn.setForeground(Color.WHITE);
        copyBtn.setPreferredSize(new Dimension(95, 40));
        copyBtn.setBorder(BorderFactory.createEmptyBorder(4, 10, 8, 10));
        copyBtn.addActionListener(e -> {
            StringSelection sel = new StringSelection(studentID);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
            copyBtn.setText("Copied");
            Timer t = new Timer(1500, ev -> copyBtn.setText("Copy"));
            t.setRepeats(false); t.start();
        });

        idRow.add(idField, BorderLayout.CENTER);
        idRow.add(copyBtn, BorderLayout.EAST);
            gbc.gridy = 2; gbc.insets = new Insets(0, 0, 22, 0);
            content.add(idRow, gbc);

            GradientButton okBtn = new GradientButton("OK — Go to Dashboard",
                new Color(100, 150, 255), new Color(70, 120, 235),
                new Color(140, 180, 255), new Color(100, 150, 255));

        
        okBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        okBtn.setForeground(Color.WHITE);
        okBtn.setPreferredSize(new Dimension(0, 46));
        okBtn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
        okBtn.addActionListener(e -> { dialog.dispose(); new Dashboard(); parent.dispose(); });
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 0, 0);
        content.add(okBtn, gbc);

        dialog.add(content, BorderLayout.CENTER);
        dialog.setVisible(true);
    }

    // ===================== UI HELPERS =====================

    private JPanel buildHeader() {
        JPanel h = new JPanel(new GridLayout(2, 1, 0, 3)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255), 0, getHeight(), new Color(238, 244, 255)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setOpaque(false);
        h.setPreferredSize(new Dimension(0, 88));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 222, 245)),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)));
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
        fp.setPreferredSize(new Dimension(0, 38));
        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(120, 140, 185));
        fp.add(fl);
        return fp;
    }

    private GradientButton makeDashBtn(String text, Color c1, Color c2, Color h1, Color h2) {
        GradientButton btn = new GradientButton(text, c1, c2, h1, h2);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(0, 50));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
        return btn;
    }

    private JLabel makeSmallLabel(String text) {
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
        tf.setPreferredSize(new Dimension(0, 40));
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
}