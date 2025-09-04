/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.patterns.loginLog;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import lk.taringunarathna.globemed.entity.Users;
import lk.taringunarathna.globemed.utill.SessionManager;

/**
 *
 * @author nuhan
 */
public class LoggingLoginService implements LoginService {
    
    @Override
    public boolean login(String email, String password) {
        BasicLoginService basicLoginService = new BasicLoginService();
        boolean success = basicLoginService.login(email, password);
        if (success) {
            Users current = SessionManager.getCurrentUser();
            LoginLogger log = new LoginLogger(current.getEmail(), current.getRole().getUserRole(), LocalDateTime.now());
            appendLogToFile(log);
        }
        return success;
    }

    private void appendLogToFile(LoginLogger log) {
        try {
            Path logFilePath = Path.of("login_logs.txt"); // Project root folder
            if (!Files.exists(logFilePath)) {
                Files.createFile(logFilePath);
            }
            try (FileWriter fw = new FileWriter(logFilePath.toFile(), true)) {
                fw.write(log.toString() + System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
