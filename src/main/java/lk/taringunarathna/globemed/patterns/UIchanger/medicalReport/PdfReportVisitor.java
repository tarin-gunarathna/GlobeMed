package lk.taringunarathna.globemed.patterns.UIchanger.medicalReport;

import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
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

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.printing.Scaling;
import org.apache.pdfbox.rendering.PDFRenderer;

public class PdfReportVisitor implements ReportVisitor {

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
            cs.showText("Medical Report");
            cs.endText();

            yStart -= 30;

            cs.setFont(PDType1Font.HELVETICA, 12);

            // PATIENT INFO (simple lines)
            String[] patientInfo = {
                    "Patient Name: " + report.getPatientName(),
                    "Channel Number: " + report.getChanelNumber(),
                    "Date: " + report.getDate()
            };
            for (String line : patientInfo) {
                cs.beginText();
                cs.newLineAtOffset(margin, yStart);
                cs.showText(line);
                cs.endText();
                yStart -= leading;
            }

            yStart -= 10;

            // TREATMENT PLAN (wrapped text)
            cs.setFont(PDType1Font.HELVETICA_BOLD, 13);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Treatment Plan:");
            cs.endText();

            yStart -= leading;
            writeWrappedText(cs, report.getTreatmentPlan(), PDType1Font.HELVETICA, 12, margin, yStart, pageWidth - 2 * margin, leading);
            yStart -= calculateTextHeight(report.getTreatmentPlan(), PDType1Font.HELVETICA, 12, pageWidth - 2 * margin, leading) + 10;

            // MEDICINE LIST (wrapped text)
            cs.setFont(PDType1Font.HELVETICA_BOLD, 13);
            cs.beginText();
            cs.newLineAtOffset(margin, yStart);
            cs.showText("Medicine List:");
            cs.endText();

            yStart -= leading;
            writeWrappedText(cs, report.getMedicineList(), PDType1Font.HELVETICA, 12, margin, yStart, pageWidth - 2 * margin, leading);

            cs.close();

            // SAVE PDF TO BYTE ARRAY
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            document.close();
            byte[] pdfBytes = baos.toByteArray();

            // PREVIEW
            PDDocument docForRender = PDDocument.load(pdfBytes);
            PDFRenderer renderer = new PDFRenderer(docForRender);
            BufferedImage image = renderer.renderImageWithDPI(0, 150);
            docForRender.close();

            JLabel pdfLabel = new JLabel(new ImageIcon(image));
            JScrollPane scrollPane = new JScrollPane(pdfLabel);

            // FRAME
            JFrame frame = new JFrame("Medical Report Preview");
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

            // PRINT BUTTON
            printBtn.addActionListener(e -> {
                try {
                    PDDocument docPrint = PDDocument.load(pdfBytes);
                    PrinterJob job = PrinterJob.getPrinterJob();
                    job.setJobName("Medical Report");

                    PDFPrintable printable = new PDFPrintable(docPrint, Scaling.SHRINK_TO_FIT);
                    job.setPrintable(printable);

                    if (job.printDialog()) job.print();
                    docPrint.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Printing Failed: " + ex.getMessage());
                }
            });

            // SAVE BUTTON
            saveBtn.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new File("MedicalReport_" + report.getChanelNumber() + ".pdf"));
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

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Utility method to wrap long text
    private void writeWrappedText(PDPageContentStream cs, String text, PDType1Font font, float fontSize,
                                  float startX, float startY, float maxWidth, float leading) throws IOException {
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        float y = startY;

        for (String word : words) {
            String tempLine = line.length() == 0 ? word : line + " " + word;
            float textWidth = font.getStringWidth(tempLine) / 1000 * fontSize;

            if (textWidth > maxWidth) {
                cs.beginText();
                cs.setFont(font, fontSize);
                cs.newLineAtOffset(startX, y);
                cs.showText(line.toString());
                cs.endText();
                line = new StringBuilder(word);
                y -= leading;
            } else {
                line = new StringBuilder(tempLine);
            }
        }

        if (line.length() > 0) {
            cs.beginText();
            cs.setFont(font, fontSize);
            cs.newLineAtOffset(startX, y);
            cs.showText(line.toString());
            cs.endText();
        }
    }

    // Estimate total height of wrapped text
    private float calculateTextHeight(String text, PDType1Font font, float fontSize, float maxWidth, float leading) throws IOException {
        String[] words = text.split(" ");
        int lines = 0;
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            String tempLine = line.length() == 0 ? word : line + " " + word;
            float textWidth = font.getStringWidth(tempLine) / 1000 * fontSize;
            if (textWidth > maxWidth) {
                lines++;
                line = new StringBuilder(word);
            } else {
                line = new StringBuilder(tempLine);
            }
        }
        if (line.length() > 0) lines++;
        return lines * leading;
    }

    @Override
    public void visit(PaymentBillBean bill) {
        // existing PaymentBill PDF code
    }
}
