/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.login;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import lk.taringunarathna.globemed.utill.PasswordEncryptionService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author nuhan
 */
public class PasswordCheckHandler extends LoginHandler {
    @Override
    public String handle(String email, String password) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        Users user = session.createQuery("FROM Users WHERE email = :email", Users.class)
                .setParameter("email", email)
                .uniqueResult();
        session.close();

        if (user == null) {
            return "Invalid email or password";
        }

        String decryptedPassword = PasswordEncryptionService.decryptPassword(user.getPassword());
        if (!decryptedPassword.equals(password)) {
            return "Invalid password";
        }

        return (next != null) ? next.handle(email, password) : "SUCCESS:" + user.getRole();
    }
}
