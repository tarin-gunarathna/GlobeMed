/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.login;

/**
 *
 * @author nuhan
 */

public class LoginProcess {
    private LoginHandler chain;

    public LoginProcess() {
        LoginHandler nullCheck = new NullCheckHandler();
        LoginHandler emailCheck = new EmailCheckHandler();
        LoginHandler passwordCheck = new PasswordCheckHandler();
        LoginHandler statusCheck = new StatusCheckHandler();
        LoginHandler roleCheck = new RoleCheckHandler();

        nullCheck.setNext(emailCheck);
        emailCheck.setNext(passwordCheck);
        passwordCheck.setNext(statusCheck);
        statusCheck.setNext(roleCheck);

        this.chain = nullCheck;
    }

    public String login(String email, String password) {
        return chain.handle(email, password);
    }
}

