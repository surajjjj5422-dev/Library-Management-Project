package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class ReturnBook {
    public ReturnBook() {
        JFrame f = new JFrame("Return Book - RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        // ── Gradient background — same as Dashboard ──
        JPanel background = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, new Color(225, 235, 255),
                                              0, getHeight(), new Color(195, 215, 250)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setOpaque(false);
        f.setContentPane(background);

        background.add(buildHeader(), BorderLayout.NORTH);

        // ===================== CENTER =====================
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        // ── Glassmorphism card ──
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 22, w = getWidth(), h = getHeight();
                for (int i = 10; i > 0; i--) {
                    g2.setColor(new Color(80, 120, 200, i * 8));
                    g2.fill(new RoundRectangle2D.Float(i, i + 4, w - i * 2, h - i * 2, arc, arc));
                }
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));
                g2.setColor(new Color(255, 255, 255, 200));
                g2.fill(new RoundRectangle2D.Float(1, 1, w - 10, (h - 8) / 2, arc, arc));
                g2.setPaint(new GradientPaint(0, 0, new Color(0, 160, 140), w, 0, new Color(0, 200, 170)));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, 6, arc, arc));
                g2.setColor(Color.WHITE);
                g2.fillRect(0, 6, w - 8, 10);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(36, 48, 36, 48));
        card.setPreferredSize(new Dimension(460, 520));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        // Title
        JLabel title = new JLabel("Return Book", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 100, 90));
        gbc.gridy = 0; gbc.insets = new Insets(10, 0, 4, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Enter Book ID to process return", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(100, 140, 160));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 20, 0);
        card.add(subtitle, gbc);

        JSeparator div = new JSeparator();
        div.setForeground(new Color(180, 225, 220));
        div.setBackground(new Color(180, 225, 220));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(div, gbc);

        // ── Book ID ──
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("BOOK ID"), gbc);
        JTextField tBookId = makeField(false);
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 14, 0);
        card.add(tBookId, gbc);

        // ── Info panel (auto-filled) ──
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        infoPanel.setBackground(new Color(235, 248, 246));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(150, 210, 200), 1),
            BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        JLabel lStudentId  = makeInfoLabel("Student ID  :  —");
        JLabel lBookName   = makeInfoLabel("Book Name   :  —");
        JLabel lIssueDate  = makeInfoLabel("Issue Date  :  —");
        infoPanel.add(lStudentId);
        infoPanel.add(lBookName);
        infoPanel.add(lIssueDate);
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 14, 0);
        card.add(infoPanel, gbc);

        // ── Return Date — auto ──
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 4, 0);
        card.add(makeSmallLabel("RETURN DATE  (Auto)"), gbc);
        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        JTextField tDate = makeField(true);
        tDate.setText(todayDate);
        tDate.setForeground(new Color(0, 110, 90));
        tDate.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 6, 0);
        card.add(tDate, gbc);

        // ── Error label ──
        JLabel errorLabel = new JLabel("", JLabel.CENTER);
        errorLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        errorLabel.setForeground(new Color(200, 50, 50));
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(errorLabel, gbc);

        // ── Buttons ──
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);

        GradientButton returnBtn = makeBtn("RETURN",
            new Color(40, 160, 80), new Color(25, 120, 55),
            new Color(60, 190, 100), new Color(40, 150, 70));
        GradientButton backBtn = makeBtn("BACK",
            new Color(200, 55, 50), new Color(160, 30, 25),
            new Color(225, 80, 70), new Color(185, 50, 45));

        btnRow.add(returnBtn);
        btnRow.add(backBtn);
        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnRow, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ===================== AUTO FETCH on focus lost =====================
        tBookId.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                String bid = tBookId.getText().trim();
                if (bid.isEmpty()) return;
                try {
                    Connection con = DBConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement(
                        "SELECT student_id, book_name, issue_date FROM issue_books WHERE book_id = ?");
                    pst.setString(1, bid);
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        String sid  = rs.getString("student_id");
                        String name = rs.getString("book_name");
                        String date = rs.getString("issue_date");
                        lStudentId.setText("Student ID  :  " + (sid != null ? sid : "—"));
                        lBookName.setText("Book Name   :  " + name);
                        lIssueDate.setText("Issue Date  :  " + date);
                        lStudentId.setForeground(new Color(0, 120, 80));
                        lBookName.setForeground(new Color(0, 120, 80));
                        lIssueDate.setForeground(new Color(0, 120, 80));
                        errorLabel.setText("");
                    } else {
                        lStudentId.setText("Student ID  :  —");
                        lBookName.setText("Book Name   :  Not found in issued books");
                        lIssueDate.setText("Issue Date  :  —");
                        lStudentId.setForeground(new Color(180, 40, 40));
                        lBookName.setForeground(new Color(180, 40, 40));
                        lIssueDate.setForeground(new Color(150, 100, 100));
                    }
                } catch (Exception ex) {
                    lBookName.setText("DB Error: " + ex.getMessage());
                    lBookName.setForeground(new Color(180, 80, 0));
                }
            }
        });

        // ===================== RETURN LOGIC =====================
        Runnable returnAction = () -> {
            errorLabel.setText("");
            String bookId = tBookId.getText().trim();
            if (bookId.isEmpty()) {
                errorLabel.setText("Please enter Book ID!");
                tBookId.requestFocus();
                return;
            }
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement check = con.prepareStatement(
                    "SELECT student_id, book_name, writer_name FROM issue_books WHERE book_id = ?");
                check.setString(1, bookId);
                ResultSet rs = check.executeQuery();
                if (!rs.next()) {
                    errorLabel.setText("Book ID '" + bookId + "' not found in issued books!");
                    return;
                }
                String studentId  = rs.getString("student_id");
                String bookName   = rs.getString("book_name");
                String writerName = rs.getString("writer_name");

                // ── Fetch student name + email for the receipt/email ──
                String studentName = null;
                String studentEmail = null;
                if (studentId != null) {
                    PreparedStatement stuPst = con.prepareStatement(
                        "SELECT student_name, email FROM students WHERE student_id = ?");
                    stuPst.setString(1, studentId);
                    ResultSet stuRs = stuPst.executeQuery();
                    if (stuRs.next()) {
                        studentName  = stuRs.getString("student_name");
                        studentEmail = stuRs.getString("email");
                    }
                }

                // Insert into return_books with student_id
                PreparedStatement ins = con.prepareStatement(
                    "INSERT INTO return_books(student_id, book_id, book_name, writer_name, return_date) VALUES(?,?,?,?,?)");
                ins.setString(1, studentId);
                ins.setString(2, bookId);
                ins.setString(3, bookName);
                ins.setString(4, writerName);
                ins.setString(5, todayDate);
                ins.executeUpdate();

                // Remove from issue_books
                PreparedStatement del = con.prepareStatement(
                    "DELETE FROM issue_books WHERE book_id = ?");
                del.setString(1, bookId);
                del.executeUpdate();

                // ── Send return confirmation email ──
                if (studentEmail != null && !studentEmail.trim().isEmpty()) {
                    EmailService.sendBookReturnedEmail(
                        studentEmail,
                        studentName != null ? studentName : "Student",
                        studentId,
                        bookId,
                        bookName,
                        todayDate
                    );
                }

                JOptionPane.showMessageDialog(f,
                    "Book Returned Successfully!\n\n" +
                    "Student ID  : " + (studentId != null ? studentId : "—") + "\n" +
                    "Book ID     : " + bookId     + "\n" +
                    "Book Name   : " + bookName   + "\n" +
                    "Return Date : " + todayDate,
                    "Success", JOptionPane.INFORMATION_MESSAGE);

                // Reset UI
                tBookId.setText("");
                lStudentId.setText("Student ID  :  —");
                lBookName.setText("Book Name   :  —");
                lIssueDate.setText("Issue Date  :  —");
                lStudentId.setForeground(new Color(80, 110, 130));
                lBookName.setForeground(new Color(80, 110, 130));
                lIssueDate.setForeground(new Color(80, 110, 130));

            } catch (Exception ex) {
                errorLabel.setText("DB Error: " + ex.getMessage());
            }
        };

        returnBtn.addActionListener(e -> returnAction.run());
        backBtn.addActionListener(e -> { new LibraryMenu(); f.dispose(); });
        tBookId.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) returnAction.run();
            }
        });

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
        lbl.setForeground(new Color(0, 100, 90));
        return lbl;
    }

    private JLabel makeInfoLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(new Color(80, 110, 130));
        return lbl;
    }

    private JTextField makeField(boolean readOnly) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(new Color(30, 50, 110));
        tf.setCaretColor(new Color(0, 150, 130));
        tf.setBackground(readOnly ? new Color(225, 245, 242) : new Color(245, 252, 250));
        tf.setOpaque(true);
        tf.setEditable(!readOnly);
        tf.setPreferredSize(new Dimension(0, 40));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                readOnly ? new Color(150, 210, 200) : new Color(170, 220, 210), 1),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        if (!readOnly) {
            tf.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    tf.setBackground(new Color(230, 248, 244));
                    tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 160, 140), 2),
                        BorderFactory.createEmptyBorder(3, 9, 3, 9)));
                }
                public void focusLost(FocusEvent e) {
                    tf.setBackground(new Color(245, 252, 250));
                    tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(170, 220, 210), 1),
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
                g2.setPaint(new GradientPaint(0, 0, new Color(0, 130, 120),
                                              0, getHeight(), new Color(0, 90, 80)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setOpaque(false);
        h.setPreferredSize(new Dimension(0, 88));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 4, 0, new Color(0, 200, 180)),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)));
        JLabel l1 = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 20)); l1.setForeground(Color.WHITE);
        JLabel l2 = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12)); l2.setForeground(new Color(180, 240, 230));
        h.add(l1); h.add(l2);
        return h;
    }

    private JPanel buildFooter() {
        JPanel fp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fp.setOpaque(false);
        fp.setPreferredSize(new Dimension(0, 38));
        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(80, 130, 120));
        fp.add(fl);
        return fp;
    }
}