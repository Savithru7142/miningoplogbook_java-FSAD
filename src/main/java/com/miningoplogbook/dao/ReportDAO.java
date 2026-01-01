package com.miningoplogbook.dao;

import com.miningoplogbook.entity.Equipment;
import com.miningoplogbook.entity.EquipmentUsage;
import com.miningoplogbook.entity.Minesite;
import com.miningoplogbook.entity.ProductionLog;
import com.miningoplogbook.entity.SafetyIncident;
import com.miningoplogbook.entity.ShiftLog;
import com.miningoplogbook.entity.Worker;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ReportDAO {

    public void reportMonthlyProduction(Scanner sc) {
        System.out.print("Month: "); int m = sc.nextInt();
        System.out.print("Year: "); int y = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select p.mineId, sum(p.tonnes) from ProductionLog p " +
                "where month(p.logDate)=:m and year(p.logDate)=:y " +
                "group by p.mineId order by sum(p.tonnes) desc", Object[].class);
            q.setParameter("m", m);
            q.setParameter("y", y);
            q.list().forEach(r -> System.out.println("MineId=" + r[0] + ", Tonnes=" + r[1]));
        }
    }

    public void reportProductionWithNames(Scanner sc) {
        System.out.print("Month: "); int m = sc.nextInt();
        System.out.print("Year: "); int y = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select m.name, sum(p.tonnes) from MineSite m, ProductionLog p " +
                "where m.mineId = p.mineId and month(p.logDate)=:m and year(p.logDate)=:y " +
                "group by m.name order by sum(p.tonnes) desc", Object[].class);
            q.setParameter("m", m);
            q.setParameter("y", y);
            q.list().forEach(r -> System.out.println("Mine=" + r[0] + ", Tonnes=" + r[1]));
        }
    }

    public void reportGradeQuality(Scanner sc) {
        System.out.print("Month: "); int m = sc.nextInt();
        System.out.print("Year: "); int y = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select p.mineId, avg(p.grade) from ProductionLog p " +
                "where month(p.logDate)=:m and year(p.logDate)=:y " +
                "group by p.mineId order by avg(p.grade) desc", Object[].class);
            q.setParameter("m", m);
            q.setParameter("y", y);
            q.list().forEach(r -> System.out.println("MineId=" + r[0] + ", AvgGrade=" + r[1]));
        }
    }

    public void reportHighVolume(Scanner sc) {
        System.out.print("Month: "); int m = sc.nextInt();
        System.out.print("Year: "); int y = sc.nextInt();
        System.out.print("Threshold Tonnes: "); double t = sc.nextDouble();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select p.mineId, sum(p.tonnes) from ProductionLog p " +
                "where month(p.logDate)=:m and year(p.logDate)=:y " +
                "group by p.mineId having sum(p.tonnes) > :t order by sum(p.tonnes) desc", Object[].class);
            q.setParameter("m", m);
            q.setParameter("y", y);
            q.setParameter("t", t);
            q.list().forEach(r -> System.out.println("MineId=" + r[0] + ", Tonnes=" + r[1]));
        }
    }

    public void reportSafetyHeatmap(Scanner sc) {
        System.out.print("From (YYYY-MM-DD): "); LocalDate f = LocalDate.parse(sc.next());
        System.out.print("To (YYYY-MM-DD): "); LocalDate t = LocalDate.parse(sc.next());
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select s.mineId, s.severity, count(s.incidentId) from SafetyIncident s " +
                "where s.incidentDate between :f and :t group by s.mineId, s.severity " +
                "order by s.mineId asc, s.severity desc", Object[].class);
            q.setParameter("f", f);
            q.setParameter("t", t);
            q.list().forEach(r -> System.out.println("MineId=" + r[0] + ", Severity=" + r[1] + ", Count=" + r[2]));
        }
    }

    public void reportOpenIncidents(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<SafetyIncident> q = s.createQuery(
                "from SafetyIncident s where s.mineId = :id and s.status = 'OPEN' order by s.incidentDate desc",
                SafetyIncident.class);
            q.setParameter("id", id);
            q.list().forEach(r -> System.out.println("IncidentId=" + r.getIncidentId() + ", Date=" + r.getIncidentDate()));
        }
    }

    public void reportCostHotspots(Scanner sc) {
        System.out.print("Month: "); int m = sc.nextInt();
        System.out.print("Year: "); int y = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select s.mineId, sum(s.cost) from SafetyIncident s " +
                "where month(s.incidentDate)=:m and year(s.incidentDate)=:y " +
                "group by s.mineId order by sum(s.cost) desc", Object[].class);
            q.setParameter("m", m);
            q.setParameter("y", y);
            q.list().forEach(r -> System.out.println("MineId=" + r[0] + ", Cost=" + r[1]));
        }
    }

    public void reportBreakdownTopN(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select u.equipmentId, count(u.usageId) from EquipmentUsage u " +
                "where u.mineId=:id and u.breakdown='Y' group by u.equipmentId order by count(u.usageId) desc",
                Object[].class);
            q.setParameter("id", id);
            q.setMaxResults(5);
            q.list().forEach(r -> System.out.println("Equipment=" + r[0] + ", Breakdowns=" + r[1]));
        }
    }

    public void reportDowntimeRange(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        System.out.print("From: "); LocalDate f = LocalDate.parse(sc.next());
        System.out.print("To: "); LocalDate t = LocalDate.parse(sc.next());
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select u.equipmentId, sum(u.downtimeHours) from EquipmentUsage u " +
                "where u.mineId=:id and u.usageDate between :f and :t group by u.equipmentId order by sum(u.downtimeHours) desc",
                Object[].class);
            q.setParameter("id", id);
            q.setParameter("f", f);
            q.setParameter("t", t);
            q.list().forEach(r -> System.out.println("Equipment=" + r[0] + ", Downtime=" + r[1]));
        }
    }

    public void reportEquipmentNamesBreakdown(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<Object[]> q = s.createQuery(
                "select e.name, count(u.usageId) from Equipment e, EquipmentUsage u " +
                "where e.equipmentId = u.equipmentId and e.mineId=:id and u.breakdown='Y' group by e.name order by count(u.usageId) desc",
                Object[].class);
            q.setParameter("id", id);
            q.list().forEach(r -> System.out.println("Equipment=" + r[0] + ", Breakdowns=" + r[1]));
        }
    }

    public void reportLatestIncidentsPaging(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        System.out.print("PageNo: "); int p = sc.nextInt();
        System.out.print("PageSize: "); int sz = sc.nextInt();
        try (Session s = HibernateUtil.getSession()) {
            Query<SafetyIncident> q = s.createQuery("from SafetyIncident s where s.mineId=:id order by s.incidentDate desc", SafetyIncident.class);
            q.setParameter("id", id);
            q.setFirstResult((p-1)*sz);
            q.setMaxResults(sz);
            q.list().forEach(r -> System.out.println("Incident=" + r.getIncidentId() + ", Date=" + r.getIncidentDate()));
        }
    }

    public void reportBulkMaintenance(Scanner sc) {
        System.out.print("MineId: "); int id = sc.nextInt();
        Transaction tx = null;
        try (Session s = HibernateUtil.getSession()) {
            tx = s.beginTransaction();
            Query<?> q = s.createQuery("update Equipment e set e.status='MAINTENANCE' where e.mineId=:id and e.status='BROKEN'");
            q.setParameter("id", id);
            int up = q.executeUpdate();
            tx.commit();
            System.out.println("Updated=" + up);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
