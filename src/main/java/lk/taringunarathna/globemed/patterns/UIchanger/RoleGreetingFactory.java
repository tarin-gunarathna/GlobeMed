/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger;

import lk.taringunarathna.globemed.UI.ADMIN.AdminDashboard;
import lk.taringunarathna.globemed.UI.DOCTOR.DoctorDashboard;
import lk.taringunarathna.globemed.UI.NURSE.NurseDashboard;
import lk.taringunarathna.globemed.UI.PHARMACISTS.PharmacistsDashboard;

/**
 *
 * @author nuhan
 */
public class RoleGreetingFactory {
    public static GreetingComponent getRoleGreeting(String role) {
        switch (role.toUpperCase()) {
            case "ADMIN":
                return new SingleRoleGreeting("👋 Hi Admin!", "Login Success", 
                        () -> new AdminDashboard().setVisible(true));

            case "DOCTOR":
                return new SingleRoleGreeting("👨‍⚕️ Hi Doctor!", "Login Success", 
                        () -> new DoctorDashboard().setVisible(true));

            case "NURSES":
                return new SingleRoleGreeting("👩‍⚕️ Hi Nurse!", "Login Success", 
                        () -> new NurseDashboard().setVisible(true));

            case "PHARMACISTS":
                return new SingleRoleGreeting("💊 Hi Pharmacist!", "Login Success", 
                        () -> new PharmacistsDashboard().setVisible(true));

            default:
                return new SingleRoleGreeting("Hi " + role + "!", "Login Success", null);
        }
    }
}