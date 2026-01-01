package com.miningoplogbook.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MineSite")
public class Minesite {
    @Id
    private int mineId;
    private String name;
    private String location;
    private String status; // ACTIVE/INACTIVE

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
