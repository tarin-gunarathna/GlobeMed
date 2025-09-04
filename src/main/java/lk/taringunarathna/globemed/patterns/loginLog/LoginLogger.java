/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.loginLog;

import java.time.LocalDateTime;

/**
 *
 * @author nuhan
 */
public class LoginLogger {
    private String username;
    private String role;
    private LocalDateTime timestamp;

    public LoginLogger(String username, String role, LocalDateTime timestamp) {
        this.username = username;
        this.role = role;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return username + " | " + role + " | " + timestamp;
    }
}