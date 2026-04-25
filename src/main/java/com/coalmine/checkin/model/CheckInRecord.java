package com.coalmine.checkin.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CheckInRecord {
    private Long id;
    private String workerName;
    private String workerNo;
    private String team;
    private String jobType;
    private LocalDateTime downWellTime;
    private LocalDateTime upWellTime;
    private BigDecimal workHours;
    private BigDecimal salary;
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getWorkerNo() {
        return workerNo;
    }

    public void setWorkerNo(String workerNo) {
        this.workerNo = workerNo;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public BigDecimal getWorkHours() {
        return workHours;
    }

    public void setWorkHours(BigDecimal workHours) {
        this.workHours = workHours;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public LocalDateTime getDownWellTime() {
        return downWellTime;
    }

    public void setDownWellTime(LocalDateTime downWellTime) {
        this.downWellTime = downWellTime;
    }

    public LocalDateTime getUpWellTime() {
        return upWellTime;
    }

    public void setUpWellTime(LocalDateTime upWellTime) {
        this.upWellTime = upWellTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
