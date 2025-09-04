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
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */
@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patients {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id", nullable = false)
    private int patientId;
    
    @Column(name = "patient_fname", nullable = false, length = 45)
    private String fName;
    
    @Column(name = "patient_lname", nullable = false, length = 45)
    private String lName;
    
    @Column(name = "patient_email", nullable = false)
    private String email;
    
    @Column(name = "patient_mobile", nullable = false, length = 10)
    private String mobile;
    
    @ManyToOne
    @JoinColumn(name = "genders_gender_id", nullable = false)
    private Genders gender;
    
    @Column(name = "patient_dob", nullable = false)
    private LocalDate dob;
        
    @ManyToOne
    @JoinColumn(name = "added_by", nullable = false)
    private Users added_by;
    
}
