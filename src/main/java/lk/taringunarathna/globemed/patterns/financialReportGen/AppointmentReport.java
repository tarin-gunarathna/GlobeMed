/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.financialReportGen;

/**
 *
 * @author nuhan
 */
import java.util.List;

public class AppointmentReport {
    private List<Object[]> appointmentData; 
    private double totalAmount;

    public AppointmentReport(List<Object[]> appointmentData, double totalAmount) {
        this.appointmentData = appointmentData;
        this.totalAmount = totalAmount;
    }

    public List<Object[]> getAppointmentData() {
        return appointmentData;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}
