import java.time.LocalDate;

public class TerrestrialRobot extends Robot implements ResistanceEvaluable {

    private double maxSpeed;
    private TractionType traction;

    public TerrestrialRobot(String name, String manufacturer, int yearOfManufacture, LocalDate registrationDate, double maxSpeed, TractionType traction) {
        super(name, manufacturer, yearOfManufacture, registrationDate);
        this.maxSpeed = maxSpeed;
        this.traction = traction;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public TractionType getTraction() {
        return traction;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + ", manufactured by " + getManufacturer() + " in " + getYearOfManufacture() +
                ", use traction " + traction + " and reaches up to " + maxSpeed + " km/h. Was registered in " + getRegistrationDate();
    }

    @Override
    public String getResistanceReport() {
        if (traction == TractionType.TRACKS) {
            return getName() + ": Tracked traction confirmed. Suitable for competition.";
        } else {
            return getName() + ": traction " + traction + ". Does not meet the requirements.";
        }
    }
}
