package com.miningoplogbook;

import com.miningoplogbook.dao.MineSiteDAO;
import com.miningoplogbook.dao.EquipmentDAO;
import com.miningoplogbook.dao.WorkerDAO;
import com.miningoplogbook.dao.ShiftLogDAO;
import com.miningoplogbook.dao.ProductionLogDAO;
import com.miningoplogbook.dao.EquipmentUsageDAO;
import com.miningoplogbook.dao.SafetyIncidentDAO;
import com.miningoplogbook.dao.ReportDAO;
import com.miningoplogbook.entity.Minesite;
import com.miningoplogbook.entity.Equipment;
import com.miningoplogbook.entity.Worker;
import com.miningoplogbook.entity.ShiftLog;
import com.miningoplogbook.entity.ProductionLog;
import com.miningoplogbook.entity.EquipmentUsage;
import com.miningoplogbook.entity.SafetyIncident;
import java.time.LocalDate;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MineSiteDAO mineDAO = new MineSiteDAO();
        EquipmentDAO equipmentDAO = new EquipmentDAO();
        WorkerDAO workerDAO = new WorkerDAO();
        ShiftLogDAO shiftDAO = new ShiftLogDAO();
        ProductionLogDAO prodDAO = new ProductionLogDAO();
        EquipmentUsageDAO usageDAO = new EquipmentUsageDAO();
        SafetyIncidentDAO incidentDAO = new SafetyIncidentDAO();
        ReportDAO reportDAO = new ReportDAO();

        int choice;

        do {
            System.out.println("\n===== MineOps Lite Menu =====");
            System.out.println("1. Register Mine Site");
            System.out.println("2. Update Mine Status");
            System.out.println("3. Register Equipment");
            System.out.println("4. Register Worker");
            System.out.println("5. Create Shift Log");
            System.out.println("6. Record Production Log");
            System.out.println("7. Record Equipment Usage");
            System.out.println("8. Report Safety Incident");
            System.out.println("9. Close Safety Incident");
            System.out.println("10. Run HQL Reports");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    Minesite m = new Minesite();
                    System.out.print("MineId: "); m.setMineId(sc.nextInt());
                    System.out.print("Name: "); m.setName(sc.next());
                    System.out.print("Location: "); m.setLocation(sc.next());
                    System.out.print("Status: "); m.setStatus(sc.next());
                    mineDAO.save(m);
                    break;

                case 2:
                    System.out.print("Enter MineId: ");
                    int id = sc.nextInt();
                    Minesite mine = mineDAO.findById(id);
                    if (mine == null) {
                        System.out.println("Mine not found");
                    } else {
                        System.out.print("New Status: ");
                        mine.setStatus(sc.next());
                        mineDAO.update(mine);
                    }
                    break;

                case 3:
                    Equipment e = new Equipment();
                    System.out.print("EquipmentId: "); e.setEquipmentId(sc.nextInt());
                    System.out.print("MineId: "); e.setMineId(sc.nextInt());
                    System.out.print("Name: "); e.setName(sc.next());
                    System.out.print("Type: "); e.setType(sc.next());
                    System.out.print("Status: "); e.setStatus(sc.next());
                    System.out.print("Purchase Date (YYYY-MM-DD): ");
                    e.setPurchaseDate(LocalDate.parse(sc.next()));
                    equipmentDAO.save(e);
                    break;

                case 4:
                    Worker w = new Worker();
                    System.out.print("WorkerId: "); w.setWorkerId(sc.nextInt());
                    System.out.print("MineId: "); w.setMineId(sc.nextInt());
                    System.out.print("Name: "); w.setName(sc.next());
                    System.out.print("Role: "); w.setRole(sc.next());
                    System.out.print("Phone: "); w.setPhone(sc.next());
                    workerDAO.save(w);
                    break;

                case 5:
                    ShiftLog sh = new ShiftLog();
                    System.out.print("ShiftId: "); sh.setShiftId(sc.nextInt());
                    System.out.print("MineId: "); sh.setMineId(sc.nextInt());
                    System.out.print("Shift Date (YYYY-MM-DD): ");
                    sh.setShiftDate(LocalDate.parse(sc.next()));
                    System.out.print("Shift Type (DAY/NIGHT): "); sh.setShiftType(sc.next());
                    System.out.print("SupervisorId: "); sh.setSupervisorId(sc.nextInt());
                    shiftDAO.save(sh);
                    break;

                case 6:
                    ProductionLog p = new ProductionLog();
                    System.out.print("ProdId: "); p.setProdId(sc.nextInt());
                    System.out.print("MineId: "); p.setMineId(sc.nextInt());
                    System.out.print("Log Date (YYYY-MM-DD): ");
                    p.setLogDate(LocalDate.parse(sc.next()));
                    System.out.print("Tonnes: "); p.setTonnes(sc.nextDouble());
                    System.out.print("Grade: "); p.setGrade(sc.nextDouble());
                    System.out.print("ShiftId (optional or 0): ");
                    int sId = sc.nextInt();
                    if (sId != 0) p.setShiftId(sId);
                    prodDAO.save(p);
                    break;

                case 7:
                    EquipmentUsage u = new EquipmentUsage();
                    System.out.print("UsageId: "); u.setUsageId(sc.nextInt());
                    System.out.print("MineId: "); u.setMineId(sc.nextInt());
                    System.out.print("EquipmentId: "); u.setEquipmentId(sc.nextInt());
                    System.out.print("Usage Date (YYYY-MM-DD): ");
                    u.setUsageDate(LocalDate.parse(sc.next()));
                    System.out.print("Running Hours: "); u.setRunningHours(sc.nextDouble());
                    System.out.print("Breakdown (Y/N): "); u.setBreakdown(sc.next());
                    System.out.print("Downtime Hours: "); u.setDowntimeHours(sc.nextDouble());
                    usageDAO.save(u);
                    break;

                case 8:
                    SafetyIncident si = new SafetyIncident();
                    System.out.print("IncidentId: "); si.setIncidentId(sc.nextInt());
                    System.out.print("MineId: "); si.setMineId(sc.nextInt());
                    System.out.print("Incident Date (YYYY-MM-DD): ");
                    si.setIncidentDate(LocalDate.parse(sc.next()));
                    System.out.print("Type: "); si.setType(sc.next());
                    System.out.print("Severity (1-5): "); si.setSeverity(sc.nextInt());
                    System.out.print("Cost: "); si.setCost(sc.nextDouble());
                    si.setStatus("OPEN");
                    incidentDAO.save(si);
                    break;

                case 9:
                    System.out.print("Enter IncidentId: ");
                    int iId = sc.nextInt();
                    SafetyIncident inc = incidentDAO.findById(iId);
                    if (inc == null) {
                        System.out.println("Incident not found");
                    } else {
                        inc.setStatus("CLOSED");
                        incidentDAO.update(inc);
                        System.out.println("Incident closed successfully");
                    }
                    break;

                case 10:
                    System.out.println("\n-- Running Reports --");
                    reportDAO.reportMonthlyProduction(sc);
                    reportDAO.reportProductionWithNames(sc);
                    reportDAO.reportGradeQuality(sc);
                    reportDAO.reportHighVolume(sc);
                    reportDAO.reportSafetyHeatmap(sc);
                    reportDAO.reportOpenIncidents(sc);
                    reportDAO.reportCostHotspots(sc);
                    System.out.println("-- Reports completed --");
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice, try again");
            }

        } while(choice != 0);

        sc.close();
        System.out.println("Bye!");
    }
}
