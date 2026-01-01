package com.miningoplogbook.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "EquipmentUsage")
public class EquipmentUsage {
    @Id
    private int usageId;
    private int mineId;
    private int equipmentId;
    private LocalDate usageDate;
    private double runningHours;
    private String breakdown; // Y/N
    private double downtimeHours;

    @PrePersist
    @PreUpdate
    private void validate() {
        if (!"Y".equals(breakdown) && !"N".equals(breakdown))
            throw new IllegalArgumentException("Breakdown must be Y or N");
        if (runningHours < 0) throw new IllegalArgumentException("Running hours cannot be negative");
        if (downtimeHours < 0) throw new IllegalArgumentException("Downtime hours cannot be negative");
    }

    public int getUsageId() { return usageId; }
    public void setUsageId(int usageId) { this.usageId = usageId; }
    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }
    public int getEquipmentId() { return equipmentId; }
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }
    public LocalDate getUsageDate() { return usageDate; }
    public void setUsageDate(LocalDate usageDate) { this.usageDate = usageDate; }
    public double getRunningHours() { return runningHours; }
    public void setRunningHours(double runningHours) { this.runningHours = runningHours; }
    public String getBreakdown() { return breakdown; }
    public void setBreakdown(String breakdown) { this.breakdown = breakdown; }
    public double getDowntimeHours() { return downtimeHours; }
    public void setDowntimeHours(double downtimeHours) { this.downtimeHours = downtimeHours; }
}
