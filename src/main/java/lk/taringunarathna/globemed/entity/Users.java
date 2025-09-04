/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.taringunarathna.globemed.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.Expression;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    private int userId;
    
    @Column(name = "user_fname", nullable = false, length = 45)
    private String fName;
        
    @Column(name = "user_lname", nullable = false, length = 45)
    private String lName;
    
    @Column(name = "user_mobile", length = 10, nullable = false, unique = true)
    private String mobile;
    
    @Column(name = "user_email", length = 100, nullable = false, unique = true)
    private String email;
    
    @Column(name = "user_password", nullable = false, columnDefinition = "TEXT")
    private String password;
    
    @Column(name = "user_joined_date", nullable = false)
    private LocalDateTime joinedDate;
    
    @ManyToOne
    @JoinColumn(name = "branches_branch_id")
    private Branches branches;
    
    @ManyToOne
    @JoinColumn(name = "user_roles_user_role_id", nullable = false)
    private UserRoles role;
    
    @Column(name = "user_status", nullable = false)
    private int user_status;
    
    
   public int getUserId() {
    return userId;
}

public void setUserId(int userId) {
    this.userId = userId;
}

public String getFName() {
    return fName;
}

public void setFName(String fName) {
    this.fName = fName;
}

public String getLName() {
    return lName;
}

public void setLName(String lName) {
    this.lName = lName;
}

public String getMobile() {
    return mobile;
}

public void setMobile(String mobile) {
    this.mobile = mobile;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPassword() {
    return password;
}

public void setPassword(String password) {
    this.password = password;
}

public LocalDateTime getJoinedDate() {
    return joinedDate;
}

public void setJoinedDate(LocalDateTime joinedDate) {
    this.joinedDate = joinedDate;
}

public Branches getBranches() {
    return branches;
}

public void setBranches(Branches branches) {
    this.branches = branches;
}

public UserRoles getRole() {
    return role;
}

public void setRole(UserRoles role) {
    this.role = role;
}

public int getUser_status() {
    return user_status;
}

public void setUser_status(int user_status) {
    this.user_status = user_status;
}

    
    
}
