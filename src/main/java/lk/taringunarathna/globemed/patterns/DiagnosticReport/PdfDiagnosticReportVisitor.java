package lk.taringunarathna.globemed.patterns.DiagnosticReport;

import java.awt.BorderLayout;
import java.awt.print.PrinterJob;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import lk.taringunarathna.globemed.patterns.PharmacistReport.PharmacistReportBean;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.printing.Scaling;
import org.apache.pdfbox.rendering.PDFRenderer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhan
 */
public class PdfDiagnosticReportVisitor implements ReportVisitor {

    private void writeWrappedText(PDPageContentStream cs, String text, PDType1Font font, float fontSize, float x, float y, float maxWidth, float leading) throws IOException {
        String[] words = text.split("\\s+");
        StringBuilder line = new StringBuilder();
        float width;
        for (String word : words) {
            String testLine = line + word + " ";
            width = font.getStringWidth(testLine) / 1000 * fontSize;
            if (width > maxWidth) {
                cs.beginText();
                cs.setFont(font, fontSize);
                cs.newLineAtOffset(x, y);
                cs.showText(line.toString());
                cs.endText();
                line = new StringBuilder(word + " ");
                y -= leading;
            } else {
                line.append(word).append(" ");
            }
        }
        if (line.length() > 0) {
            cs.beginText();
            cs.setFont(font, fontSize);
            cs.newLineAtOffset(x, y);
            cs.showText(line.toString());
            cs.endText();
        }
    }

    @Override
    public void visit(MedicalReportBean report) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float margin = 50;
            float yStart = page.getMediaBox().getHeight() - 70;
            float pageWidth = page.getMediaBox().getWidth();
            float leading = 15;

            PDPageContentStream cs = new PDPageContentStream(document, page);

            // HEADER
            cs.setFont(PDType1Font.HELVETICA_BOLD, 20);
            cs.beginText();
            cs.newLineAtOffset((pageWidth / 2) - 100, yStart);
            cs.showText("GlobeMed Hospital");
            cs.endText();
            yStart -= 40;

            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Treatment Plan Report");
            cs.endText();
            yStart -= 30;

            cs.setFont(PDType1Font.HELVETICA, 12);
            String[] info = {
                "Patient Name: " + report.getPatientName(),
                "Channel Number: " + report.getChanelNumber(),
                "Date: " + report.getDate(),
                "Treatment Plan: " + report.getTreatmentPlan()
            };

            for (String line : info) {
                writeWrappedText(cs, line, PDType1Font.HELVETICA, 12, margin, yStart, pageWidth - 2 * margin, leading);
                yStart -= leading + 5;
            }

            cs.close();

            showPdfPreview(document, "Treatment Plan Report", report.getChanelNumber());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void visit(DiagnosticReportBean report) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float margin = 50;
            float yStart = page.getMediaBox().getHeight() - 70;
            float pageWidth = page.getMediaBox().getWidth();
            float leading = 15;

            PDPageContentStream cs = new PDPageContentStream(document, page);

            cs.setFont(PDType1Font.HELVETICA_BOLD, 20);
            cs.beginText();
            cs.newLineAtOffset((pageWidth / 2) - 100, yStart);
            cs.showText("GlobeMed Hospital");
            cs.endText();
            yStart -= 40;

            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Diagnostic Report");
            cs.endText();
            yStart -= 30;

            cs.setFont(PDType1Font.HELVETICA, 12);
            String[] info = {
                "Patient Name: " + report.getPatientName(),
                "Channel Number: " + report.getChanelNumber(),
                "Date: " + report.getDate()
            };

            for (String line : info) {
                cs.beginText();
                cs.newLineAtOffset(margin, yStart);
                cs.showText(line);
                cs.endText();
                yStart -= leading;
            }

            yStart -= 10;
            cs.setFont(PDType1Font.HELVETICA_BOLD, 13);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Diagnostic Description:");
            cs.endText();
            yStart -= leading;

            writeWrappedText(cs, report.getDiagnosticDescription(), PDType1Font.HELVETICA, 12, margin, yStart, pageWidth - 2 * margin, leading);

            cs.close();

            showPdfPreview(document, "Diagnostic Report", report.getChanelNumber());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showPdfPreview(PDDocument document, String title, int chanelNumber) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        document.save(baos);
        document.close();
        byte[] pdfBytes = baos.toByteArray();

        PDDocument docForRender = PDDocument.load(pdfBytes);
        PDFRenderer renderer = new PDFRenderer(docForRender);
        JLabel pdfLabel = new JLabel(new ImageIcon(renderer.renderImageWithDPI(0, 150)));
        docForRender.close();

        JScrollPane scrollPane = new JScrollPane(pdfLabel);
        JFrame frame = new JFrame(title + " Preview");
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);

        JPanel buttonPanel = new JPanel();
        JButton printBtn = new JButton("Print PDF");
        JButton saveBtn = new JButton("Save PDF");
        buttonPanel.add(printBtn);
        buttonPanel.add(saveBtn);

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);

        printBtn.addActionListener(e -> {
            try {
                PDDocument docPrint = PDDocument.load(pdfBytes);
                PrinterJob job = PrinterJob.getPrinterJob();
                job.setJobName(title);
                job.setPrintable(new PDFPrintable(docPrint, Scaling.SHRINK_TO_FIT));
                if (job.printDialog()) job.print();
                docPrint.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Printing Failed: " + ex.getMessage());
            }
        });

        saveBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File(title.replace(" ", "") + "_" + chanelNumber + ".pdf"));
            int option = chooser.showSaveDialog(frame);
            if (option == JFileChooser.APPROVE_OPTION) {
                try (FileOutputStream fos = new FileOutputStream(chooser.getSelectedFile())) {
                    fos.write(pdfBytes);
                    JOptionPane.showMessageDialog(frame, "PDF Saved Successfully ✅");
                } catch (IOException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Save Failed: " + ex.getMessage());
                }
            }
        });
    }

    @Override
    public void visit(PharmacistReportBean report) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float margin = 50;
            float yStart = page.getMediaBox().getHeight() - 70;
            float pageWidth = page.getMediaBox().getWidth();
            float leading = 15;

            PDPageContentStream cs = new PDPageContentStream(document, page);

            cs.setFont(PDType1Font.HELVETICA_BOLD, 20);
            cs.beginText();
            cs.newLineAtOffset((pageWidth / 2) - 100, yStart);
            cs.showText("GlobeMed Hospital");
            cs.endText();
            yStart -= 40;

            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Pharmacist Medicine Report");
            cs.endText();
            yStart -= 30;

            cs.setFont(PDType1Font.HELVETICA, 12);
            String[] info = {
                "Patient Name: " + report.getPatientName(),
                "Appointment No: " + report.getAppointmentNo(),
                "Medicine List: " + report.getMedicineList(),
                "Total Amount: " + String.format("%.2f", report.getTotalAmount())
            };

            for (String line : info) {
                writeWrappedText(cs, line, PDType1Font.HELVETICA, 12, margin, yStart, pageWidth - 2 * margin, leading);
                yStart -= leading + 5;
            }

            cs.close();

            showPdfPreview(document, "Pharmacist Medicine Report", report.getAppointmentNo());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}