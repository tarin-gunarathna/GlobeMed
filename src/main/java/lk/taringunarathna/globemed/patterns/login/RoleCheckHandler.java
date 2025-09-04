/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.login;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import javax.swing.JOptionPane;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.HibernateUtill;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author nuhan
 */
class RoleCheckHandler extends LoginHandler {

    @Override
    public String handle(String email, String password) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();

        try (Session session = sessionFactory.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Users> cq = cb.createQuery(Users.class);
            Root<Users> root = cq.from(Users.class);
            cq.select(root).where(cb.equal(root.get("email"), email));

            Users user = session.createQuery(cq).uniqueResult();

            if (user == null) {
                return toJson("error", "User not found at role check!");
            }

            String role = user.getRole().getUserRole();

            if (next != null) {
                return next.handle(email, password);
            }

            return "SUCCESS:" + role.toUpperCase();
        }
    }
}


