import java.util.Scanner;

enum ShippingType {

    ECONOMY(0.8, 10),
    STANDARD(1.0, 20),
    EXPRESS(1.5, 40);

    private final double multiplier;
    private final double fixedFee;

    ShippingType(double multiplier, double fixedFee) {
        this.multiplier = multiplier;
        this.fixedFee = fixedFee;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public double getFixedFee() {
        return fixedFee;
    }
}

class CargoShipment {

    private static final double COST_PER_KG = 15;
    private static final double COST_PER_KM = 0.5;

    private final String customerName;
    private final double weight;
    private final double distance;
    private final ShippingType shippingType;

    public CargoShipment(String customerName, double weight, double distance, ShippingType shippingType) {
        this.customerName = customerName;
        this.weight = weight;
        this.distance = distance;
        this.shippingType = shippingType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getWeight() {
        return weight;
    }

    public double getDistance() {
        return distance;
    }

    public ShippingType getShippingType() {
        return shippingType;
    }

    public double calculateBaseFee() {
        return (weight * COST_PER_KG) + (distance * COST_PER_KM);
    }

    public double calculateTotalFee() {
        return (calculateBaseFee() * shippingType.getMultiplier()) + shippingType.getFixedFee();
    }

    public void displayInfo() {
        System.out.println("Customer name: " + customerName);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Shipping type: " + shippingType);
        System.out.println("Base fee: " + calculateBaseFee() + " TL");
        System.out.println("Total fee: " + calculateTotalFee() + " TL");
    }
}

public class CargoShipmentApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ShippingType[] types = ShippingType.values();
            System.out.println("Shipping types (no. name multiplier fixed-fee):");
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + " " + types[i] + " "
                        + types[i].getMultiplier() + " " + types[i].getFixedFee());
            }

            System.out.print("Customer name: ");
            String customerNameInput = scanner.nextLine();

            System.out.print("Cargo weight (kg): ");
            double weightInput = scanner.nextDouble();

            System.out.print("Shipping distance (km): ");
            double distanceInput = scanner.nextDouble();

            System.out.print("Shipping type (1-" + types.length + "): ");
            int shippingTypeInput = scanner.nextInt();

            if (shippingTypeInput < 1 || shippingTypeInput > types.length) {
                System.out.println("Invalid shipping type.");
                return;
            }

            CargoShipment shipment = new CargoShipment(
                    customerNameInput, weightInput, distanceInput, types[shippingTypeInput - 1]);
            System.out.println();
            shipment.displayInfo();
        }
    }
}
