/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger.medicalReport;

import java.time.LocalDateTime;

/**
 *
 * @author nuhan
 */
public class PaymentBillBean implements ReportVisitable {
    private LocalDateTime paymentDateTime;
    private int channelingNumber;
    private String doctorName;
    private String patientName;
    private String nic;
    private String dob;
    private String gender;
    private String mobile;
    private String address;
    private String appointmentType;
    private double channelingFee;
    private double serviceFee;
    private double medicationsFee;
    private double tax;
    private String paymentType;

    // Getters and setters
    public LocalDateTime getPaymentDateTime() { return paymentDateTime; }
    public void setPaymentDateTime(LocalDateTime paymentDateTime) { this.paymentDateTime = paymentDateTime; }

    public int getChannelingNumber() { return channelingNumber; }
    public void setChannelingNumber(int channelingNumber) { this.channelingNumber = channelingNumber; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAppointmentType() { return appointmentType; }
    public void setAppointmentType(String appointmentType) { this.appointmentType = appointmentType; }

    public double getChannelingFee() { return channelingFee; }
    public void setChannelingFee(double channelingFee) { this.channelingFee = channelingFee; }

    public double getServiceFee() { return serviceFee; }
    public void setServiceFee(double serviceFee) { this.serviceFee = serviceFee; }

    public double getMedicationsFee() { return medicationsFee; }
    public void setMedicationsFee(double medicationsFee) { this.medicationsFee = medicationsFee; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }

    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}
