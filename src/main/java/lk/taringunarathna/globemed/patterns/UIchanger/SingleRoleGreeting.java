/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger;

import javax.swing.JOptionPane;

/**
 *
 * @author nuhan
 */
public class SingleRoleGreeting implements GreetingComponent {
    private String message;
    private String title;
    private Runnable dashboardAction; 

    public SingleRoleGreeting(String message, String title, Runnable dashboardAction) {
        this.message = message;
        this.title = title;
        this.dashboardAction = dashboardAction;
    }

    @Override
    public void showMessage() {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void openDashboard() {
        if (dashboardAction != null) {
            dashboardAction.run(); 
        }
    }
}