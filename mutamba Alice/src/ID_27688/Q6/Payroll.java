package ID_27688.Q6;

public class Payroll {
    private SalaryStructure salaryStructure;
    private Deduction deduction;
    private Allowance allowance;

    public Payroll(SalaryStructure salaryStructure, Deduction deduction, Allowance allowance) {
        this.salaryStructure = salaryStructure;
        this.deduction = deduction;
        this.allowance = allowance;
    }

    public double grossSalary() {
        return salaryStructure.getBasicPay() + salaryStructure.getTransportAllowance() + salaryStructure.getHousingAllowance() + allowance.totalAllowances();
    }

    public double totalDeductions() {
        return deduction.totalDeductions();
    }

    public double netSalary() {
        return grossSalary() - totalDeductions();
    }
}
