import java.time.LocalDate;
import java.util.Date;

public class AquaticRobot extends Robot {
    private double maxDepth;
    private PropulsionType propulsionType;

    public AquaticRobot(String name, String manufacturer, int yearOfManufacture, LocalDate registrationDate, double maxDepth, PropulsionType propulsionType) {
        super(name, manufacturer, yearOfManufacture, registrationDate);
        this.maxDepth = maxDepth;
        this.propulsionType = propulsionType;
    }

    public double getMaxDepth() {
        return maxDepth;
    }

    public PropulsionType getPropulsionType() {
        return propulsionType;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + " reaches a depth of " + maxDepth + " m with propulsion type " + propulsionType +
                ". Manufactured by " + getManufacturer() + " in " + getYearOfManufacture() +  ". Was registered in " + getRegistrationDate();
    }
}
