import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        RobotRegistry registry = new RobotRegistry();

        registry.registerRobot(new TerrestrialRobot("T-1000", "RobotMachine", 2019, LocalDate.now(),
                40, TractionType.TRACKS));
        registry.registerRobot(new TerrestrialRobot("H-222", "RobotMachine", 2018, LocalDate.now(),
                40, TractionType.WHEELS));
        registry.registerRobot(new AerialRobot("SkyX-1", "AerialLovers", 2021, LocalDate.now(),
                3000, 75));
        registry.registerRobot(new AerialRobot("FlyBot-3", "AerialLovers", 2021, LocalDate.now(),
                2500, 45));
        registry.registerRobot(new AquaticRobot("SuperAquaRobot", "AquaService", 2024, LocalDate.now(),
                500, PropulsionType.HELIX));

        registry.listAllRobots();

        System.out.println("\nTerrestrial robots with speed > 30 km/h:");
        registry.filterTerrestrialBySpeed(30).forEach(robot -> System.out.println("· " + robot.getName()));

        System.out.println("\nRobots manufactured by AerialLovers: ");
        registry.searchByManufacturer("AerialLovers").forEach(robot -> System.out.println("· " + robot.getName()));

        System.out.println();

        ResistanceReportPrinter printer = new ResistanceReportPrinter();
        printer.printReport(registry.getResistanceEvaluables());
    }
}

