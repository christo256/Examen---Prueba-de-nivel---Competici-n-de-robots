import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RobotRegistry {
    private List<Robot> robots = new ArrayList<>();

    // Registrar un robot
    public void registerRobot(Robot robot) {
        robots.add(robot);
    }

    // Listar todos los robots registrados con su descripción técnica
    public void listAllRobots() {
        robots.forEach(r -> System.out.println("- " + r.getTechnicalDescription()));
    }

    // Filtrar robots terrestres con velocidad mayor a X km/h
    public List<TerrestrialRobot> filterTerrestrialBySpeed(double minSpeed) {
        return robots.stream()
                .filter(r -> r instanceof TerrestrialRobot)
                .map(r -> (TerrestrialRobot) r)
                .filter(t -> t.getMaxSpeed() > minSpeed)
                .collect(Collectors.toList());
    }

    // Buscar robots por fabricante
    public List<Robot> searchByManufacturer(String manufacturer) {
        return robots.stream()
                .filter(r -> r.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    // Obtener robots aptos para la competición extrema
    public List<ResistanceEvaluable> getResistanceEvaluables() {
        return robots.stream()
                .filter(robot -> robot instanceof ResistanceEvaluable)
                .map(robot -> (ResistanceEvaluable) robot)
                .collect(Collectors.toList());
    }
}

