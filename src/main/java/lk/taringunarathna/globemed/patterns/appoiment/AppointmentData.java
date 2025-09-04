/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.appoiment;

/**
 *
 * @author nuhan
 */
import java.time.LocalDate;

public class AppointmentData {
    public int patientId;
    public int addedByUserId;
    public LocalDate appointmentDate;
    public int appointmentNo;
    public int branchId;
    public int doctorShedulesId;
    public double amount;
    public int appointmentTypeId;

    public AppointmentData(int patientId, int addedByUserId, LocalDate appointmentDate, int appointmentNo,
                           int branchId, int doctorShedulesId, double amount, int appointmentTypeId) {
        this.patientId = patientId;
        this.addedByUserId = addedByUserId;
        this.appointmentDate = appointmentDate;
        this.appointmentNo = appointmentNo;
        this.branchId = branchId;
        this.doctorShedulesId = doctorShedulesId;
        this.amount = amount;
        this.appointmentTypeId = appointmentTypeId;
    }
}

