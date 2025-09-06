import java.util.Scanner;
import java.text.DecimalFormat;

// Enumeration for BMI classification
enum Signal {
    ADJUST_DIET_AND_EXERCISE,
    CONSULT_HEALTH_PROFESSIONAL,
    MAINTAIN_HEALTHY_LIFESTYLE
}

// Class representing the BMI Calculator
class BMICalculator {
    private int height; // in centimeters
    private int weight; // in kilograms

    private static final int MIN_HEIGHT = 50;
    private static final int MAX_HEIGHT = 250;
    private static final int MIN_WEIGHT = 5;
    private static final int MAX_WEIGHT = 200;

    public BMICalculator() {
        this.height = 0;
        this.weight = 0;
    }

    public boolean setInitialBody(int height, int weight) {
        if (isValid(height, MIN_HEIGHT, MAX_HEIGHT) && isValid(weight, MIN_WEIGHT, MAX_WEIGHT)) {
            this.height = height;
            this.weight = weight;
            return true;
        } else {
            return false;
        }
    }

    private boolean isValid(int value, int min, int max) {
        return value >= min && value <= max;
    }

    public boolean isInitialized() {
        return height != 0 && weight != 0;
    }

    public double calculateBMI() {
        if (!isInitialized()) return -1; // invalid BMI
        return (double) weight / Math.pow((height / 100.0), 2);
    }

    public Signal classifyBMI() {
        double bmi = calculateBMI();
        if (bmi < 0) {
            return null;
        } else if (bmi > 25) {
            return Signal.ADJUST_DIET_AND_EXERCISE;
        } else if (bmi < 18.5) {
            return Signal.CONSULT_HEALTH_PROFESSIONAL;
        } else {
            return Signal.MAINTAIN_HEALTHY_LIFESTYLE;
        }
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }
}

// Tester class with main method
public class BMICalculatorTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BMICalculator bmiCalculator = new BMICalculator();
        char choice;

        do {
            System.out.println("\n\t\tBMI Calculator Tester\n");
            System.out.println("1. Display BMI");
            System.out.println("2. Set Initial Body Measurements");
            System.out.println("3. Classify BMI");
            System.out.println("4. Quit");
            System.out.print("Enter choice (1-4): ");
            choice = scanner.next().charAt(0);
            System.out.println();

            switch (choice) {
                case '1':
                    option1(bmiCalculator);
                    break;
                case '2':
                    option2(bmiCalculator, scanner);
                    break;
                case '3':
                    option3(bmiCalculator);
                    break;
                case '4':
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        } while (choice != '4');

        scanner.close();
    }

    private static void option1(BMICalculator bmiCalculator) {
        if (!bmiCalculator.isInitialized()) {
            System.out.println("Please set valid height and weight first (Option 2).");
            return;
        }
        DecimalFormat df = new DecimalFormat("#.##");
        double bmi = bmiCalculator.calculateBMI();
        System.out.println("Calculated BMI: " + df.format(bmi));
        System.out.println("Height: " + bmiCalculator.getHeight() + " cm");
        System.out.println("Weight: " + bmiCalculator.getWeight() + " kg");
    }

    private static void option2(BMICalculator bmiCalculator, Scanner scanner) {
        System.out.print("Enter height in centimeters (50-250): ");
        int height = scanner.nextInt();
        System.out.print("Enter weight in kilograms (5-200): ");
        int weight = scanner.nextInt();

        if (!bmiCalculator.setInitialBody(height, weight)) {
            System.out.println("Invalid input. Height must be 50-250 cm and weight must be 5-200 kg.");
        } else {
            System.out.println("Measurements saved successfully.");
        }
    }

    private static void option3(BMICalculator bmiCalculator) {
        if (!bmiCalculator.isInitialized()) {
            System.out.println("Please set valid height and weight first (Option 2).");
            return;
        }
        Signal result = bmiCalculator.classifyBMI();
        System.out.println("BMI Classification: " + result);
    }
}
