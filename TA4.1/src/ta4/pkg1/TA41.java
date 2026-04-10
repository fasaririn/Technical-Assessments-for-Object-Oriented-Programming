package ta4.pkg1;

import java.util.Scanner;

public class TA41 {

    // Annual compounding
    public static double compAnnual(double bal, double rate, int year) {
        for (int i = 0; i < year; i++) {
            bal += bal * rate;
        }
        return bal;
    }

    // Monthly compounding
    public static double compMonthly(double bal, double rate, int year) {
        for (int i = 0; i < year * 12; i++) {
            bal += bal * (rate / 12);
        }
        return bal;
    }

    // Daily compounding
    public static double compDaily(double bal, double rate, int year) {
        for (int i = 0; i < year * 365; i++) {
            bal += bal * (rate / 365);
        }
        return bal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continueProg;

        do {
            System.out.print("Enter initial balance: ");
            double bal = sc.nextDouble();

            System.out.print("Enter annual interest rate: ");
            double rate = sc.nextDouble() / 100;

            int years = 10; // Fixed to 10 years

            System.out.println("\nBank Account Value for each year (1 to 10):");
            System.out.println("Year\tAnnual Compounded\tMonthly Compounded\tDaily Compounded");

            for (int currentYear = 1; currentYear <= years; currentYear++) {
                double valueAnnual = compAnnual(bal, rate, currentYear);
                double valueMonthly = compMonthly(bal, rate, currentYear);
                double valueDaily = compDaily(bal, rate, currentYear);

                System.out.println(currentYear + "\t $" + String.format("%,.2f", valueAnnual) 
                    + "\t\t\t $" + String.format("%,.2f", valueMonthly) 
                    + "\t\t\t $" + String.format("%,.2f", valueDaily));
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            continueProg = sc.next();
        } while (continueProg.equalsIgnoreCase("yes"));

        sc.close();
    }
}
