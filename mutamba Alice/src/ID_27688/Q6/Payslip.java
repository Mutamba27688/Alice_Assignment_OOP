package ID_27688.Q6;

import java.util.Date;

public final class Payslip {
    private String payslipNumber;
    private Date issueDate;
    private Employee employee;
    private Payroll payroll;

    public Payslip(String payslipNumber, Date issueDate, Employee employee, Payroll payroll) {
        if(payslipNumber == null || payslipNumber.isEmpty()) throw new IllegalArgumentException("Payslip number cannot be empty");
        if(issueDate == null) throw new IllegalArgumentException("Issue date cannot be null");
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
        this.employee = employee;
        this.payroll = payroll;
    }

    public void generatePayslip() {
        System.out.println("\n====== PAYSLIP ======");
        System.out.println("Payslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Employee: " + employee.getFullName() + " (" + employee.getEmployeeID() + ")");
        System.out.println("Position: " + employee.getPosition());
        System.out.printf("Gross Salary: %.2f\n", payroll.grossSalary());
        System.out.printf("Total Deductions: %.2f\n", payroll.totalDeductions());
        System.out.printf("Net Salary: %.2f\n", payroll.netSalary());
        System.out.println("=====================\n");
    }
}
