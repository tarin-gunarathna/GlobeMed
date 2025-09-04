/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.UIchanger;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author nuhan
 */
public class CompositeRoleGreeting implements GreetingComponent {
    private List<GreetingComponent> children = new ArrayList<>();

    public void add(GreetingComponent component) {
        children.add(component);
    }

    public void remove(GreetingComponent component) {
        children.remove(component);
    }

    @Override
    public void showMessage() {
        for (GreetingComponent c : children) {
            c.showMessage();
        }
    }

    @Override
    public void openDashboard() {
        for (GreetingComponent c : children) {
            c.openDashboard();
        }
    }
}