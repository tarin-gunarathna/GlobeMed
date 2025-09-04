/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger.medicalReport;

/**
 *
 * @author nuhan
 */
public interface ReportVisitor {
    void visit(PaymentBillBean bill);
    void visit(MedicalReportBean report);
}
