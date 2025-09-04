/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.taringunarathna.globemed.UI.ADMIN;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.awt.BorderLayout;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

import javax.swing.JPanel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SpinnerModel;
import javax.swing.JSpinner;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import jfxtras.scene.control.agenda.Agenda;
import java.util.Date;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.SpinnerDateModel;
import lk.taringunarathna.globemed.entity.Branches;
import lk.taringunarathna.globemed.entity.DoctorsCatogries;
import lk.taringunarathna.globemed.entity.DoctorsShedules;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import org.hibernate.Session;

/**
 *
 * @author nuhan
 */
public class DoctorSheduls extends javax.swing.JPanel {

    private int docShedulId;
    private Agenda agenda;
    private JFXPanel fxPanel;

    /**
     * Creates new form DoctorSheduls
     */
    public DoctorSheduls() {
        initComponents();
        loadComboBoxes();
        initJavaFX();
        hookComboBoxes();
    }

    private void initJavaFX() {
        jPanel2.setLayout(new BorderLayout());
        fxPanel = new JFXPanel();
        jPanel2.add(fxPanel, BorderLayout.CENTER);

        Platform.runLater(() -> {
            BorderPane root = new BorderPane();
            agenda = new Agenda();

            agenda.setAllowDragging(false);
            agenda.setAllowResize(false);

            root.setCenter(agenda);
            Scene scene = new Scene(root, 900, 600);
            fxPanel.setScene(scene);

            reloadAgenda();
        });
    }

    private void reloadAgenda() {
        String selectedCategory = (String) jComboBoxCategory.getSelectedItem();
        String selectedBranch = (String) jComboBoxBranch.getSelectedItem();

        Platform.runLater(() -> {
            agenda.appointments().clear();

            Session session = HibernateUtill.getSessionFactory().openSession();
            try {
                CriteriaBuilder cb = session.getCriteriaBuilder();
                CriteriaQuery<DoctorsShedules> cq = cb.createQuery(DoctorsShedules.class);
                Root<DoctorsShedules> root = cq.from(DoctorsShedules.class);
                cq.select(root);

                List<Predicate> predicates = new ArrayList<>();

                if (selectedCategory != null && !selectedCategory.equals("All Categories")) {
                    predicates.add(cb.equal(root.get("doctorsCatogries").get("catogries"), selectedCategory));
                }
                if (selectedBranch != null && !selectedBranch.equals("All Branches")) {
                    predicates.add(cb.equal(root.get("branches").get("branchName"), selectedBranch));
                }
                if (!predicates.isEmpty()) {
                    cq.where(cb.and(predicates.toArray(new Predicate[0])));
                }

                List<DoctorsShedules> schedules = session.createQuery(cq).getResultList();
                LocalDate baseWeek = LocalDate.now();

                for (DoctorsShedules ds : schedules) {
                    LocalDate dayDate = baseWeek.plusDays(ds.getWeekDays().getWeekDaysId() - 1);
                    LocalTime startTime = ds.getFromTime().toLocalTime();
                    LocalTime endTime = ds.getToTime().toLocalTime();

                    LocalDateTime start = LocalDateTime.of(dayDate, startTime);
                    LocalDateTime end = LocalDateTime.of(dayDate, endTime);

                    String desc = ds.getDoctorsShedulesId() + "," + ds.getBranches().getBranchId() + ","
                            + ds.getDoctor().getFName() + " " + ds.getDoctor().getLName() + ","
                            + ds.getDoctorsCatogries().getCatogries() + ","
                            + ds.getDoctorsCatogries().getCharges();

                    Agenda.AppointmentImplLocal app = new Agenda.AppointmentImplLocal()
                            .withStartLocalDateTime(start)
                            .withEndLocalDateTime(end)
                            .withSummary("Dr. " + ds.getDoctor().getFName() + " " + ds.getDoctor().getLName()
                                    + " - " + ds.getDoctorsCatogries().getCatogries())
                            .withDescription(desc) 
                            .withLocation(ds.getBranches().getBranchName())
                            .withAppointmentGroup(new Agenda.AppointmentGroupImpl().withStyleClass("group1"));

                    agenda.appointments().add(app);
                }

                
                agenda.setActionCallback(param -> {
                    String[] parts = param.getDescription().split(",");

                    int doctorScheduleId = Integer.parseInt(parts[0]);
                    int branchId = Integer.parseInt(parts[1]);
                    String doctorName = parts[2];
                    String category = parts[3];
                    double charges = Double.parseDouble(parts[4]);

                    System.out.println("Double-clicked Appointment ID: " + doctorScheduleId);

                    AppoimentAdding appoimentAdding
                            = new AppoimentAdding(branchId, doctorScheduleId, doctorName, category, charges);
                    appoimentAdding.setVisible(true);

                    return null;
                });

            } finally {
                session.close();
            }
        });
    }

    private void loadComboBoxes() {
        Session session = HibernateUtill.getSessionFactory().openSession();
        try {
            List<DoctorsCatogries> categories = session.createQuery("FROM DoctorsCatogries", DoctorsCatogries.class).list();
            jComboBoxCategory.removeAllItems();
            jComboBoxCategory.addItem("All Categories");
            for (DoctorsCatogries c : categories) {
                jComboBoxCategory.addItem(c.getCatogries());
            }

            List<Branches> branches = session.createQuery("FROM Branches", Branches.class).list();
            jComboBoxBranch.removeAllItems();
            jComboBoxBranch.addItem("All Branches");
            for (Branches b : branches) {
                jComboBoxBranch.addItem(b.getBranchName());
            }
        } finally {
            session.close();
        }
    }

    private void hookComboBoxes() {
        jComboBoxCategory.addActionListener(e -> reloadAgenda());
        jComboBoxBranch.addActionListener(e -> reloadAgenda());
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
        jComboBoxBranch = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxCategory = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();

        jComboBoxBranch.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Select Brunch");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Select Doctor Catogries");

        jComboBoxCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(465, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBoxCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBoxBranch, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jComboBoxCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jComboBoxBranch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanel2.setLayout(new javax.swing.OverlayLayout(jPanel2));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 543, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBoxBranch;
    private javax.swing.JComboBox<String> jComboBoxCategory;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
