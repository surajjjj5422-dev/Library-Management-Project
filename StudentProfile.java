package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class StudentProfile {

    // ── Palette (light theme, matches Login/Dashboard) ─────────────────────────
    private static final Color BG_LIGHT_1 = new Color(248, 250, 255);
    private static final Color BG_LIGHT_2 = new Color(225, 233, 248);
    private static final Color BG_CARD    = new Color(255, 255, 255);
    private static final Color BG_ROW     = new Color(241, 246, 255);
    private static final Color ACCENT_1   = new Color(100, 150, 255);  // blue
    private static final Color ACCENT_2   = new Color(60, 175, 130);   // green
    private static final Color ACCENT_RED = new Color(225, 110, 100);  // red
    private static final Color ACCENT_AMB = new Color(215, 165, 60);   // amber
    private static final Color TEXT_PRI   = new Color(45, 65, 120);
    private static final Color TEXT_SEC   = new Color(120, 140, 180);
    private static final Color BORDER_CLR = new Color(210, 222, 245);

    // ── In-memory issued books store ─────────────────────────────────────────
    private static final List<String[]> issuedBooks = new ArrayList<>();
    // columns: BookTitle, BookID, IssueDate, DueDate, Status

    private final String studentName;
    private final String studentId;
    private JFrame f;

    public StudentProfile(String id, String name, String course,
                          String sem, String age, String mobile, String email) {
        this.studentId   = id;
        this.studentName = name;

        f = new JFrame("Student Profile – RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, BG_LIGHT_1, 0, getHeight(), BG_LIGHT_2));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        root.setOpaque(true);
        f.setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);

        // ── Tabbed body ───────────────────────────────────────────────────────
        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        tabs.setBackground(BG_LIGHT_1);
        tabs.setForeground(TEXT_PRI);
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.setOpaque(false);

        tabs.addTab("Profile",     buildProfileTab(id, name, course, sem, age, mobile, email));
        tabs.addTab("Issue Book",  buildIssueBookTab());
        tabs.addTab("Return Book", buildReturnBookTab());
        tabs.addTab("My Books",    buildMyBooksTab());

        root.add(tabs, BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);

        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(900, 650));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TAB 1 – Profile
    // ═════════════════════════════════════════════════════════════════════════
    private JPanel buildProfileTab(String id, String name, String course,
                                   String sem, String age, String mobile, String email) {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        JPanel card = roundedCard(490, 520);

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.weightx = 1;

        // Avatar circle
        JLabel avatar = new JLabel(buildAvatarIcon(name), JLabel.CENTER);
        g.gridy = 0; g.insets = new Insets(0, 0, 6, 0);
        card.add(avatar, g);

        addCenteredLabel(card, g, 1, "STUDENT PROFILE", 18, Font.BOLD, TEXT_PRI, new Insets(0,0,2,0));
        addCenteredLabel(card, g, 2, "Welcome, " + name + "!", 12, Font.PLAIN, ACCENT_2, new Insets(0,0,14,0));

        // Divider
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_CLR);
        g.gridy = 3; g.insets = new Insets(0, 0, 14, 0);
        card.add(sep, g);

        // Info rows
        Object[][] rows = {
            { "Student ID",  id},
            {"Name",        name},
            {"Course",      course},
            {"Semester",    sem},
            {"Age",         age},
            {"Mobile",      mobile},
            {"Email",       email}
        };
        for (int i = 0; i < rows.length; i++) {
            g.gridy = 4 + i;
            g.insets = new Insets(0, 0, i == rows.length - 1 ? 18 : 5, 0);
            card.add(infoRow((String)rows[i][0], (String)rows[i][1]), g);
        }

        // Buttons
        JPanel btns = new JPanel(new GridLayout(1, 2, 12, 0));
        btns.setOpaque(false);

        JButton libBtn = pillButton("Library Menu", ACCENT_1);
        JButton outBtn = pillButton("Logout",       ACCENT_RED);
        libBtn.addActionListener(e -> { new LibraryMenu(); f.dispose(); });
        outBtn.addActionListener(e -> { new Dashboard();   f.dispose(); });
        btns.add(libBtn); btns.add(outBtn);

        g.gridy = 4 + rows.length; g.insets = new Insets(0, 0, 0, 0);
        card.add(btns, g);

        wrapper.add(card);
        return wrapper;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TAB 2 – Issue Book
    // ═════════════════════════════════════════════════════════════════════════
    private JPanel buildIssueBookTab() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        JPanel card = roundedCard(520, 440);
        card.setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.weightx = 1;

        addCenteredLabel(card, g, 0, "Issue a Book", 17, Font.BOLD, TEXT_PRI, new Insets(0,0,4,0));
        addCenteredLabel(card, g, 1, "Enter book details to issue", 11, Font.PLAIN, TEXT_SEC, new Insets(0,0,16,0));

        JSeparator sep = new JSeparator(); sep.setForeground(BORDER_CLR);
        g.gridy = 2; g.insets = new Insets(0,0,18,0); card.add(sep, g);

        // Fields
        JTextField titleField  = styledField("e.g. Introduction to Java");
        JTextField bookIdField = styledField("e.g. BK-1042");
        JTextField daysField   = styledField("e.g. 14");

        g.gridy = 3; g.insets = new Insets(0,0,8,0);
        card.add(formRow("Book Title", titleField), g);
        g.gridy = 4; card.add(formRow("Book ID / Accession No.", bookIdField), g);
        g.gridy = 5; card.add(formRow("Issue Duration (days)", daysField), g);

        // Status label
        JLabel status = statusLabel("");
        g.gridy = 6; g.insets = new Insets(6,0,6,0); card.add(status, g);

        // Issue button
        JButton issueBtn = pillButton("Issue Book", ACCENT_2);
        issueBtn.setForeground(Color.WHITE);
        g.gridy = 7; g.insets = new Insets(4,0,0,0); card.add(issueBtn, g);

        issueBtn.addActionListener(e -> {
            String title  = titleField.getText().trim();
            String bookId = bookIdField.getText().trim();
            String days   = daysField.getText().trim();

            if (title.isEmpty() || bookId.isEmpty() || days.isEmpty()) {
                status.setText("Please fill in all fields.");
                status.setForeground(ACCENT_AMB);
                return;
            }
            int d;
            try { d = Integer.parseInt(days); if (d <= 0) throw new NumberFormatException(); }
            catch (NumberFormatException ex) {
                status.setText("Duration must be a positive number.");
                status.setForeground(ACCENT_AMB); return;
            }
            // Check duplicate book ID
            for (String[] b : issuedBooks) {
                if (b[1].equalsIgnoreCase(bookId) && b[4].equals("Issued")) {
                    status.setText("Book ID already issued and not returned.");
                    status.setForeground(ACCENT_RED); return;
                }
            }
            LocalDate today = LocalDate.now();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            issuedBooks.add(new String[]{
                title, bookId,
                today.format(fmt),
                today.plusDays(d).format(fmt),
                "Issued"
            });
            status.setText("Book issued successfully! Due: " + today.plusDays(d).format(fmt));
            status.setForeground(ACCENT_2);
            titleField.setText(""); bookIdField.setText(""); daysField.setText("");
        });

        wrapper.add(card);
        return wrapper;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TAB 3 – Return Book
    // ═════════════════════════════════════════════════════════════════════════
    private JPanel buildReturnBookTab() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        JPanel card = roundedCard(520, 360);
        card.setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.weightx = 1;

        addCenteredLabel(card, g, 0, "Return a Book", 17, Font.BOLD, TEXT_PRI, new Insets(0,0,4,0));
        addCenteredLabel(card, g, 1, "Enter the Book ID to mark as returned", 11, Font.PLAIN, TEXT_SEC, new Insets(0,0,16,0));

        JSeparator sep = new JSeparator(); sep.setForeground(BORDER_CLR);
        g.gridy = 2; g.insets = new Insets(0,0,18,0); card.add(sep, g);

        JTextField returnIdField = styledField("e.g. BK-1042");
        g.gridy = 3; g.insets = new Insets(0,0,8,0);
        card.add(formRow("Book ID / Accession No.", returnIdField), g);

        JLabel status = statusLabel("");
        g.gridy = 4; g.insets = new Insets(6,0,6,0); card.add(status, g);

        JButton returnBtn = pillButton("Return Book", ACCENT_AMB);
        returnBtn.setForeground(Color.WHITE);
        g.gridy = 5; g.insets = new Insets(4,0,0,0); card.add(returnBtn, g);

        returnBtn.addActionListener(e -> {
            String bookId = returnIdField.getText().trim();
            if (bookId.isEmpty()) {
                status.setText("Please enter a Book ID.");
                status.setForeground(ACCENT_AMB); return;
            }
            boolean found = false;
            for (String[] b : issuedBooks) {
                if (b[1].equalsIgnoreCase(bookId) && b[4].equals("Issued")) {
                    b[4] = "Returned";
                    LocalDate due = LocalDate.parse(b[3], DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                    if (LocalDate.now().isAfter(due)) {
                        long fine = java.time.temporal.ChronoUnit.DAYS.between(due, LocalDate.now()) * 2L;
                        status.setText("Returned. Fine: ₹" + fine + " (overdue).");
                        status.setForeground(ACCENT_RED);
                    } else {
                        status.setText("Book returned successfully. No fine.");
                        status.setForeground(ACCENT_2);
                    }
                    found = true; break;
                }
            }
            if (!found) {
                status.setText("No active issue found for Book ID: " + bookId);
                status.setForeground(ACCENT_RED);
            }
            returnIdField.setText("");
        });

        wrapper.add(card);
        return wrapper;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TAB 4 – My Books (live table)
    // ═════════════════════════════════════════════════════════════════════════
    private JPanel buildMyBooksTab() {
        JPanel outer = new JPanel(new BorderLayout(0, 14));
        outer.setOpaque(false);
        outer.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Issued Books History", JLabel.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(TEXT_PRI);
        outer.add(title, BorderLayout.NORTH);

        String[] cols = {"Book Title", "Book ID", "Issue Date", "Due Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable table = new JTable(model) {
            @Override public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                String status = (String) getModel().getValueAt(row, 4);
                c.setBackground("Returned".equals(status) ? new Color(225, 245, 235) : BG_ROW);
                c.setForeground("Returned".equals(status) ? new Color(40, 150, 100) :
                                "Issued".equals(status) ? new Color(180, 130, 30) : TEXT_PRI);
                if (isRowSelected(row)) c.setBackground(new Color(210, 225, 255));
                return c;
            }
        };
        table.setBackground(BG_ROW);
        table.setForeground(TEXT_PRI);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER_CLR);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.getTableHeader().setBackground(BG_CARD);
        table.getTableHeader().setForeground(TEXT_SEC);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0,0,2,0,BORDER_CLR));

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(BG_ROW);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_CLR, 1));

        // Refresh button
        JButton refresh = pillButton("Refresh", ACCENT_1);
        refresh.setPreferredSize(new Dimension(130, 36));
        refresh.addActionListener(e -> {
            model.setRowCount(0);
            for (String[] b : issuedBooks) model.addRow(b);
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(refresh);

        outer.add(scroll, BorderLayout.CENTER);
        outer.add(bottom, BorderLayout.SOUTH);
        return outer;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // Header / Footer
    // ═════════════════════════════════════════════════════════════════════════
    private JPanel buildHeader() {
        JPanel h = new JPanel(new GridLayout(2, 1, 0, 2)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255),
                                              0, getHeight(), new Color(238, 244, 255)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setOpaque(false);
        h.setPreferredSize(new Dimension(0, 78));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_CLR),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)));
        JLabel l1 = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 18)); l1.setForeground(new Color(40, 65, 140));
        JLabel l2 = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12)); l2.setForeground(new Color(110, 130, 175));
        h.add(l1); h.add(l2);
        return h;
    }

    private JPanel buildFooter() {
        JPanel fp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fp.setOpaque(false);
        fp.setPreferredSize(new Dimension(0, 34));
        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(120, 140, 185));
        fp.add(fl);
        return fp;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // Helpers
    // ═════════════════════════════════════════════════════════════════════════

    /** A card panel with soft shadow, rounded corners, light glass look */
    private JPanel roundedCard(int w, int h) {
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 24, cw = getWidth(), ch = getHeight();

                // Soft layered drop shadow
                for (int i = 12; i > 0; i--) {
                    g2.setColor(new Color(150, 175, 220, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 4, cw - i * 2, ch - i * 2, arc, arc));
                }

                // Card background
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Float(0, 0, cw - 8, ch - 8, arc, arc));

                // Top accent stripe
                g2.setPaint(new GradientPaint(0, 0, new Color(120, 165, 255), cw, 0, new Color(160, 200, 255)));
                g2.fill(new RoundRectangle2D.Float(0, 0, cw - 8, 5, arc, arc));
                g2.setColor(BG_CARD);
                g2.fillRect(0, 5, cw - 8, 10);

                // Border
                g2.setColor(BORDER_CLR);
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, cw - 9, ch - 9, arc, arc));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(w, h));
        card.setBorder(BorderFactory.createEmptyBorder(28, 36, 26, 36));
        return card;
    }

    private void addCenteredLabel(JPanel card, GridBagConstraints g,
                                   int row, String text, int size, int style,
                                   Color color, Insets insets) {
        JLabel lbl = new JLabel(text, JLabel.CENTER);
        lbl.setFont(new Font("Segoe UI", style, size));
        lbl.setForeground(color);
        g.gridy = row; g.insets = insets;
        card.add(lbl, g);
    }

    private JPanel infoRow(String key, String value) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setBackground(BG_ROW);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_CLR),
            BorderFactory.createEmptyBorder(9, 14, 9, 14)));
        JLabel k = new JLabel(key);
        k.setFont(new Font("Segoe UI", Font.BOLD, 11));
        k.setForeground(new Color(90, 115, 180));
        k.setPreferredSize(new Dimension(148, 20));
        JLabel v = new JLabel(value != null && !value.isEmpty() ? value : "—");
        v.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        v.setForeground(TEXT_PRI);
        row.add(k, BorderLayout.WEST);
        row.add(v, BorderLayout.CENTER);
        return row;
    }

    private JPanel formRow(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout(0, 5));
        row.setOpaque(false);
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(90, 115, 180));
        row.add(lbl, BorderLayout.NORTH);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    private JTextField styledField(String placeholder) {
        JTextField tf = new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setColor(new Color(150, 165, 200));
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    g2.drawString(placeholder, 10, getHeight() / 2 + 5);
                    g2.dispose();
                }
            }
        };
        tf.setBackground(new Color(248, 250, 255));
        tf.setForeground(TEXT_PRI);
        tf.setCaretColor(ACCENT_1);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_CLR, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        tf.setPreferredSize(new Dimension(0, 40));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBackground(new Color(241, 246, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(120, 165, 255), 2),
                    BorderFactory.createEmptyBorder(7, 9, 7, 9)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBackground(new Color(248, 250, 255));
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_CLR, 1),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)));
            }
        });
        return tf;
    }

    private JLabel statusLabel(String text) {
        JLabel lbl = new JLabel(text, JLabel.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(ACCENT_2);
        return lbl;
    }

    private JButton pillButton(String text, Color bg) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? bg.darker() :
                             getModel().isRollover() ? bg.brighter() : bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 26, 26));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(0, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Simple colored circle with initials */
    private ImageIcon buildAvatarIcon(String name) {
        int sz = 56;
        java.awt.image.BufferedImage img =
            new java.awt.image.BufferedImage(sz, sz, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(ACCENT_1);
        g2.fillOval(0, 0, sz, sz);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 22));
        String init = name != null && name.length() > 0
                      ? String.valueOf(name.charAt(0)).toUpperCase() : "?";
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(init,
            (sz - fm.stringWidth(init)) / 2,
            (sz - fm.getHeight()) / 2 + fm.getAscent());
        g2.dispose();
        return new ImageIcon(img);
    }
}