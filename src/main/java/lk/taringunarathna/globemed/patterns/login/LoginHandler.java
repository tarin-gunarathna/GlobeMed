/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.login;

import com.google.gson.Gson;
/**
 *
 * @author nuhan
 */
abstract class LoginHandler {
    protected LoginHandler next;

    public void setNext(LoginHandler next) {
        this.next = next;
    }

    public abstract String handle(String email, String password);

    protected String toJson(String status, String message) {
        Gson gson = new Gson();
        return gson.toJson(new Response(status, message));
    }

    class Response {
        private String status;
        private String message;

        public Response(String status, String message) {
            this.status = status;
            this.message = message;
        }
    }
}
