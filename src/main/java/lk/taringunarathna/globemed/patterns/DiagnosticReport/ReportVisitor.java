/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.DiagnosticReport;

import lk.taringunarathna.globemed.patterns.PharmacistReport.PharmacistReportBean;

/**
 *
 * @author nuhan
 */
public interface ReportVisitor {
    void visit(MedicalReportBean report);
    void visit(DiagnosticReportBean report);
    void visit(PharmacistReportBean report); 
}