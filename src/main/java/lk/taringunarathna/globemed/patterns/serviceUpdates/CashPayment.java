/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.serviceUpdates;

import lk.taringunarathna.globemed.entity.Appointment;
import lk.taringunarathna.globemed.entity.PaymentStatus;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author nuhan
 */
public class CashPayment implements PaymentImplementor {
    @Override
    public void updatePaymentType(int appointmentId) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Appointment ap = session.get(Appointment.class, appointmentId);
            if (ap != null) {
                ap.setPayment_type(2);
                
                PaymentStatus paidStatus = session.get(PaymentStatus.class, 2);
                if (paidStatus != null) {
                    ap.setPaymentStatus(paidStatus);
                }
                
                session.update(ap);
            }
            tx.commit();
            System.out.println("Appointment updated with Cash Payment.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
