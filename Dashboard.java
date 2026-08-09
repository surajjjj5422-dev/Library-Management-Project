package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;

public class Dashboard {

    public Dashboard() {

        JFrame d = new JFrame("Dashboard - RSSM Library");
        d.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        d.setLayout(new BorderLayout());

        // ===================== BACKGROUND — light airy gradient =====================
        JPanel background = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, new Color(248, 250, 255),
                                              0, getHeight(), new Color(225, 233, 248)));
                g2.fillRect(0, 0, getWidth(), getHeight());

                // subtle soft accent circles for depth
                g2.setColor(new Color(210, 224, 250, 110));
                g2.fillOval(-120, -120, 360, 360);
                g2.setColor(new Color(225, 235, 255, 130));
                g2.fillOval(getWidth() - 260, getHeight() - 260, 380, 380);
            }
        };
        background.setOpaque(false);
        d.setContentPane(background);

        background.add(buildHeader(), BorderLayout.NORTH);

        // ===================== CENTER =====================
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        // ── Glassmorphism card — white with soft blue accents ──
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 26, w = getWidth(), h = getHeight();

                // Soft layered drop shadow
                for (int i = 14; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 5, w - i * 2, h - i * 2, arc, arc));
                }

                // Card background — near-white glass
                g2.setColor(new Color(255, 255, 255, 245));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));

                // Top accent stripe — soft pastel gradient
                g2.setPaint(new GradientPaint(0, 0, new Color(120, 165, 255), w, 0, new Color(160, 200, 255)));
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
        card.setBorder(BorderFactory.createEmptyBorder(30, 42, 32, 42));
        card.setPreferredSize(new Dimension(440, 470));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel title = new JLabel("STUDENT SECTION", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(8, 0, 2, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Select an option to proceed", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(subtitle, gbc);

        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div, gbc);

        JLabel adminLabel = new JLabel("ADMIN", JLabel.CENTER);
        adminLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        adminLabel.setForeground(new Color(90, 115, 180));
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(adminLabel, gbc);

        GradientButton createAccount = makeBlueBtn("Create Student Account");
        createAccount.setPreferredSize(new Dimension(0, 50));
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(createAccount, gbc);

        GradientButton searchStudent = makeBlueBtn("Search Student");
        searchStudent.setPreferredSize(new Dimension(0, 50));
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 20, 0);
        card.add(searchStudent, gbc);

        JLabel studentLabel = new JLabel("STUDENT", JLabel.CENTER);
        studentLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        studentLabel.setForeground(new Color(90, 115, 180));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(studentLabel, gbc);

        GradientButton studentLogin = makeTealBtn("Student Login");
        studentLogin.setPreferredSize(new Dimension(0, 50));
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 20, 0);
        card.add(studentLogin, gbc);

        GradientButton back = makeRedBtn("Back to Login");
        back.setPreferredSize(new Dimension(0, 48));
        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(back, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== ACTIONS =====================
        createAccount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { new NewStudent(); d.dispose(); }
        });
        back.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { new Login(); d.dispose(); }
        });
        searchStudent.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { showSearchDialog(d); }
        });
        studentLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { showStudentLoginDialog(d); }
        });

        d.setExtendedState(JFrame.MAXIMIZED_BOTH);
        d.setMinimumSize(new Dimension(800, 600));
        d.setLocationRelativeTo(null);
        d.setVisible(true);
    }

    // ===================== STUDENT LOGIN DIALOG =====================
    private void showStudentLoginDialog(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Student Login", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(420, 300);
        dialog.setLocationRelativeTo(parent);
        dialog.getContentPane().setBackground(new Color(245, 248, 255));

        JPanel dHeader = buildDialogHeader("Student Login");
        dialog.add(dHeader, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(new Color(245, 248, 255));
        content.setBorder(BorderFactory.createEmptyBorder(22, 32, 22, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel info = new JLabel("Enter your Student ID to login", JLabel.CENTER);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        info.setForeground(new Color(120, 140, 180));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 14, 0);
        content.add(info, gbc);

        JLabel idLabel = new JLabel("STUDENT ID");
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        idLabel.setForeground(new Color(90, 115, 180));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 4, 0);
        content.add(idLabel, gbc);

        JTextField idField = makeDialogField();
        idField.setPreferredSize(new Dimension(0, 40));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 6, 0);
        content.add(idField, gbc);

        JLabel forgetLink = new JLabel("Forgot Student ID? Click here", JLabel.RIGHT);
        forgetLink.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        forgetLink.setForeground(new Color(70, 120, 230));
        forgetLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 18, 0);
        content.add(forgetLink, gbc);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
        GradientButton loginBtn = makeBlueBtn("LOGIN");
        GradientButton closeBtn = makeRedBtn("CANCEL");
        loginBtn.setPreferredSize(new Dimension(0, 44));
        closeBtn.setPreferredSize(new Dimension(0, 44));
        btnRow.add(loginBtn);
        btnRow.add(closeBtn);
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 0, 0);
        content.add(btnRow, gbc);
        dialog.add(content, BorderLayout.CENTER);

        closeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { dialog.dispose(); }
        });

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                doStudentLogin(dialog, idField, parent);
            }
        });

        idField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doStudentLogin(dialog, idField, parent);
                }
            }
        });

        forgetLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { dialog.dispose(); showForgetIdDialog(parent); }
            public void mouseEntered(MouseEvent e) { forgetLink.setForeground(new Color(100, 150, 255)); }
            public void mouseExited(MouseEvent e)  { forgetLink.setForeground(new Color(70, 120, 230)); }
        });

        dialog.setVisible(true);
    }

    private void doStudentLogin(JDialog dialog, JTextField idField, JFrame parent) {
        String sid = idField.getText().trim();
        if (sid.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Please enter Student ID!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "SELECT student_name FROM students WHERE student_id = ?"
            );
            pst.setString(1, sid);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                String name = rs.getString("student_name");
                JOptionPane.showMessageDialog(dialog,
                    "Welcome, " + name + "!\nRedirecting to Library Menu...",
                    "Login Successful", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                new LibraryMenu();
                parent.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog,
                    "Student ID not found!",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(dialog, "DB Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===================== FORGOT ID DIALOG =====================
    private void showForgetIdDialog(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Forgot Student ID", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(440, 360);
        dialog.setLocationRelativeTo(parent);
        dialog.getContentPane().setBackground(new Color(245, 248, 255));

        JPanel dHeader = buildDialogHeader("Recover Student ID");
        dialog.add(dHeader, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(new Color(245, 248, 255));
        content.setBorder(BorderFactory.createEmptyBorder(20, 32, 20, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel info = new JLabel("Enter your details to recover Student ID", JLabel.CENTER);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        info.setForeground(new Color(120, 140, 180));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 14, 0);
        content.add(info, gbc);

        JLabel l1 = makeSmallLabel("STUDENT NAME");
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 4, 0); content.add(l1, gbc);
        JTextField fn = makeDialogField();
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 10, 0); content.add(fn, gbc);

        JLabel l2 = makeSmallLabel("MOBILE");
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 4, 0); content.add(l2, gbc);
        JTextField fm = makeDialogField();
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 10, 0); content.add(fm, gbc);

        JLabel l3 = makeSmallLabel("AGE");
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 4, 0); content.add(l3, gbc);
        JTextField fa = makeDialogField();
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 12, 0); content.add(fa, gbc);

        JLabel resultLabel = new JLabel("", JLabel.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 12, 0); content.add(resultLabel, gbc);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
        GradientButton findBtn  = makeBlueBtn("FIND ID");
        GradientButton closeBtn = makeRedBtn("CLOSE");
        findBtn.setPreferredSize(new Dimension(0, 44));
        closeBtn.setPreferredSize(new Dimension(0, 44));
        btnRow.add(findBtn); btnRow.add(closeBtn);
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 0, 0); content.add(btnRow, gbc);
        dialog.add(content, BorderLayout.CENTER);

        closeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { dialog.dispose(); }
        });

        findBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = fn.getText().trim();
                String mobile = fm.getText().trim();
                String age = fa.getText().trim();
                if (name.isEmpty() || mobile.isEmpty() || age.isEmpty()) {
                    resultLabel.setText("All fields required!");
                    resultLabel.setForeground(new Color(210, 140, 30)); return;
                }
                try {
                    Connection con = DBConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement(
                        "SELECT student_id FROM students WHERE student_name=? AND mobile=? AND age=?"
                    );
                    pst.setString(1, name); pst.setString(2, mobile); pst.setString(3, age);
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
            }
        });

        dialog.setVisible(true);
    }

    // ===================== SEARCH DIALOG =====================
    private void showSearchDialog(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Search Student", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(620, 620);
        dialog.setLocationRelativeTo(parent);
        dialog.getContentPane().setBackground(new Color(245, 248, 255));

        JPanel dHeader = buildDialogHeader("Search Student — Full Details");
        dialog.add(dHeader, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(new Color(245, 248, 255));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(14, 24, 10, 24));

        JTextField searchField = makeDialogField();
        searchField.setPreferredSize(new Dimension(0, 40));

        GradientButton searchBtn = makeBlueBtn("Search");
        searchBtn.setPreferredSize(new Dimension(120, 40));

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);
        dialog.add(searchPanel, BorderLayout.NORTH);

        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(new Color(245, 248, 255));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JScrollPane scrollPane = new JScrollPane(resultPanel);
        scrollPane.getViewport().setBackground(new Color(245, 248, 255));
        scrollPane.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(210, 222, 245)));
        dialog.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(new Color(245, 248, 255));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        GradientButton closeBtn = makeRedBtn("Close");
        closeBtn.setPreferredSize(new Dimension(140, 40));
        closeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { dialog.dispose(); }
        });
        bottomPanel.add(closeBtn);
        dialog.add(bottomPanel, BorderLayout.SOUTH);

        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                doSearch(searchField.getText().trim(), resultPanel);
            }
        });
        searchField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doSearch(searchField.getText().trim(), resultPanel);
                }
            }
        });

        dialog.setVisible(true);
    }

    private void doSearch(String sid, JPanel resultPanel) {
        resultPanel.removeAll();
        if (sid.isEmpty()) {
            addInfoLabel(resultPanel, "Please enter a Student ID.", new Color(210, 140, 30));
            resultPanel.revalidate(); resultPanel.repaint(); return;
        }
        try {
            Connection con = DBConnection.getConnection();

            // Student details
            PreparedStatement pst = con.prepareStatement("SELECT * FROM students WHERE student_id = ?");
            pst.setString(1, sid);
            ResultSet rs = pst.executeQuery();

            if (!rs.next()) {
                addInfoLabel(resultPanel, "No student found with ID: " + sid, new Color(210, 70, 70));
                resultPanel.revalidate(); resultPanel.repaint(); return;
            }

            addSectionHeader(resultPanel, "STUDENT DETAILS");
            addDetailRow(resultPanel, "Student ID",  rs.getString("student_id"),    new Color(241, 246, 255));
            addDetailRow(resultPanel, "Name",        rs.getString("student_name"),  new Color(241, 246, 255));
            addDetailRow(resultPanel, "Course",      rs.getString("course"),        new Color(241, 246, 255));
            addDetailRow(resultPanel, "Semester",    rs.getString("semester"),      new Color(241, 246, 255));
            addDetailRow(resultPanel, "Age",         rs.getString("age"),           new Color(241, 246, 255));
            addDetailRow(resultPanel, "Mobile",      rs.getString("mobile"),        new Color(241, 246, 255));
            addDetailRow(resultPanel, "Email",       rs.getString("email"),         new Color(241, 246, 255));
            resultPanel.add(Box.createVerticalStrut(14));

            // Issued books
            addSectionHeader(resultPanel, "ISSUED BOOKS");
            PreparedStatement issuePst = con.prepareStatement(
                "SELECT * FROM issue_books WHERE student_id = ?"
            );
            issuePst.setString(1, sid);
            ResultSet issueRs = issuePst.executeQuery();
            boolean hasIssued = false;
            while (issueRs.next()) {
                hasIssued = true;
                addDetailRow(resultPanel,
                    issueRs.getString("book_id"),
                    issueRs.getString("book_name") + "  |  " + issueRs.getString("issue_date"),
                    new Color(235, 242, 255));
            }
            if (!hasIssued) addInfoLabel(resultPanel, "   No books currently issued.", new Color(140, 155, 190));
            resultPanel.add(Box.createVerticalStrut(14));

            // Returned books
            addSectionHeader(resultPanel, "RETURNED BOOKS");
            PreparedStatement retPst = con.prepareStatement(
                "SELECT * FROM return_books WHERE student_id = ?"
            );
            retPst.setString(1, sid);
            ResultSet retRs = retPst.executeQuery();
            boolean hasReturned = false;
            while (retRs.next()) {
                hasReturned = true;
                addDetailRow(resultPanel,
                    retRs.getString("book_id"),
                    retRs.getString("book_name") + "  |  " + retRs.getString("return_date"),
                    new Color(230, 240, 255));
            }
            if (!hasReturned) addInfoLabel(resultPanel, "   No books returned yet.", new Color(140, 155, 190));

        } catch (Exception ex) {
            addInfoLabel(resultPanel, "DB Error: " + ex.getMessage(), new Color(210, 140, 30));
        }
        resultPanel.revalidate(); resultPanel.repaint();
    }

    private void addSectionHeader(JPanel panel, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(50, 140, 100));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(190, 225, 205)),
            BorderFactory.createEmptyBorder(4, 4, 6, 4)
        ));
        lbl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(5));
    }

    private void addDetailRow(JPanel panel, String key, String value, Color bg) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setBackground(bg);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 230, 248)),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel k = new JLabel(key);
        k.setFont(new Font("Segoe UI", Font.BOLD, 12));
        k.setForeground(new Color(90, 115, 180));
        k.setPreferredSize(new Dimension(130, 22));
        JLabel v = new JLabel(value != null ? value : "—");
        v.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        v.setForeground(new Color(45, 65, 120));
        row.add(k, BorderLayout.WEST);
        row.add(v, BorderLayout.CENTER);
        panel.add(row);
        panel.add(Box.createVerticalStrut(3));
    }

    private void addInfoLabel(JPanel panel, String text, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        panel.add(lbl);
    }

    // ===================== HEADER / FOOTER =====================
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
            BorderFactory.createEmptyBorder(10, 24, 10, 24)
        ));
        JLabel headerLabel = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(new Color(40, 65, 140));
        JLabel subHeaderLabel = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        subHeaderLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subHeaderLabel.setForeground(new Color(110, 130, 175));
        h.add(headerLabel);
        h.add(subHeaderLabel);
        return h;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);
        footer.setPreferredSize(new Dimension(0, 38));
        JLabel footerLabel = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setForeground(new Color(120, 140, 185));
        footer.add(footerLabel);
        return footer;
    }

    private JPanel buildDialogHeader(String text) {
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
        dHeader.setPreferredSize(new Dimension(0, 50));
        JLabel dTitle = new JLabel(text);
        dTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        dTitle.setForeground(new Color(40, 65, 140));
        dHeader.add(dTitle);
        return dHeader;
    }

    // ===================== BUTTON FACTORIES =====================
    private GradientButton makeBlueBtn(String text) {
        GradientButton btn = new GradientButton(text,
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255));
        styleBtn(btn);
        return btn;
    }

    private GradientButton makeTealBtn(String text) {
        GradientButton btn = new GradientButton(text,
            new Color(60, 175, 175), new Color(35, 145, 145),
            new Color(95, 205, 205), new Color(60, 175, 175));
        styleBtn(btn);
        return btn;
    }

    private GradientButton makeRedBtn(String text) {
        GradientButton btn = new GradientButton(text,
            new Color(225, 110, 100), new Color(195, 80, 75),
            new Color(240, 140, 130), new Color(220, 105, 95));
        styleBtn(btn);
        return btn;
    }

    private void styleBtn(GradientButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
    }

    // ===================== FIELD / LABEL HELPERS =====================
    private JLabel makeSmallLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(90, 115, 180));
        return lbl;
    }

    private JTextField makeDialogField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(new Color(45, 65, 120));
        tf.setCaretColor(new Color(90, 140, 255));
        tf.setBackground(new Color(248, 250, 255));
        tf.setOpaque(true);
        tf.setPreferredSize(new Dimension(0, 38));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 222, 245), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(120, 165, 255), 2),
                    BorderFactory.createEmptyBorder(3, 9, 3, 9)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(210, 222, 245), 1),
                    BorderFactory.createEmptyBorder(4, 10, 4, 10)));
            }
        });
        return tf;
    }
}