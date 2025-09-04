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
@Table(name = "treatment_medicine")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TreatmentMedicine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id", nullable = false)
    private int medicineId;
    
    @Column(name = "medicine_list", nullable = false, columnDefinition = "TEXT")
    private String medicineList;
    
    @Column(name = "medicine_amount", nullable = true)
    private Double medicineAmount;
    
    @ManyToOne
    @JoinColumn(name = "users_pharmacists_id", nullable = false)
    private Users pharmacists;
    
    @ManyToOne
    @JoinColumn(name = "treatment_plan_treatment_plan_id", nullable = false)
    private TreatmentPlan treatment_plan;
    
}
