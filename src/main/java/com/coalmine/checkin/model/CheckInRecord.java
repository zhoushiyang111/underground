package com.coalmine.checkin.model;

import java.time.LocalDateTime;

public class CheckInRecord {
    private Long id;
    private String workerName;
    private String workerNo;
    private String team;
    private LocalDateTime downWellTime;
    private LocalDateTime upWellTime;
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
