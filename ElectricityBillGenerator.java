import java.util.Scanner;

interface ElectricityBill {
    double calculateBill(int units);
}

class DomesticCustomer implements ElectricityBill {

    @Override
    public double calculateBill(int units) {

        double bill = 0;

        if (units <= 100) {
            bill = units * 4.71;
        }
        else if (units <= 300) {
            bill = (100 * 4.71)
                    + ((units - 100) * 10.29);
        }
        else if (units <= 500) {
            bill = (100 * 4.71)
                    + (200 * 10.29)
                    + ((units - 300) * 14.55);
        }
        else if (units <= 1000) {
            bill = (100 * 4.71)
                    + (200 * 10.29)
                    + (200 * 14.55)
                    + ((units - 500) * 16.64);
        }
        else {
            bill = (100 * 4.71)
                    + (200 * 10.29)
                    + (200 * 14.55)
                    + (500 * 16.64)
                    + ((units - 1000) * 16.64);
        }

        return bill;
    }
}

class CommercialCustomer implements ElectricityBill {

    @Override
    public double calculateBill(int units) {

        if (units <= 100) {
            return units * 8.70;
        }
        else if (units <= 200) {
            return (100 * 8.70)
                    + ((units - 100) * 10.00);
        }
        else {
            return (100 * 8.70)
                    + (100 * 10.00)
                    + ((units - 200) * 12.00);
        }
    }
}

class InvalidUnitException extends Exception {

    public InvalidUnitException(String message) {
        super(message);
    }
}

public class ElectricityBillGenerator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer type (domestic/commercial): ");
        String customerType = scanner.nextLine().toLowerCase();

        System.out.print("Enter number of units consumed: ");
        int units = scanner.nextInt();

        try {
            if (units < 0) {
                throw new InvalidUnitException("Units consumed cannot be negative.");
            }

            ElectricityBill billCalculator;

            if (customerType.equals("domestic")) {
                billCalculator = new DomesticCustomer();
            } else if (customerType.equals("commercial")) {
                billCalculator = new CommercialCustomer();
            } else {
                System.out.println("Invalid customer type. Please enter 'domestic' or 'commercial'.");
                return;
            }

            double billAmount = billCalculator.calculateBill(units);
            System.out.printf("The electricity bill for %d units is: %.2f%n", units, billAmount);

        } catch (InvalidUnitException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
