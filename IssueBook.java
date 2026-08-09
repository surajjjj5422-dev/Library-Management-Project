package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class IssueBook {
   public IssueBook() {
        JFrame f = new JFrame("Issue Book - RSSM Library");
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
        card.setBorder(BorderFactory.createEmptyBorder(34, 48, 34, 48));
        card.setPreferredSize(new Dimension(460, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        // Title
        JLabel title = new JLabel("Issue Book", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(35, 60, 135));
        gbc.gridy = 0; gbc.insets = new Insets(8, 0, 4, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Enter book and student details to issue", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(140, 155, 190));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 20, 0);
        card.add(subtitle, gbc);

        JSeparator div = new JSeparator();
        div.setForeground(new Color(228, 235, 250));
        div.setBackground(new Color(228, 235, 250));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div, gbc);

        // ── Student ID ──
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("STUDENT ID"), gbc);
        JTextField tStudentId = makeField(false);
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(tStudentId, gbc);

        // ── Book ID ──
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("BOOK ID"), gbc);
        JTextField tBookId = makeField(false);
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(tBookId, gbc);

        // ── Book Name ──
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("BOOK NAME"), gbc);
        JTextField tBookName = makeField(false);
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(tBookName, gbc);

        // ── Writer Name ──
        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("WRITER NAME"), gbc);
        JTextField tWriter = makeField(false);
        gbc.gridy = 10; gbc.insets = new Insets(0, 0, 12, 0);
        card.add(tWriter, gbc);

        // ── Issue Date — auto ──
        gbc.gridy = 11; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("ISSUE DATE  (Auto)"), gbc);
        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        JTextField tDate = makeField(true);
        tDate.setText(todayDate);
        tDate.setForeground(new Color(45, 150, 95));
        tDate.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridy = 12; gbc.insets = new Insets(0, 0, 6, 0);
        card.add(tDate, gbc);

        // ── Error label ──
        JLabel errorLabel = new JLabel("", JLabel.CENTER);
        errorLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        errorLabel.setForeground(new Color(210, 70, 70));
        gbc.gridy = 13; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(errorLabel, gbc);

        // ── Buttons ──
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);

        GradientButton issueBtn = makeBtn("ISSUE",
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255));
        GradientButton backBtn = makeBtn("BACK",
            new Color(225, 110, 100), new Color(195, 80, 75),
            new Color(240, 140, 130), new Color(220, 105, 95));

        btnRow.add(issueBtn);
        btnRow.add(backBtn);
        gbc.gridy = 14; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnRow, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== LOGIC (unchanged) =====================
        Runnable issueAction = () -> {
            errorLabel.setText("");
            String studentId  = tStudentId.getText().trim();
            String bookId     = tBookId.getText().trim();
            String bookName   = tBookName.getText().trim();
            String writerName = tWriter.getText().trim();

            if (studentId.isEmpty() || bookId.isEmpty() || bookName.isEmpty() || writerName.isEmpty()) {
                errorLabel.setText("All fields are required!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();

                // Verify student exists, fetch name + email
                PreparedStatement stuCheck = con.prepareStatement(
                    "SELECT student_name, email FROM students WHERE student_id = ?");
                stuCheck.setString(1, studentId);
                ResultSet stuRs = stuCheck.executeQuery();
                if (!stuRs.next()) {
                    errorLabel.setText("Student ID not found in database!");
                    tStudentId.requestFocus();
                    return;
                }
                String studentName  = stuRs.getString("student_name");
                String studentEmail = stuRs.getString("email");

                // Check duplicate book
                PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM issue_books WHERE book_id = ?");
                check.setString(1, bookId);
                ResultSet rs = check.executeQuery();
                if (rs.next()) {
                    errorLabel.setText("Book ID '" + bookId + "' is already issued! Return it first.");
                    return;
                }

                PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO issue_books(student_id, book_id, book_name, writer_name, issue_date) VALUES(?,?,?,?,?)");
                pst.setString(1, studentId);
                pst.setString(2, bookId);
                pst.setString(3, bookName);
                pst.setString(4, writerName);
                pst.setString(5, todayDate);
                pst.executeUpdate();

                // ── Send issue confirmation email ──
                if (studentEmail != null && !studentEmail.trim().isEmpty()) {
                    EmailService.sendBookIssuedEmail(
                        studentEmail,
                        studentName,
                        studentId,
                        bookId,
                        bookName,
                        writerName,
                        todayDate
                    );
                }

                JOptionPane.showMessageDialog(f,
                    "Book Issued Successfully!\n\n" +
                    "Student ID : " + studentId  + "\n" +
                    "Book ID    : " + bookId     + "\n" +
                    "Book Name  : " + bookName   + "\n" +
                    "Date       : " + todayDate,
                    "Success", JOptionPane.INFORMATION_MESSAGE);

                new Receipt(studentName, studentId, bookId, bookName, writerName, todayDate);
                f.dispose();

            } catch (Exception ex) {
                errorLabel.setText("DB Error: " + ex.getMessage());
            }
        };

        issueBtn.addActionListener(e -> issueAction.run());
        backBtn.addActionListener(e -> { new LibraryMenu(); f.dispose(); });

        KeyAdapter enterKey = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) issueAction.run();
            }
        };
        tStudentId.addKeyListener(enterKey);
        tBookId.addKeyListener(enterKey);
        tBookName.addKeyListener(enterKey);
        tWriter.addKeyListener(enterKey);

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

    private JLabel makeSmallLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(90, 115, 180));
        return lbl;
    }

    private JTextField makeField(boolean readOnly) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(new Color(45, 65, 120));
        tf.setCaretColor(new Color(90, 140, 255));
        tf.setBackground(readOnly ? new Color(235, 242, 255) : new Color(248, 250, 255));
        tf.setOpaque(true);
        tf.setEditable(!readOnly);
        tf.setPreferredSize(new Dimension(0, 40));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                readOnly ? new Color(195, 215, 245) : new Color(210, 222, 245), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        if (!readOnly) {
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
        }
        return tf;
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
}