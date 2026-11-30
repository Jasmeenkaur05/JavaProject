package gstbilling.util;

import java.util.Scanner;

import gstbilling.dao.InvoiceReportDAO;
import gstbilling.dao.GSTSummaryDAO;
import gstbilling.dao.InvoiceCancellationDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== GST BILLING ASSISTANT =====");
            System.out.println("1. View Invoice");
            System.out.println("2. Export Invoice to CSV");
            System.out.println("3. GST Sales Summary");
            System.out.println("4. Cancel Invoice");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Invoice ID: ");
                    int viewId = sc.nextInt();

                    InvoiceReportDAO report =
                            new InvoiceReportDAO();

                    report.generateReport(viewId);
                    break;

                case 2:
                    System.out.print("Enter Invoice ID: ");
                    int csvId = sc.nextInt();
                    
                    InvoiceCSVExporter exporter =
                            new InvoiceCSVExporter();

                    exporter.exportInvoice(csvId);
                    break;

                case 3:
                    GSTSummaryDAO summary =
                            new GSTSummaryDAO();

                    summary.displayGSTSummary();
                    break;

                case 4:
                    System.out.print("Enter Invoice ID: ");
                    int cancelId = sc.nextInt();

                    InvoiceCancellationDAO cancellation =
                            new InvoiceCancellationDAO();

                    cancellation.cancelInvoice(cancelId);
                    break;

                case 5:
                    System.out.println(
                            "Thank you for using GST Billing Assistant!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}



