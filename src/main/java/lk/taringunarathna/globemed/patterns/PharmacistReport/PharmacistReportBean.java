/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.PharmacistReport;

/**
 *
 * @author nuhan
 */
public class PharmacistReportBean {

    private String patientName;
    private int appointmentNo;
    private String medicineList;
    private double totalAmount;

    public PharmacistReportBean(String patientName, int appointmentNo, String medicineList, double totalAmount) {
        this.patientName = patientName;
        this.appointmentNo = appointmentNo;
        this.medicineList = medicineList;
        this.totalAmount = totalAmount;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAppointmentNo() {
        return appointmentNo;
    }

    public String getMedicineList() {
        return medicineList;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
