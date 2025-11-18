package ID_27688.Q6;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Organization and Department
        Organization org = new Organization(1, "TechCorp", "TC01", "12345678", "contact@techcorp.com", new Date(), new Date());
        Department dept = new Department(1, "TechCorp", "TC01", "12345678", "contact@techcorp.com", new Date(), new Date(),
                "IT", "ITD", "John Doe");

        // Employee input
        System.out.println("Enter Employee ID (>=1000):");
        int empId = sc.nextInt(); sc.nextLine();
        System.out.println("Full Name:");
        String fullName = sc.nextLine();
        System.out.println("Position:");
        String position = sc.nextLine();
        System.out.println("Base Salary:");
        double baseSalary = sc.nextDouble(); sc.nextLine();
        System.out.println("RSSB Registered? (true/false):");
        boolean rssbReg = sc.nextBoolean(); sc.nextLine();

        Employee emp = new Employee(1, "TechCorp", "TC01", "12345678", "contact@techcorp.com", new Date(), new Date(),
                "IT", "ITD", "John Doe", empId, fullName, position, baseSalary, rssbReg);

        // PayrollPeriod
        PayrollPeriod period = new PayrollPeriod(11, 2025, new Date(), new Date());

        // SalaryStructure
        SalaryStructure salaryStruct = new SalaryStructure(baseSalary, 200, 300);

        // Deductions
        Deduction deduction = new Deduction(baseSalary, 100, 50);

        // Allowances
        Allowance allowance = new Allowance(10, 20, 200);

        // Payroll
        Payroll payroll = new Payroll(salaryStruct, deduction, allowance);

        // Payslip
        Payslip payslip = new Payslip("PSL-001", new Date(), emp, payroll);
        payslip.generatePayslip();

        sc.close();
    }
}
