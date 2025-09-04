/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.serviceUpdates;

/**
 *
 * @author nuhan
 */
public abstract class Payment {
    protected PaymentImplementor implementor;

    public Payment(PaymentImplementor implementor) {
        this.implementor = implementor;
    }

    public abstract void processPayment(int appointmentId);
}