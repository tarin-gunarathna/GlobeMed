/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */
@Entity
@Table(name = "treatment_diagnostic")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TreatmentDiagnostic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "treatment_diagnostic_id", nullable = false)
    private int diagnosticId;

    @Column(name = "treatment_diagnostic_description", nullable = false)
    private String diagnosticDescription;

    @ManyToOne
    @JoinColumn(name = "treatment_plan_treatment_plan_id", nullable = false)
    private TreatmentPlan treatmentPlanId;

    public int getDiagnosticId() {
        return diagnosticId;
    }

    public void setDiagnosticId(int diagnosticId) {
        this.diagnosticId = diagnosticId;
    }

    public String getDiagnosticDescription() {
        return diagnosticDescription;
    }

    public void setDiagnosticDescription(String diagnosticDescription) {
        this.diagnosticDescription = diagnosticDescription;
    }

    public TreatmentPlan getTreatmentPlanId() {
        return treatmentPlanId;
    }

    public void setTreatmentPlanId(TreatmentPlan treatmentPlanId) {
        this.treatmentPlanId = treatmentPlanId;
    }

}
