/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.serviceUpdates;


/**
 *
 * @author nuhan
 */
public class AppointmentPayment extends Payment{

    public AppointmentPayment(PaymentImplementor implementor) {
        super(implementor);
    }

    @Override
    public void processPayment(int appointmentId) {
        
        implementor.updatePaymentType(appointmentId);
    }
    
}

