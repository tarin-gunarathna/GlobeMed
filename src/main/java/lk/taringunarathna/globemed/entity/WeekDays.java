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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */
@Entity
@Table(name = "week_days")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeekDays {    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "week_days_id", nullable = false)
    private int weekDaysId;
    
    @Column(name = "week_days", nullable = false, length = 45)
    private String weekDays;   
    
    public int getWeekDaysId() {
        return weekDaysId;
    }

    public void setWeekDaysId(int weekDaysId) {
        this.weekDaysId = weekDaysId;
    }

    public String getWeekDays() {
        return weekDays;
    }

    public void setWeekDays(String weekDays) {
        this.weekDays = weekDays;
    }
    
}
