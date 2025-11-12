import java.time.LocalDate;
import java.util.Date;

public class AerialRobot extends Robot implements ResistanceEvaluable {

    private double maxAltitude;
    private int flightAutonomy;

    public AerialRobot(String name, String manufacturer, int yearOfManufacture, LocalDate registrationDate, double maxAltitude, int flightAutonomy) {
        super(name, manufacturer, yearOfManufacture, registrationDate);
        this.maxAltitude = maxAltitude;
        this.flightAutonomy = flightAutonomy;
    }

    public double getMaxAltitude() {
        return maxAltitude;
    }

    public int getFlightAutonomy() {
        return flightAutonomy;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + " flies up to " + maxAltitude + " m for " + flightAutonomy + " minutes. Manufactured in " +
                getYearOfManufacture() + " by " + getManufacturer() + ". Was registered in " + getRegistrationDate();
    }

    @Override
    public String getResistanceReport() {
        if (flightAutonomy >= 60) {
            return getName() + ": flight autonomy" + flightAutonomy + " minutes. Suitable for competition.";
        } else {
            return getName() + ": flight autonomy " + flightAutonomy + " minutes. Does not meet the requirements.";
        }
    }
}
