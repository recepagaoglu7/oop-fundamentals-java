import java.util.Scanner;

enum FilamentType {

    PLA(1.0, 10),
    PETG(1.3, 20),
    TPU(1.6, 30);

    private final double multiplier;
    private final double fixedFee;

    FilamentType(double multiplier, double fixedFee) {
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

class PrintJob {

    private static final double COST_PER_GRAM = 1.5;
    private static final double COST_PER_HOUR = 12;

    private final String customerName;
    private final double materialAmount;
    private final double printingHours;
    private final FilamentType filamentType;

    public PrintJob(String customerName, double materialAmount, double printingHours, FilamentType filamentType) {
        this.customerName = customerName;
        this.materialAmount = materialAmount;
        this.printingHours = printingHours;
        this.filamentType = filamentType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getMaterialAmount() {
        return materialAmount;
    }

    public double getPrintingHours() {
        return printingHours;
    }

    public FilamentType getFilamentType() {
        return filamentType;
    }

    public double calculateBaseCost() {
        return (materialAmount * COST_PER_GRAM) + (printingHours * COST_PER_HOUR);
    }

    public double calculateTotalCost() {
        return (calculateBaseCost() * filamentType.getMultiplier()) + filamentType.getFixedFee();
    }

    public void displayInfo() {
        System.out.println("Customer name: " + customerName);
        System.out.println("Material amount: " + materialAmount + " g");
        System.out.println("Printing time: " + printingHours + " hours");
        System.out.println("Filament type: " + filamentType);
        System.out.println("Base cost: " + calculateBaseCost() + " TL");
        System.out.println("Total cost: " + calculateTotalCost() + " TL");
    }
}

public class PrintJobApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            FilamentType[] types = FilamentType.values();
            System.out.println("Filament types (no. name multiplier fixed-fee):");
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + " " + types[i] + " "
                        + types[i].getMultiplier() + " " + types[i].getFixedFee());
            }

            System.out.print("Customer name: ");
            String customerNameInput = scanner.nextLine();

            System.out.print("Material amount (grams): ");
            double materialAmountInput = scanner.nextDouble();

            System.out.print("Printing time (hours): ");
            double printingHoursInput = scanner.nextDouble();

            System.out.print("Filament type (1-" + types.length + "): ");
            int filamentTypeInput = scanner.nextInt();

            if (filamentTypeInput < 1 || filamentTypeInput > types.length) {
                System.out.println("Invalid filament type.");
                return;
            }

            PrintJob printJob = new PrintJob(
                    customerNameInput, materialAmountInput, printingHoursInput, types[filamentTypeInput - 1]);
            System.out.println();
            printJob.displayInfo();
        }
    }
}
