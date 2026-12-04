import java.util.Scanner;

class Battery {

    private static final int DEFAULT_CHARGE_LEVEL = 50;

    private int chargeLevel;

    public Battery(int chargeLevel) {
        setChargeLevel(chargeLevel);
    }

    public int getChargeLevel() {
        return chargeLevel;
    }

    public void setChargeLevel(int chargeLevel) {
        if (chargeLevel >= 0 && chargeLevel <= 100) {
            this.chargeLevel = chargeLevel;
        } else {
            this.chargeLevel = DEFAULT_CHARGE_LEVEL;
            System.out.println("Invalid charge level. It was automatically set to "
                    + DEFAULT_CHARGE_LEVEL + ".");
        }
    }
}

class ElectricCar {

    private String brand;
    private String model;
    private final Battery battery;

    public ElectricCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.battery = new Battery(100);
    }

    public ElectricCar(String brand, String model, int chargeLevel) {
        this(brand, model);
        this.battery.setChargeLevel(chargeLevel);
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Battery getBattery() {
        return battery;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }
}

public class ElectricCarApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Car brand: ");
            String brand = scanner.nextLine();

            System.out.print("Car model: ");
            String model = scanner.nextLine();

            System.out.print("Initial battery charge level (0-100): ");
            int chargeLevel = scanner.nextInt();

            ElectricCar car = new ElectricCar(brand, model, chargeLevel);

            System.out.println("\n--- Car info ---");
            System.out.println("Brand: " + car.getBrand());
            System.out.println("Model: " + car.getModel());
            System.out.println("Battery charge level: " + car.getBattery().getChargeLevel());

            System.out.print("\nNew battery charge level (0-100): ");
            int newChargeLevel = scanner.nextInt();
            car.getBattery().setChargeLevel(newChargeLevel);

            System.out.println("Current battery charge level: " + car.getBattery().getChargeLevel());
        }
    }
}
