/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.patientsInsert;

import lk.taringunarathna.globemed.entity.Patients;

/**
 *
 * @author nuhan
 */
public abstract class PatientDecorator implements PatientComponent {
    protected PatientComponent patientComponent;

    public PatientDecorator(PatientComponent patientComponent) {
        this.patientComponent = patientComponent;
    }

    @Override
    public Patients buildPatient() {
        return patientComponent.buildPatient();
    }
}