/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package lk.taringunarathna.globemed.UI.PHARMACISTS;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import lk.taringunarathna.globemed.entity.Appointment;
import lk.taringunarathna.globemed.entity.TreatmentMedicine;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.patterns.DiagnosticReport.PdfDiagnosticReportVisitor;
import lk.taringunarathna.globemed.patterns.PharmacistReport.PharmacistReportBean;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import lk.taringunarathna.globemed.utill.SessionManager;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 *
 * @author nuhan
 */
public class PharmacistsDashboard extends javax.swing.JFrame {

    /**
     * Creates new form PharmacistsDashboard
     */
    public PharmacistsDashboard() {
        initComponents();

        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            jLabel2.setText(getFormattedDateTime());
        });
        timer.start();

        loadPharmacistsDetails();
        loadPharmacistAppointmentsTable(null);
    }

    private void loadPharmacistsDetails() {
        Users loggedPharmacists = SessionManager.getCurrentUser();
        jLabel4.setText("Branch : " + loggedPharmacists.getBranches().getBranchName());
        jLabel3.setText(loggedPharmacists.getFName() + " " + loggedPharmacists.getLName());
    }

    private String getFormattedDateTime() {
        java.util.Calendar cal = java.util.Calendar.getInstance();

        int day = cal.get(java.util.Calendar.DAY_OF_MONTH);
        String daySuffix = getDaySuffix(day);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMMM yyyy, hh:mm:ss a");
        String formatted = sdf.format(cal.getTime());

        return day + daySuffix + " " + formatted;
    }

    private String getDaySuffix(int day) {
        if (day >= 11 && day <= 13) {
            return "th";
        }
        switch (day % 10) {
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }

    private void loadPharmacistAppointmentsTable(Integer appointmentNumber) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        Users loggedPharmacist = SessionManager.getCurrentUser();
        if (loggedPharmacist == null) {
            JOptionPane.showMessageDialog(this, "No logged-in pharmacist found.");
            return;
        }

        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaQuery<Appointment> cqApp = cb.createQuery(Appointment.class);
            Root<Appointment> appRoot = cqApp.from(Appointment.class);

            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(appRoot.get("branch"), loggedPharmacist.getBranches()));

            if (appointmentNumber != null) {
                predicates.add(cb.equal(appRoot.get("appointmentNo"), appointmentNumber));
            }

            cqApp.select(appRoot).where(predicates.toArray(new Predicate[0]));
            List<Appointment> appointments = session.createQuery(cqApp).getResultList();

            for (Appointment ap : appointments) {

                CriteriaQuery<TreatmentMedicine> cqMed = cb.createQuery(TreatmentMedicine.class);
                Root<TreatmentMedicine> medRoot = cqMed.from(TreatmentMedicine.class);

                cqMed.select(medRoot)
                        .where(cb.equal(medRoot.get("treatment_plan").get("appointment"), ap));

                List<TreatmentMedicine> meds = session.createQuery(cqMed).getResultList();

                StringBuilder medList = new StringBuilder();
                double totalAmount = 0.0;

                for (TreatmentMedicine tm : meds) {
                    medList.append(tm.getMedicineList()).append(", ");
                    if (tm.getMedicineAmount() != null) {
                        totalAmount += tm.getMedicineAmount();
                    }
                }

                String medListStr = medList.length() > 0
                        ? medList.substring(0, medList.length() - 2)
                        : "";

                Object amountDisplay = (totalAmount == 0.0)
                        ? "Not Assigned"
                        : String.format("%.2f", totalAmount);

                model.addRow(new Object[]{ap.getAppointmentNo(), medListStr, amountDisplay});
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(1351, 105));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/GlobeMed_logo_450x280.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("jLabel2");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setText("jLabel2");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel4.setText("jLabel2");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 618, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(11, 11, 11))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel2)
                        .addGap(1, 1, 1)
                        .addComponent(jLabel3)
                        .addGap(1, 1, 1)
                        .addComponent(jLabel4)))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 466, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.LINE_END);

        jPanel3.setPreferredSize(new java.awt.Dimension(6, 6));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 466, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel3, java.awt.BorderLayout.LINE_START);

        jPanel4.setPreferredSize(new java.awt.Dimension(1002, 45));

        jButton1.setText("Print Bill");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(898, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel4, java.awt.BorderLayout.PAGE_END);

        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setPreferredSize(new java.awt.Dimension(1125, 50));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 20)); // NOI18N
        jLabel5.setText("Patients Medicine List");

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Search from Appointment Number");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 448, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        jPanel7.setLayout(new javax.swing.BoxLayout(jPanel7, javax.swing.BoxLayout.LINE_AXIS));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Appointment Number", "Medicine List", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel7.add(jScrollPane1);

        jPanel5.add(jPanel7, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel5, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        // TODO add your handling code here:
        String input = jTextField1.getText().trim();
        Integer appNo = null;
        if (!input.isEmpty()) {
            try {
                appNo = Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid appointment number");
            }
        }
        loadPharmacistAppointmentsTable(appNo);

    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            int row = jTable1.getSelectedRow();
            int column = jTable1.getSelectedColumn();

            if (column == 2) {
                Object value = jTable1.getValueAt(row, column);
                if ("Not Assigned".equals(value)) {
                    int appointmentNo = (int) jTable1.getValueAt(row, 0);
                    showAmountInputDialog(appointmentNo);
                }
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first!");
            return;
        }
        
        
        Users loggedPharmacists = SessionManager.getCurrentUser();

        String patientName = loggedPharmacists.getFName() + " " + loggedPharmacists.getLName();
        int appointmentNo = (int) jTable1.getValueAt(row, 0);
        String medicineList = (String) jTable1.getValueAt(row, 1);
        double totalAmount = 0;

        Object amountObj = jTable1.getValueAt(row, 2);
        if (amountObj instanceof Double) {
            totalAmount = (Double) amountObj;
        } else if (amountObj instanceof String) {
            try {
                totalAmount = Double.parseDouble((String) amountObj);
            } catch (Exception e) {
                totalAmount = 0;
            }
        }

        PharmacistReportBean report = new PharmacistReportBean(patientName, appointmentNo, medicineList, totalAmount);
        PdfDiagnosticReportVisitor visitor = new PdfDiagnosticReportVisitor();
        visitor.visit(report);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void showAmountInputDialog(int appointmentNo) {
        String input = JOptionPane.showInputDialog(this,
                "Enter amount for Appointment No: " + appointmentNo,
                "Assign Amount", JOptionPane.PLAIN_MESSAGE);

        if (input != null && !input.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(input.trim());

                saveAmountToDatabase(appointmentNo, amount);

                loadPharmacistAppointmentsTable(null);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount entered");
            }
        }
    }

    private void saveAmountToDatabase(int appointmentNo, double amount) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaQuery<Appointment> cqApp = cb.createQuery(Appointment.class);
            Root<Appointment> appRoot = cqApp.from(Appointment.class);
            cqApp.select(appRoot).where(cb.equal(appRoot.get("appointmentNo"), appointmentNo));

            Appointment ap = session.createQuery(cqApp).uniqueResult();

            if (ap != null) {
                CriteriaQuery<TreatmentMedicine> cqMed = cb.createQuery(TreatmentMedicine.class);
                Root<TreatmentMedicine> medRoot = cqMed.from(TreatmentMedicine.class);
                cqMed.select(medRoot)
                        .where(cb.equal(medRoot.get("treatment_plan").get("appointment"), ap));

                List<TreatmentMedicine> meds = session.createQuery(cqMed).getResultList();

                for (TreatmentMedicine tm : meds) {
                    tm.setMedicineAmount(amount);
                    session.update(tm);
                }
            }

            tx.commit();
            JOptionPane.showMessageDialog(this, "Amount saved successfully!");
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to save amount");
        } finally {
            session.close();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PharmacistsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PharmacistsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PharmacistsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PharmacistsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PharmacistsDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
