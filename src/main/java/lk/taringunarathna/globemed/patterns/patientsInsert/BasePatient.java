/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.patientsInsert;

import java.time.LocalDate;
import lk.taringunarathna.globemed.entity.Genders;
import lk.taringunarathna.globemed.entity.Patients;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.PasswordEncryptionService;

/**
 *
 * @author nuhan
 */
public class BasePatient implements PatientComponent {
    private String fName;
    private String lName;
    private String email;
    private String mobile;
    private Genders gender;
    private LocalDate dob;
    private Users addedBy;
    

    public BasePatient(String fName, String lName, String email, String mobile,
                       Genders gender, LocalDate dob, Users addedBy) {
        this.fName = fName;
        this.lName = lName;
        this.email = email;
        this.mobile = mobile;
        this.gender = gender;
        this.dob = dob;
        this.addedBy = addedBy;
    }

    @Override
    public Patients buildPatient() {
        return new Patients(0, fName, lName, email, mobile, gender, dob, addedBy);
    }
}
