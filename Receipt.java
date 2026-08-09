package com.mycompany.librarymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class Receipt {

    // ── Constructor accepts studentName + studentId ──
    public Receipt(String studentName, String studentId,
                   String bookId, String bookName, String writer, String issueDate) {

        JFrame f = new JFrame("Book Issue Receipt - RSSM Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        // ── Light gradient background ──
        JPanel background = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, new Color(250, 248, 240),
                                              0, getHeight(), new Color(238, 230, 210)));
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(240, 228, 195, 90));
                g2.fillOval(-120, -120, 360, 360);
                g2.setColor(new Color(235, 222, 185, 100));
                g2.fillOval(getWidth() - 260, getHeight() - 260, 380, 380);
            }
        };
        background.setOpaque(false);
        f.setContentPane(background);
        background.add(buildHeader(), BorderLayout.NORTH);

        // ── Center ──
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        // ── Card — white with soft gold accent ──
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 24, w = getWidth(), h = getHeight();

                for (int i = 12; i > 0; i--) {
                    g2.setColor(new Color(190, 165, 110, i * 4));
                    g2.fill(new RoundRectangle2D.Float(i, i + 4, w - i * 2, h - i * 2, arc, arc));
                }

                g2.setColor(new Color(255, 255, 255, 248));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, h - 8, arc, arc));

                // Soft gold top accent bar
                g2.setPaint(new GradientPaint(0, 0, new Color(210, 170, 70), w, 0, new Color(235, 200, 110)));
                g2.fill(new RoundRectangle2D.Float(0, 0, w - 8, 5, arc, arc));
                g2.setColor(new Color(255, 255, 255, 248));
                g2.fillRect(0, 5, w - 8, 10);

                g2.setColor(new Color(232, 220, 190));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 9, h - 9, arc, arc));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(30, 48, 30, 48));
        card.setPreferredSize(new Dimension(520, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1.0;

        // ── Title ──
        JLabel title = new JLabel("BOOK ISSUE RECEIPT", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(125, 95, 25));
        gbc.gridy = 1; gbc.insets = new Insets(8, 0, 2, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("RSSM Library Management System", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitle.setForeground(new Color(170, 145, 80));
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(subtitle, gbc);

        JSeparator div1 = new JSeparator();
        div1.setForeground(new Color(230, 215, 175));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 16, 0);
        card.add(div1, gbc);

        // ── STUDENT section header ──
        JLabel stuHeader = sectionHeader("STUDENT DETAILS");
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(stuHeader, gbc);

        // Student rows
        String[][] stuRows = {
            {"Student Name", studentName != null ? studentName : "-"},
            {"Student ID",   studentId   != null ? studentId   : "-"}
        };
        Color[] stuBg = {new Color(243, 247, 255), new Color(233, 240, 255)};
        Color  stuBar = new Color(100, 150, 235);
        for (int i = 0; i < stuRows.length; i++) {
            gbc.gridy = 5 + i;
            gbc.insets = new Insets(0, 0, i == stuRows.length - 1 ? 16 : 5, 0);
            card.add(detailRow(stuRows[i][0], stuRows[i][1], stuBg[i], stuBar), gbc);
        }

        // ── BOOK section header ──
        JSeparator div2 = new JSeparator();
        div2.setForeground(new Color(230, 215, 175));
        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(div2, gbc);

        JLabel bookHeader = sectionHeader("BOOK DETAILS");
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 8, 0);
        card.add(bookHeader, gbc);

        // Book rows
        String[][] bookRows = {
            {"Book ID",    bookId    != null ? bookId    : "-"},
            {"Book Name",  bookName  != null ? bookName  : "-"},
            {"Writer",     writer    != null ? writer    : "-"},
            {"Issue Date", issueDate != null ? issueDate : "-"}
        };
        Color[] bookBg = {
            new Color(255, 251, 238), new Color(250, 244, 220),
            new Color(255, 251, 238), new Color(250, 244, 220)
        };
        Color bookBar = new Color(210, 170, 70);
        for (int i = 0; i < bookRows.length; i++) {
            gbc.gridy = 9 + i;
            gbc.insets = new Insets(0, 0, i == bookRows.length - 1 ? 16 : 5, 0);
            card.add(detailRow(bookRows[i][0], bookRows[i][1], bookBg[i], bookBar), gbc);
        }

        // ── Note ──
        JLabel note = new JLabel("Please return the book on time to avoid late fees.", JLabel.CENTER);
        note.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        note.setForeground(new Color(165, 125, 45));
        gbc.gridy = 13; gbc.insets = new Insets(0, 0, 18, 0);
        card.add(note, gbc);

        // ── Buttons ──
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 14, 0));
        btnRow.setOpaque(false);

        GradientButton pdfBtn = makeBtn("Generate PDF",
            new Color(210, 170, 70), new Color(180, 140, 45),
            new Color(230, 195, 100), new Color(210, 170, 70));
        GradientButton homeBtn = makeBtn("Go to Home",
            new Color(100, 150, 255), new Color(70, 120, 235),
            new Color(140, 180, 255), new Color(100, 150, 255));

        btnRow.add(pdfBtn); btnRow.add(homeBtn);
        gbc.gridy = 14; gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnRow, gbc);

        centerWrapper.add(card);
        background.add(centerWrapper, BorderLayout.CENTER);
        background.add(buildFooter(), BorderLayout.SOUTH);

        // ── PDF Generation (unchanged) ──
        pdfBtn.addActionListener(e -> generatePDF(f,
            studentName, studentId, bookId, bookName, writer, issueDate));

        homeBtn.addActionListener(e -> { new Dashboard(); f.dispose(); });

        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setMinimumSize(new Dimension(800, 650));
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════
    // PDF Generation — unchanged logic (gold/navy themed PDF doc)
    // ═══════════════════════════════════════════════════════════
    private void generatePDF(JFrame f,
                              String studentName, String studentId,
                              String bookId, String bookName,
                              String writer, String issueDate) {
        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {

                float PW = 595f, PH = 842f;

                // ── HEADER BG ──
                cs.setNonStrokingColor(0.06f, 0.13f, 0.29f);
                cs.addRect(0, PH - 110, PW, 110); cs.fill();

                // Gold accent line under header
                cs.setStrokingColor(0.78f, 0.61f, 0.12f);
                cs.setLineWidth(3f);
                cs.moveTo(0, PH - 110); cs.lineTo(PW, PH - 110); cs.stroke();

                // College name
                cs.beginText();
                cs.setNonStrokingColor(1f, 1f, 1f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 11);
                cs.newLineAtOffset(50, PH - 38);
                cs.showText("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA");
                cs.endText();

                cs.beginText();
                cs.setNonStrokingColor(0.71f, 0.82f, 0.96f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 9);
                cs.newLineAtOffset(50, PH - 54);
                cs.showText("Tonk Road, Jaipur  |  Library Management System");
                cs.endText();

                // Receipt title in header
                cs.beginText();
                cs.setNonStrokingColor(0.94f, 0.78f, 0.24f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 22);
                cs.newLineAtOffset(50, PH - 82);
                cs.showText("BOOK ISSUE RECEIPT");
                cs.endText();

                cs.beginText();
                cs.setNonStrokingColor(0.63f, 0.76f, 0.92f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE), 9);
                cs.newLineAtOffset(50, PH - 98);
                cs.showText("Issue details summary — RSSM Library");
                cs.endText();

                float y = PH - 140;

                // ── STUDENT DETAILS SECTION ──
                y = drawSectionHeader(cs, "STUDENT DETAILS", 0.12f, 0.25f, 0.71f, y);

                String[][] stuRows = {
                    {"Student Name", studentName != null ? studentName : "-"},
                    {"Student ID",   studentId   != null ? studentId   : "-"}
                };
                y = drawRows(cs, stuRows, y,
                    new float[]{0.94f, 0.97f, 1f},   // even bg (light blue)
                    new float[]{0.89f, 0.93f, 0.99f}, // odd bg
                    new float[]{0.22f, 0.43f, 0.86f}  // bar color (blue)
                );

                y -= 14;

                // ── BOOK DETAILS SECTION ──
                y = drawSectionHeader(cs, "BOOK DETAILS", 0.55f, 0.40f, 0.05f, y);

                String[][] bookRows = {
                    {"Book ID",    bookId    != null ? bookId    : "-"},
                    {"Book Name",  bookName  != null ? bookName  : "-"},
                    {"Writer",     writer    != null ? writer    : "-"},
                    {"Issue Date", issueDate != null ? issueDate : "-"}
                };
                y = drawRows(cs, bookRows, y,
                    new float[]{1.0f, 0.98f, 0.92f},  // even bg (cream)
                    new float[]{0.98f, 0.96f, 0.86f},  // odd bg
                    new float[]{0.78f, 0.61f, 0.12f}   // bar color (gold)
                );

                y -= 20;

                // ── GOLD DIVIDER ──
                cs.setStrokingColor(0.78f, 0.61f, 0.12f);
                cs.setLineWidth(1.2f);
                cs.moveTo(50, y); cs.lineTo(PW - 50, y); cs.stroke();
                y -= 20;

                // ── NOTE ──
                cs.beginText();
                cs.setNonStrokingColor(0.08f, 0.50f, 0.22f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 11);
                cs.newLineAtOffset(50, y);
                cs.showText("Thank you for using RSSM Library!");
                cs.endText();
                y -= 18;

                cs.beginText();
                cs.setNonStrokingColor(0.55f, 0.40f, 0.05f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE), 9);
                cs.newLineAtOffset(50, y);
                cs.showText("Please return the book on time to avoid any late fees.");
                cs.endText();

                // ── SIGNATURE BOX ──
                y -= 50;
                cs.setStrokingColor(0.6f, 0.6f, 0.6f);
                cs.setLineWidth(0.5f);
                cs.addRect(PW - 200, y, 150, 40);
                cs.stroke();

                cs.beginText();
                cs.setNonStrokingColor(0.4f, 0.4f, 0.4f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 8);
                cs.newLineAtOffset(PW - 190, y + 8);
                cs.showText("Librarian Signature");
                cs.endText();

                // ── FOOTER BAR ──
                cs.setNonStrokingColor(0.06f, 0.13f, 0.29f);
                cs.addRect(0, 0, PW, 45); cs.fill();

                cs.setStrokingColor(0.78f, 0.61f, 0.12f);
                cs.setLineWidth(2f);
                cs.moveTo(0, 45); cs.lineTo(PW, 45); cs.stroke();

                cs.beginText();
                cs.setNonStrokingColor(0.47f, 0.63f, 0.82f);
                cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 8);
                cs.newLineAtOffset(50, 16);
                cs.showText("(C) 2026 RSSM Library System  |  All Rights Reserved  |  Tonk Road, Jaipur");
                cs.endText();
            }

            String safeId = (bookId != null && !bookId.isEmpty()) ? bookId.replaceAll("[^a-zA-Z0-9_\\-]", "_") : "BOOK";
            String fileName = "Receipt_" + safeId + ".pdf";
            doc.save(fileName);

            JOptionPane.showMessageDialog(f,
                "PDF Generated Successfully!\nSaved as: " + fileName,
                "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(f,
                "PDF Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    /** Draws a colored section header band */
    private float drawSectionHeader(PDPageContentStream cs,
                                     String text,
                                     float r, float g, float b,
                                     float y) throws IOException {
        cs.setNonStrokingColor(r, g, b);
        cs.addRect(45, y - 6, 505, 26); cs.fill();

        cs.beginText();
        cs.setNonStrokingColor(1f, 1f, 1f);
        cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 11);
        cs.newLineAtOffset(56, y + 6);
        cs.showText(text);
        cs.endText();

        return y - 38;
    }

    /** Draws alternating detail rows, returns updated Y */
    private float drawRows(PDPageContentStream cs,
                            String[][] rows,
                            float startY,
                            float[] evenBg, float[] oddBg,
                            float[] barColor) throws IOException {
        float rowH = 30f;
        float y = startY;

        for (int i = 0; i < rows.length; i++) {
            float[] bg = (i % 2 == 0) ? evenBg : oddBg;
            cs.setNonStrokingColor(bg[0], bg[1], bg[2]);
            cs.addRect(45, y - 6, 505, rowH); cs.fill();

            // Left accent bar
            cs.setNonStrokingColor(barColor[0], barColor[1], barColor[2]);
            cs.addRect(45, y - 6, 5, rowH); cs.fill();

            // Row bottom line
            cs.setStrokingColor(0.82f, 0.78f, 0.68f);
            cs.setLineWidth(0.4f);
            cs.moveTo(45, y - 6); cs.lineTo(550, y - 6); cs.stroke();

            // Label
            cs.beginText();
            cs.setNonStrokingColor(0.28f, 0.22f, 0.04f);
            cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 10);
            cs.newLineAtOffset(58, y + 6);
            cs.showText(rows[i][0]);
            cs.endText();

            // Colon
            cs.beginText();
            cs.setNonStrokingColor(0.55f, 0.45f, 0.15f);
            cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
            cs.newLineAtOffset(188, y + 6);
            cs.showText(":");
            cs.endText();

            // Value
            cs.beginText();
            cs.setNonStrokingColor(0.10f, 0.14f, 0.30f);
            cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
            cs.newLineAtOffset(200, y + 6);
            cs.showText(rows[i][1] != null ? rows[i][1] : "-");
            cs.endText();

            y -= rowH;
        }
        return y;
    }

    // ═══════════════════════════════════════════════════════════
    // UI Helpers
    // ═══════════════════════════════════════════════════════════

    private JLabel sectionHeader(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(95, 75, 25));
        lbl.setOpaque(true);
        lbl.setBackground(new Color(248, 238, 210));
        lbl.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, new Color(210, 170, 70)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        return lbl;
    }

    private JPanel detailRow(String key, String value, Color bg, Color barColor) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setBackground(bg);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 1, 0, barColor),
                BorderFactory.createMatteBorder(0, 0, 0, 0, new Color(230, 220, 195))),
            BorderFactory.createEmptyBorder(9, 14, 9, 14)));

        JLabel k = new JLabel(key);
        k.setFont(new Font("Segoe UI", Font.BOLD, 12));
        k.setForeground(new Color(110, 85, 30));
        k.setPreferredSize(new Dimension(130, 22));

        JLabel colon = new JLabel(":");
        colon.setFont(new Font("Segoe UI", Font.BOLD, 12));
        colon.setForeground(new Color(180, 155, 90));
        colon.setPreferredSize(new Dimension(14, 22));

        JLabel v = new JLabel(value != null ? value : "-");
        v.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        v.setForeground(new Color(45, 55, 100));

        JPanel left = new JPanel(new BorderLayout(4, 0));
        left.setOpaque(false);
        left.add(k, BorderLayout.WEST);
        left.add(colon, BorderLayout.CENTER);

        row.add(left, BorderLayout.WEST);
        row.add(v, BorderLayout.CENTER);
        return row;
    }

    private GradientButton makeBtn(String text,
                                              Color c1, Color c2, Color h1, Color h2) {
        GradientButton btn = new GradientButton(text, c1, c2, h1, h2);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(0, 50));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 12, 16));
        return btn;
    }

    private JPanel buildHeader() {
        JPanel h = new JPanel(new GridLayout(2, 1, 0, 3)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255),
                                              0, getHeight(), new Color(248, 240, 222)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setOpaque(false);
        h.setPreferredSize(new Dimension(0, 88));
        h.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(228, 210, 170)),
            BorderFactory.createEmptyBorder(10, 24, 10, 24)));
        JLabel l1 = new JLabel("RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA", JLabel.CENTER);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 20)); l1.setForeground(new Color(80, 60, 20));
        JLabel l2 = new JLabel("Tonk Road, Jaipur  |  Library Management System", JLabel.CENTER);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 12)); l2.setForeground(new Color(150, 125, 70));
        h.add(l1); h.add(l2);
        return h;
    }

    private JPanel buildFooter() {
        JPanel fp = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fp.setOpaque(false);
        fp.setPreferredSize(new Dimension(0, 38));
        JLabel fl = new JLabel("(C) 2026 RSSM Library System  |  All Rights Reserved");
        fl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        fl.setForeground(new Color(150, 125, 70));
        fp.add(fl);
        return fp;
    }
}