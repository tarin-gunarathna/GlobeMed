/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.DiagnosticReport;

/**
 *
 * @author nuhan
 */
public class MedicalReportBean {
    private String patientName;
    private int chanelNumber;
    private String date;
    private String treatmentPlan;

    public MedicalReportBean(String patientName, int chanelNumber, String date, String treatmentPlan) {
        this.patientName = patientName;
        this.chanelNumber = chanelNumber;
        this.date = date;
        this.treatmentPlan = treatmentPlan;
    }

    public String getPatientName() { return patientName; }
    public int getChanelNumber() { return chanelNumber; }
    public String getDate() { return date; }
    public String getTreatmentPlan() { return treatmentPlan; }
}
