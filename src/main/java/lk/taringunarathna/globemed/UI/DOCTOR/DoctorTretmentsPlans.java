/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.taringunarathna.globemed.UI.DOCTOR;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import lk.taringunarathna.globemed.entity.Appointment;
import lk.taringunarathna.globemed.entity.TreatmentDiagnostic;
import lk.taringunarathna.globemed.entity.TreatmentMedicine;
import lk.taringunarathna.globemed.entity.TreatmentPlan;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.patterns.DiagnosticReport.DiagnosticReportBean;
import lk.taringunarathna.globemed.patterns.DiagnosticReport.PdfDiagnosticReportVisitor;
import lk.taringunarathna.globemed.patterns.UIchanger.medicalReport.MedicalReportBean;
import lk.taringunarathna.globemed.patterns.UIchanger.medicalReport.PdfReportVisitor;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import lk.taringunarathna.globemed.utill.SessionManager;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author nuhan
 */
public class DoctorTretmentsPlans extends javax.swing.JPanel {

    /**
     * Creates new form DoctorTretmentsPlans
     */
    private Map<Integer, Integer> rowToPlanIdMap = new HashMap<>();
    private int patientGetId;
    private int chanelGetNo;
    private String patientReportName;

    public DoctorTretmentsPlans(int appointmentId, int chanelNo, String patientName, int patientId) {
        initComponents();
        jLabel3.setText(String.valueOf(appointmentId));
        jLabel5.setText(String.valueOf(chanelNo));
        jLabel7.setText(patientName);
        loadDoctorTreatmentPlansTable(patientId);
        patientGetId = patientId;
        chanelGetNo = chanelNo;
        patientReportName = patientName;
    }

    private void loadDoctorTreatmentPlansTable(int patientId) {
        Users loggedUser = SessionManager.getCurrentUser();
        if (loggedUser == null) {
            JOptionPane.showMessageDialog(this, "No logged-in user found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Session session = HibernateUtill.getSessionFactory().openSession();
        try {
            CriteriaBuilder cb = session.getCriteriaBuilder();

            CriteriaQuery<Appointment> cq = cb.createQuery(Appointment.class);
            Root<Appointment> root = cq.from(Appointment.class);
            cq.select(root).where(
                    cb.and(
                            cb.equal(root.get("patients").get("patientId"), patientId),
                            cb.equal(root.get("docShedules").get("doctor"), loggedUser),
                            cb.equal(root.get("branch"), loggedUser.getBranches())
                    )
            );

            List<Appointment> appointments = session.createQuery(cq).getResultList();

            String[] columns = {"Chanel Number", "Date", "Treatment Plan", "Treatment Medicine"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // all cells non-editable
                }
            };

            rowToPlanIdMap.clear(); // clear previous mapping

            for (Appointment ap : appointments) {
                CriteriaQuery<TreatmentPlan> tpCq = cb.createQuery(TreatmentPlan.class);
                Root<TreatmentPlan> tpRoot = tpCq.from(TreatmentPlan.class);
                tpCq.select(tpRoot).where(
                        cb.equal(tpRoot.get("appointment").get("appointmentId"), ap.getAppointmentId())
                );
                List<TreatmentPlan> plans = session.createQuery(tpCq).getResultList();

                if (plans.isEmpty()) {
                    model.addRow(new Object[]{
                        ap.getAppointmentNo(),
                        ap.getAppointmentDate(),
                        null,
                        null
                    });
                } else {
                    for (TreatmentPlan plan : plans) {
                        CriteriaQuery<TreatmentMedicine> tmCq = cb.createQuery(TreatmentMedicine.class);
                        Root<TreatmentMedicine> tmRoot = tmCq.from(TreatmentMedicine.class);
                        tmCq.select(tmRoot).where(cb.equal(tmRoot.get("treatment_plan"), plan));

                        List<TreatmentMedicine> medicines = session.createQuery(tmCq).getResultList();

                        if (medicines.isEmpty()) {
                            model.addRow(new Object[]{
                                ap.getAppointmentNo(),
                                ap.getAppointmentDate(),
                                plan.getDescription(),
                                null
                            });
                            // Store row -> planId mapping
                            rowToPlanIdMap.put(model.getRowCount() - 1, plan.getTreatmentPlanId());
                        } else {
                            for (TreatmentMedicine med : medicines) {
                                model.addRow(new Object[]{
                                    ap.getAppointmentNo(),
                                    ap.getAppointmentDate(),
                                    plan.getDescription(),
                                    med.getMedicineList()
                                });
                                rowToPlanIdMap.put(model.getRowCount() - 1, plan.getTreatmentPlanId());
                            }
                        }
                    }
                }
            }

            jTable3.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
        jLabel6 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jButton1 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(310, 626));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Patient Name :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 51, 0));
        jLabel2.setText("Patients Planls");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Chanel Number :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel3.setText("Appointment ID");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel5.setText("Appointment ID");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Appointment ID :");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel7.setText("Patient Name");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Treatment Description");

        jScrollPane1.setViewportView(jTextPane1);

        jButton1.setText("Add New Plan");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jScrollPane4.setViewportView(jTextPane2);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Medicine List");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane4)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel1))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel5)))
                            .addComponent(jLabel8)
                            .addComponent(jLabel11))
                        .addGap(0, 60, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 447, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        add(jPanel1, java.awt.BorderLayout.LINE_START);

        jPanel2.setLayout(new java.awt.GridLayout(2, 1));

        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel5.setPreferredSize(new java.awt.Dimension(814, 31));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 255));
        jLabel9.setText("Treatment Plans");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addContainerGap(702, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel6.setPreferredSize(new java.awt.Dimension(814, 45));

        jButton3.setText("Get Single Treatment Plans");
        jButton3.setMaximumSize(new java.awt.Dimension(75, 18));
        jButton3.setMinimumSize(new java.awt.Dimension(75, 18));
        jButton3.setPreferredSize(new java.awt.Dimension(75, 18));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(623, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel6, java.awt.BorderLayout.PAGE_END);

        jPanel7.setMinimumSize(new java.awt.Dimension(6, 6));
        jPanel7.setPreferredSize(new java.awt.Dimension(6, 241));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 365, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel7, java.awt.BorderLayout.LINE_END);

        jPanel8.setLayout(new javax.swing.BoxLayout(jPanel8, javax.swing.BoxLayout.LINE_AXIS));

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Chanel Number", "Date", "Treatment Plan", "Treatment Medicine"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable3MouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jTable3MousePressed(evt);
            }
        });
        jScrollPane5.setViewportView(jTable3);

        jPanel8.add(jScrollPane5);

        jPanel4.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel4);

        jPanel3.setMaximumSize(new java.awt.Dimension(2147483647, 100));
        jPanel3.setPreferredSize(new java.awt.Dimension(500, 141));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel9.setPreferredSize(new java.awt.Dimension(814, 31));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 255));
        jLabel10.setText("Diagnostic List");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addContainerGap(714, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        jPanel10.setPreferredSize(new java.awt.Dimension(814, 45));

        jButton4.setText("Get Single Treatment Plans");
        jButton4.setMaximumSize(new java.awt.Dimension(75, 18));
        jButton4.setMinimumSize(new java.awt.Dimension(75, 18));
        jButton4.setPreferredSize(new java.awt.Dimension(75, 18));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(623, Short.MAX_VALUE)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel10, java.awt.BorderLayout.PAGE_END);

        jPanel11.setMinimumSize(new java.awt.Dimension(6, 6));
        jPanel11.setPreferredSize(new java.awt.Dimension(6, 241));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 365, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel11, java.awt.BorderLayout.LINE_END);

        jPanel12.setLayout(new javax.swing.BoxLayout(jPanel12, javax.swing.BoxLayout.LINE_AXIS));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Chanel Number", "Description for diagnostic"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(jTable2);

        jPanel12.add(jScrollPane3);

        jPanel3.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel3);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTable3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable3MouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            int selectedRow = jTable3.getSelectedRow();
            if (selectedRow != -1) {
                Integer treatmentPlanId = rowToPlanIdMap.get(selectedRow);
                if (treatmentPlanId != null) {
                    loadDiagnosticsIntoJTable2(treatmentPlanId);
                } else {
                    JOptionPane.showMessageDialog(this, "Treatment Plan ID not found for selected row.", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_jTable3MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:

        String treatmentDescription = jTextPane1.getText().trim();
        String medicineList = jTextPane2.getText().trim();

        if (treatmentDescription.isEmpty() || medicineList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill both Treatment Description and Medicine List!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Users loggedUser = SessionManager.getCurrentUser();

        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Appointment> cq = cb.createQuery(Appointment.class);
            Root<Appointment> root = cq.from(Appointment.class);
            cq.select(root).where(
                    cb.and(
                            cb.equal(root.get("patients").get("patientId"), patientGetId),
                            cb.equal(root.get("appointmentNo"), chanelGetNo)
                    )
            );

            Appointment appointment = session.createQuery(cq).uniqueResult();

            if (appointment == null) {
                JOptionPane.showMessageDialog(this, "Appointment not found for this patient and chanel number!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            TreatmentPlan treatmentPlan = new TreatmentPlan();
            treatmentPlan.setAppointment(appointment);
            treatmentPlan.setDescription(treatmentDescription);

            session.persist(treatmentPlan);

            TreatmentMedicine treatmentMedicine = new TreatmentMedicine();
            treatmentMedicine.setTreatment_plan(treatmentPlan);
            treatmentMedicine.setMedicineList(medicineList);
            treatmentMedicine.setPharmacists(loggedUser);

            session.persist(treatmentMedicine);

            tx.commit();

            JOptionPane.showMessageDialog(this, "Treatment Plan and Medicine saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            loadDoctorTreatmentPlansTable(patientGetId);

            jTextPane1.setText("");
            jTextPane2.setText("");

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving treatment: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            session.close();
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTable3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable3MousePressed
        // TODO add your handling code here:
        if (SwingUtilities.isRightMouseButton(evt)) {
            int row = jTable3.rowAtPoint(evt.getPoint());
            if (row >= 0 && row < jTable3.getRowCount()) {
                jTable3.setRowSelectionInterval(row, row);
                Integer treatmentPlanId = rowToPlanIdMap.get(row);
                if (treatmentPlanId != null) {
                    openDiagnosticsDialog(treatmentPlanId);
                } else {
                    JOptionPane.showMessageDialog(null, "Treatment Plan ID not found for this row.");
                }
            }
        }
    }//GEN-LAST:event_jTable3MousePressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable3.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int chanelNo = (int) jTable3.getValueAt(selectedRow, 0);
        LocalDate date = (LocalDate) jTable3.getValueAt(selectedRow, 1);
        String treatmentPlan = (String) jTable3.getValueAt(selectedRow, 2);
        String medicineList = (String) jTable3.getValueAt(selectedRow, 3);

        String patientName = patientReportName;

        MedicalReportBean report = new MedicalReportBean(chanelNo, patientName, date, treatmentPlan, medicineList);
        PdfReportVisitor visitor = new PdfReportVisitor();
        report.accept(visitor);

        System.out.println("Medical report generated for selected row ✅");
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable2.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to generate the diagnostic report!", "No Row Selected", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        // Extract selected row values
        int chanelNumber = jTable2.getValueAt(selectedRow, 0) != null 
            ? Integer.parseInt(jTable2.getValueAt(selectedRow, 0).toString()) 
            : 0;

        String diagnosticDescription = jTable2.getValueAt(selectedRow, 1) != null 
            ? jTable2.getValueAt(selectedRow, 1).toString() 
            : "";
            String currentPatientName;

        // Fetch patient name and date if needed (you can adapt based on your class/constructor)
        String patientName = patientReportName; // assume stored in your form
        LocalDate datetable = (LocalDate) jTable3.getValueAt(selectedRow, 1);
        String date = datetable.toString();    // assume stored in your form

        // Create the report bean for Visitor
        DiagnosticReportBean report = new DiagnosticReportBean(
            patientName,
            chanelNumber,
            date,
            diagnosticDescription
        );

        // Use the Visitor to generate PDF
        PdfDiagnosticReportVisitor visitor = new PdfDiagnosticReportVisitor();
        visitor.visit(report);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error generating diagnostic report: " + e.getMessage());
    }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void loadDiagnosticsIntoJTable2(int treatmentPlanId) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        try {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Object[]> cq = cb.createQuery(Object[].class);
            Root<TreatmentDiagnostic> root = cq.from(TreatmentDiagnostic.class);

            // Join TreatmentPlan -> Appointment
            Join<TreatmentDiagnostic, TreatmentPlan> tpJoin = root.join("treatmentPlanId");
            Join<TreatmentPlan, Appointment> apJoin = tpJoin.join("appointment");

            // Select Chanel Number and Diagnostic Description
            cq.multiselect(
                    apJoin.get("appointmentNo"),
                    root.get("diagnosticDescription")
            );

            cq.where(cb.equal(tpJoin.get("treatmentPlanId"), treatmentPlanId));

            List<Object[]> results = session.createQuery(cq).getResultList();

            String[] columns = {"Chanel Number", "Diagnostic Description"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // non-editable
                }
            };

            for (Object[] rowData : results) {
                System.out.println("Chanel Number: " + rowData[0] + ", Diagnostic Description: " + rowData[1]);
                model.addRow(rowData);
            }

            jTable2.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading diagnostics: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    private void openDiagnosticsDialog(int treatmentPlanId) {
        JDialog diag = new JDialog((Frame) null, "Add Diagnostic", true);
        diag.setSize(400, 250);
        diag.setLocationRelativeTo(this);

        JTextPane txtDiagnostic = new JTextPane();
        JButton btnSave = new JButton("Save Diagnostic");

        diag.setLayout(new BorderLayout(10, 10));
        diag.add(new JScrollPane(txtDiagnostic), BorderLayout.CENTER);
        diag.add(btnSave, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> {
            String desc = txtDiagnostic.getText().trim();
            if (desc.isEmpty()) {
                JOptionPane.showMessageDialog(diag, "Please enter diagnostic description.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            saveDiagnostic(treatmentPlanId, desc);
            diag.dispose();
        });

        diag.setVisible(true);
    }

    private void saveDiagnostic(int treatmentPlanId, String description) {
        Users loggedUser = SessionManager.getCurrentUser();
        if (loggedUser == null) {
            JOptionPane.showMessageDialog(this, "No logged-in user found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            TreatmentPlan plan = session.get(TreatmentPlan.class, treatmentPlanId);
            if (plan == null) {
                JOptionPane.showMessageDialog(this, "Treatment Plan not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            TreatmentDiagnostic diag = new TreatmentDiagnostic();
            diag.setTreatmentPlanId(plan);
            diag.setDiagnosticDescription(description);

            session.persist(diag);
            tx.commit();

            JOptionPane.showMessageDialog(this, "Diagnostic saved successfully.");

            loadDiagnosticsIntoJTable2(treatmentPlanId);

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving diagnostic: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            session.close();
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane2;
    // End of variables declaration//GEN-END:variables
}
