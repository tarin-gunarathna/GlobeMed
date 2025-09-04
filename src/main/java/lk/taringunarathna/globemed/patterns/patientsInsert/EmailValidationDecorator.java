/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.patientsInsert;

import javax.swing.JOptionPane;
import lk.taringunarathna.globemed.entity.Patients;
import lk.taringunarathna.globemed.utill.PasswordEncryptionService;

/**
 *
 * @author nuhan
 */
public class EmailValidationDecorator extends PatientDecorator {

    public EmailValidationDecorator(PatientComponent patientComponent) {
        super(patientComponent);
    }

    @Override
    public Patients buildPatient() {
        Patients p = super.buildPatient();
        
        String encEmail = PasswordEncryptionService.decryptPassword(p.getEmail());

        
        if (!encEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            JOptionPane.showMessageDialog(null, "Invalid Email: " + p.getEmail());
        }
        return p;
    }
}