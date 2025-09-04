/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.appoiment;

import lk.taringunarathna.globemed.entity.Appointment;
import lk.taringunarathna.globemed.entity.AppointmentType;
import lk.taringunarathna.globemed.entity.Branches;
import lk.taringunarathna.globemed.entity.DoctorsShedules;
import lk.taringunarathna.globemed.entity.Patients;
import lk.taringunarathna.globemed.entity.PaymentStatus;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import org.hibernate.Session;
import org.hibernate.Transaction;
import lk.taringunarathna.globemed.patterns.appoiment.AppointmentMediator;

/**
 *
 * @author nuhan
 */
public class AppointmentMediatorImpl implements AppointmentMediator {

    @Override
    public void addAppointment(AppointmentData data) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Patients patient = session.get(Patients.class, data.patientId);
            Users user = session.get(Users.class, data.addedByUserId);
            Branches branch = session.get(Branches.class, data.branchId);
            DoctorsShedules docSchedule = session.get(DoctorsShedules.class, data.doctorShedulesId);
            AppointmentType appointmentType = session.get(AppointmentType.class, data.appointmentTypeId);
            PaymentStatus paymentStatus = session.get(PaymentStatus.class, 1);

            Appointment appointment = new Appointment();
            appointment.setPatients(patient);
            appointment.setAddedBy(user);
            appointment.setAppointmentDate(data.appointmentDate);
            appointment.setAppointmentNo(data.appointmentNo);
            appointment.setBranch(branch);
            appointment.setDocShedules(docSchedule);
            appointment.setAmount(data.amount);
            appointment.setPaymentStatus(paymentStatus);
            appointment.setAppointmentType(appointmentType);            
            appointment.setPayment_type(0);

            session.persist(appointment);
            tx.commit();
            System.out.println("Appointment added successfully!");

        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            ex.printStackTrace();
        } finally {
            session.close();
        }
    }

}
