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
import java.sql.Time;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author nuhan
 */
@Entity
@Table(name = "doctors_shedules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorsShedules {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctors_shedules_id", nullable = false)
    private int doctorsShedulesId;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Users doctor;

    @ManyToOne
    @JoinColumn(name = "branches_branch_id", nullable = false)
    private Branches branches;

    @ManyToOne
    @JoinColumn(name = "week_days_week_days_id", nullable = false)
    private WeekDays weekDays;

    @Column(name = "from", nullable = false)
    private Time fromTime;

    @Column(name = "to", nullable = false)
    private Time toTime;

    @ManyToOne
    @JoinColumn(name = "doctors_catogries_doctors_catogries_id", nullable = false)
    private DoctorsCatogries doctorsCatogries;

    @ManyToOne
    @JoinColumn(name = "added_nurse", nullable = false)
    private Users added_nurse;

    public int getDoctorsShedulesId() {
        return doctorsShedulesId;
    }

    public void setDoctorsShedulesId(int doctorsShedulesId) {
        this.doctorsShedulesId = doctorsShedulesId;
    }

    public Users getDoctor() {
        return doctor;
    }

    public void setDoctor(Users doctor) {
        this.doctor = doctor;
    }

    public Branches getBranches() {
        return branches;
    }

    public void setBranches(Branches branches) {
        this.branches = branches;
    }

    public WeekDays getWeekDays() {
        return weekDays;
    }

    public void setWeekDays(WeekDays weekDays) {
        this.weekDays = weekDays;
    }

    public Time getFromTime() {
        return fromTime;
    }

    public void setFromTime(Time fromTime) {
        this.fromTime = fromTime;
    }

    public Time getToTime() {
        return toTime;
    }

    public void setToTime(Time toTime) {
        this.toTime = toTime;
    }

    public DoctorsCatogries getDoctorsCatogries() {
        return doctorsCatogries;
    }

    public void setDoctorsCatogries(DoctorsCatogries doctorsCatogries) {
        this.doctorsCatogries = doctorsCatogries;
    }

}
