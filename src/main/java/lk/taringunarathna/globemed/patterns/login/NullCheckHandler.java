/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.login;

/**
 *
 * @author nuhan
 */
class NullCheckHandler extends LoginHandler {
    @Override
    public String handle(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            return toJson("error", "Email cannot be empty!");
        }
        if (password == null || password.trim().isEmpty()) {
            return toJson("error", "Password cannot be empty!");
        }
        if (next != null) {
            return next.handle(email, password);
        }
        return toJson("success", "Fields are valid");
    }
}

