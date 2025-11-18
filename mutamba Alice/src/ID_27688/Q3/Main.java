package ID_27688.Q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27688";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Tax Administration System - Q3. Student ID: " + STUDENT_ID);

            // Authority and category
            System.out.print("Enter tax authority name: ");
            String authorityName = sc.nextLine().trim();
            System.out.print("Enter region: ");
            String region = sc.nextLine().trim();
            System.out.print("Enter authority email: ");
            String authorityEmail = sc.nextLine().trim();

            System.out.print("Enter tax category name: ");
            String categoryName = sc.nextLine().trim();
            System.out.print("Enter tax rate (e.g., 0.15 for 15%): ");
            double rate = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter tax category code (>=3 chars): ");
            String code = sc.nextLine().trim();

            // Taxpayer
            System.out.print("Enter taxpayer TIN (9 digits): ");
            String tin = sc.nextLine().trim();
            System.out.print("Enter taxpayer name: ");
            String taxpayerName = sc.nextLine().trim();
            System.out.print("Enter taxpayer address: ");
            String address = sc.nextLine().trim();

            // Employer
            System.out.print("Enter employer name: ");
            String employerName = sc.nextLine().trim();
            System.out.print("Enter employer TIN (9 digits): ");
            String employerTIN = sc.nextLine().trim();
            System.out.print("Enter employer contact (10 digits): ");
            String employerContact = sc.nextLine().trim();

            // Employee
            System.out.print("Enter employee name: ");
            String employeeName = sc.nextLine().trim();
            System.out.print("Enter employee salary (>0): ");
            double salary = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter employee TIN (9 digits): ");
            String employeeTIN = sc.nextLine().trim();

            // Declaration
            System.out.print("Enter declaration month (e.g., 2025-11): ");
            String declarationMonth = sc.nextLine().trim();
            System.out.print("Enter total income (>=0): ");
            double totalIncome = Double.parseDouble(sc.nextLine().trim());

            // Assessment
            LocalDate assessmentDate = LocalDate.now();
            System.out.print("Enter assessed tax (>=0) (you can enter 0 to compute): ");
            double assessedTax = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter tax credits (>=0): ");
            double taxCredits = Double.parseDouble(sc.nextLine().trim());

            // Payment
            LocalDate paymentDate = LocalDate.now();
            System.out.print("Enter payment amount (>0): ");
            double paymentAmount = Double.parseDouble(sc.nextLine().trim());

            // Receipt number
            System.out.print("Enter receipt number: ");
            String receiptNo = sc.nextLine().trim();

            // Build TaxRecord object (deep constructor chain)
            LocalDate now = LocalDate.now();
            int id = 1;

            TaxRecord record = new TaxRecord(
                    id, now, now,
                    authorityName, region, authorityEmail,
                    categoryName, rate, code,
                    tin, taxpayerName, address,
                    employerName, employerTIN, employerContact,
                    employeeName, salary, employeeTIN,
                    declarationMonth, totalIncome,
                    assessmentDate, assessedTax, taxCredits,
                    paymentDate, paymentAmount,
                    receiptNo
            );

            double computedTax = record.computeTax();

            // Print summary — append STUDENT_ID to each output (assignment rule)
            System.out.println("=== TAX RECORD SUMMARY " + STUDENT_ID + " ===");
            System.out.println("Receipt No: " + record.getReceiptNo() + " " + STUDENT_ID);
            System.out.println("Taxpayer: " + record.getTaxpayerName() + " (TIN: " + record.getTin() + ") " + STUDENT_ID);
            System.out.println("Employee: " + record.getEmployeeName() + " (TIN: " + record.getEmployeeTIN() + ") " + STUDENT_ID);
            System.out.println("Salary: " + record.getSalary() + " " + STUDENT_ID);
            System.out.println("Tax Rate: " + record.getRate() + " " + STUDENT_ID);
            System.out.println("Tax Credits: " + record.getTaxCredits() + " " + STUDENT_ID);
            System.out.println("Computed Tax: " + computedTax + " " + STUDENT_ID);
            System.out.println("Assessed Tax (input): " + record.getAssessedTax() + " " + STUDENT_ID);
            System.out.println("Payment Amount: " + record.getPaymentAmount() + " " + STUDENT_ID);
            if (record.getPaymentAmount() < computedTax) {
                System.out.println("Balance due: " + (computedTax - record.getPaymentAmount()) + " " + STUDENT_ID);
            } else {
                System.out.println("Overpayment/Change: " + (record.getPaymentAmount() - computedTax) + " " + STUDENT_ID);
            }
            System.out.println("=== END OF SUMMARY " + STUDENT_ID + " ===");

        } catch (TaxDataException te) {
            System.out.println("Validation error: " + te.getMessage() + " " + STUDENT_ID);
        } catch (NumberFormatException ne) {
            System.out.println("Invalid numeric input: " + ne.getMessage() + " " + STUDENT_ID);
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + " " + STUDENT_ID);
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}

