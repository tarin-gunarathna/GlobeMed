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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */
@Entity
@Table(name = "doctors_catogries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorsCatogries {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctors_catogries_id", nullable = false)
    private int doctorsCatogriesId;
    
    @Column(name = "doctors_catogries", nullable = false, length = 45)
    private String catogries;
    
    @Column(name = "charges", nullable = false)
    private Double charges;
       
}
