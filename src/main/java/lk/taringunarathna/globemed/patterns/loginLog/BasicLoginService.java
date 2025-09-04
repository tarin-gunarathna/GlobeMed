/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.loginLog;

import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import lk.taringunarathna.globemed.utill.SessionManager;
import org.hibernate.Session;

/**
 *
 * @author nuhan
 */
public class BasicLoginService implements LoginService {
    @Override
    public boolean login(String email, String password) {
        Session session = HibernateUtill.getSessionFactory().openSession();
        try {
            Users user = session.createQuery("FROM Users WHERE email = :email", Users.class)
                    .setParameter("email", email)
                    .uniqueResult();

            if (user != null && user.getPassword().equals(password)) {
                SessionManager.setCurrentUser(user); // store globally for later access
                return true;
            }
            return false;
        } finally {
            session.close();
        }
    }
}
