/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger.medicalReport;

import java.time.LocalDate;

/**
 *
 * @author nuhan
 */
public class MedicalReportBean implements ReportVisitable {
    private int chanelNumber;
    private String patientName;
    private LocalDate date;
    private String treatmentPlan;
    private String medicineList;

    public MedicalReportBean(int chanelNumber, String patientName, LocalDate date, String treatmentPlan, String medicineList) {
        this.chanelNumber = chanelNumber;
        this.patientName = patientName;
        this.date = date;
        this.treatmentPlan = treatmentPlan;
        this.medicineList = medicineList;
    }

    public int getChanelNumber() { return chanelNumber; }
    public String getPatientName() { return patientName; }
    public LocalDate getDate() { return date; }
    public String getTreatmentPlan() { return treatmentPlan; }
    public String getMedicineList() { return medicineList; }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}
