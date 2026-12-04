import java.util.Scanner;

class AirConditioner {

    private static final int MIN_TEMPERATURE = 16;
    private static final int MAX_TEMPERATURE = 30;
    private static final int DEFAULT_TEMPERATURE = 24;
    private static final int MIN_FAN_SPEED = 1;
    private static final int MAX_FAN_SPEED = 5;
    private static final int DEFAULT_FAN_SPEED = 1;

    private String brand;
    private int temperature;
    private int fanSpeed;

    public AirConditioner(String brand, int temperature, int fanSpeed) {
        this.brand = brand;
        setTemperature(temperature);
        setFanSpeed(fanSpeed);
    }

    public String getBrand() {
        return brand;
    }

    public int getTemperature() {
        return temperature;
    }

    public int getFanSpeed() {
        return fanSpeed;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setTemperature(int temperature) {
        if (temperature >= MIN_TEMPERATURE && temperature <= MAX_TEMPERATURE) {
            this.temperature = temperature;
        } else {
            System.out.println("Invalid temperature. It was automatically set to "
                    + DEFAULT_TEMPERATURE + " degrees.");
            this.temperature = DEFAULT_TEMPERATURE;
        }
    }

    public void setFanSpeed(int fanSpeed) {
        if (fanSpeed >= MIN_FAN_SPEED && fanSpeed <= MAX_FAN_SPEED) {
            this.fanSpeed = fanSpeed;
        } else {
            System.out.println("Invalid fan speed. It was automatically set to level "
                    + DEFAULT_FAN_SPEED + ".");
            this.fanSpeed = DEFAULT_FAN_SPEED;
        }
    }
}

public class AirConditionerApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter air conditioner brand: ");
            String brandInput = scanner.nextLine();

            System.out.print("Enter temperature (16-30): ");
            int temperatureInput = scanner.nextInt();

            System.out.print("Enter fan speed (1-5): ");
            int fanSpeedInput = scanner.nextInt();

            AirConditioner ac = new AirConditioner(brandInput, temperatureInput, fanSpeedInput);

            System.out.println("\nAir conditioner info:");
            System.out.println("Brand: " + ac.getBrand());
            System.out.println("Temperature: " + ac.getTemperature());
            System.out.println("Fan speed: " + ac.getFanSpeed());
        }
    }
}
