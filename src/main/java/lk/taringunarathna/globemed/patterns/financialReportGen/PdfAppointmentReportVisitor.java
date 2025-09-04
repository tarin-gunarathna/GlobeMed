/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.financialReportGen;

import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import java.awt.print.PrinterJob;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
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

public class PdfAppointmentReportVisitor implements ReportVisitor {

    @Override
    public void visit(AppointmentReport report) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float margin = 50; 
            float yStart = page.getMediaBox().getHeight() - 70; 
            float pageWidth = page.getMediaBox().getWidth();

            PDPageContentStream cs = new PDPageContentStream(document, page);

            cs.setFont(PDType1Font.HELVETICA_BOLD, 18);
            cs.beginText();
            cs.newLineAtOffset((pageWidth / 2) - 100, yStart);
            cs.showText("Appointment Report");
            cs.endText();

            float y = yStart - 40;

            cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
            String[] headers = {"No", "Patient", "Date", "Type", "Branch", "Amount"};
            float[] colX = {
                margin,    
                margin + 50, 
                margin + 200,
                margin + 300,
                margin + 400,
                margin + 500
            };

            for (int i = 0; i < headers.length; i++) {
                cs.beginText();
                cs.newLineAtOffset(colX[i], y);
                cs.showText(headers[i]);
                cs.endText();
            }

            y -= 20;
            cs.setFont(PDType1Font.HELVETICA, 11);

            List<Object[]> rows = report.getAppointmentData();
            for (Object[] row : rows) {
                Object[] filteredRow = new Object[]{
                        row[0],
                        row[1],
                        row[2], 
                        row[4],
                        row[5],
                        row[6] 
                };

                if (y < 70) {
                    cs.close();
                    page = new PDPage(PDRectangle.A4);
                    document.addPage(page);
                    cs = new PDPageContentStream(document, page);
                    y = page.getMediaBox().getHeight() - 70;
                }

                for (int i = 0; i < filteredRow.length; i++) {
                    cs.beginText();
                    cs.newLineAtOffset(colX[i], y);
                    cs.showText(filteredRow[i] == null ? "" : filteredRow[i].toString());
                    cs.endText();
                }
                y -= 18;
            }

            y -= 20;
            cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
            cs.beginText();
            cs.newLineAtOffset(margin, y);
            cs.showText("TOTAL AMOUNT: Rs. " + String.format("%.2f", report.getTotalAmount()));
            cs.endText();

            cs.close();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            document.close();
            byte[] pdfBytes = baos.toByteArray();

            PDDocument previewDoc = PDDocument.load(pdfBytes);
            PDFRenderer renderer = new PDFRenderer(previewDoc);
            BufferedImage image = renderer.renderImageWithDPI(0, 150);
            previewDoc.close();

            JLabel pdfLabel = new JLabel(new ImageIcon(image));
            JScrollPane scrollPane = new JScrollPane(pdfLabel);

            JFrame frame = new JFrame("Appointment Report Preview");
            frame.setSize(900, 700);
            frame.setLocationRelativeTo(null);

            JPanel buttonPanel = new JPanel();
            JButton printBtn = new JButton("Print");
            JButton saveBtn = new JButton("Save");

            buttonPanel.add(printBtn);
            buttonPanel.add(saveBtn);
            frame.add(scrollPane, BorderLayout.CENTER);
            frame.add(buttonPanel, BorderLayout.SOUTH);
            frame.setVisible(true);

            printBtn.addActionListener(e -> {
                try {
                    PDDocument docPrint = PDDocument.load(pdfBytes);
                    PrinterJob job = PrinterJob.getPrinterJob();
                    job.setPrintable(new PDFPrintable(docPrint, Scaling.SHRINK_TO_FIT));
                    if (job.printDialog()) job.print();
                    docPrint.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            saveBtn.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new File("AppointmentReport.pdf"));
                int opt = chooser.showSaveDialog(frame);
                if (opt == JFileChooser.APPROVE_OPTION) {
                    try (FileOutputStream fos = new FileOutputStream(chooser.getSelectedFile())) {
                        fos.write(pdfBytes);
                        JOptionPane.showMessageDialog(frame, "PDF Saved Successfully!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}