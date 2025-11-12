import java.time.LocalDate;
import java.util.Date;

public abstract class Robot {

    private String name;
    private String manufacturer;
    private int yearOfManufacture;
    private LocalDate registrationDate;


    public Robot(String name, String manufacturer, int yearOfManufacture, LocalDate registrationDate) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.yearOfManufacture = yearOfManufacture;
        this.registrationDate = registrationDate;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public abstract String getTechnicalDescription();

}
