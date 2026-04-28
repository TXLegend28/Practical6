import java.util.Scanner;

public class SalesSummary {
    public static void main(String[] args) {

        double[][] sales = new double[5][4];
        Scanner input = new Scanner(System.in);

        System.out.println("Enter sales data for last month:");
        System.out.println("For each sale slip, enter: salesperson number (1-4),");
        System.out.println("product number (1-5), and dollar value.");
        System.out.println("Enter -1 for salesperson to quit.\n");


        while (true) {
            System.out.print("Enter salesperson number (1-4, or -1 to quit): ");
            int salesperson = input.nextInt();

            if (salesperson == -1) {
                break;
            }


            if (salesperson < 1 || salesperson > 4) {
                System.out.println("Invalid salesperson number. Must be 1-4.");
                continue;
            }

            System.out.print("Enter product number (1-5): ");
            int product = input.nextInt();


            if (product < 1 || product > 5) {
                System.out.println("Invalid product number. Must be 1-5.");
                continue;
            }

            System.out.print("Enter dollar value: $");
            double value = input.nextDouble();

            if (value < 0) {
                System.out.println("Dollar value cannot be negative.");
                continue;
            }


            sales[product - 1][salesperson - 1] += value;
        }


        double[] productTotals = new double[5];
        double[] salespersonTotals = new double[4];


        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                productTotals[i] += sales[i][j];
            }
        }


        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 5; i++) {
                salespersonTotals[j] += sales[i][j];
            }
        }

        // Display results in tabular format
        System.out.println("\n\nSALES SUMMARY FOR LAST MONTH");
        System.out.println("==============================================");

        // Print header
        System.out.printf("%-12s", "Product");
        for (int j = 1; j <= 4; j++) {
            System.out.printf("Salesperson %-4d", j);
        }
        System.out.printf("%-12s%n", "Total");

        // Print separator
        System.out.print("------------");
        for (int j = 0; j < 4; j++) {
            System.out.print("---------------");
        }
        System.out.println("------------");

        // Print rows with product data and row totals
        for (int i = 0; i < 5; i++) {
            System.out.printf("Product %-5d", (i + 1));
            for (int j = 0; j < 4; j++) {
                System.out.printf("$%-14.2f", sales[i][j]);
            }
            System.out.printf("$%-12.2f%n", productTotals[i]);
        }

        // Print separator
        System.out.print("------------");
        for (int j = 0; j < 4; j++) {
            System.out.print("---------------");
        }
        System.out.println("------------");

        // Print column totals
        System.out.printf("%-12s", "Total");
        double grandTotal = 0;
        for (int j = 0; j < 4; j++) {
            System.out.printf("$%-14.2f", salespersonTotals[j]);
            grandTotal += salespersonTotals[j];
        }
        System.out.printf("$%-12.2f%n", grandTotal);

        System.out.println("==============================================");
        System.out.printf("Grand Total: $%.2f%n", grandTotal);

        input.close();
    }
}