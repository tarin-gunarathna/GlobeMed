/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.DiagnosticReport;

/**
 *
 * @author nuhan
 */
public class DiagnosticReportBean {
    private String patientName;
    private int chanelNumber;
    private String date;
    private String diagnosticDescription;

    public DiagnosticReportBean(String patientName, int chanelNumber, String date, String diagnosticDescription) {
        this.patientName = patientName;
        this.chanelNumber = chanelNumber;
        this.date = date;
        this.diagnosticDescription = diagnosticDescription;
    }

    public String getPatientName() { return patientName; }
    public int getChanelNumber() { return chanelNumber; }
    public String getDate() { return date; }
    public String getDiagnosticDescription() { return diagnosticDescription; }
}
