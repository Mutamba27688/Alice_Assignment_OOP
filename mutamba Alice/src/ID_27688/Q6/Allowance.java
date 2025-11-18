package ID_27688.Q6;

public class Allowance {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(double overtimeHours, double overtimeRate, double bonus) {
        if(overtimeHours < 0 || overtimeRate < 0 || bonus < 0)
            throw new IllegalArgumentException("Allowance values must be >= 0");
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.bonus = bonus;
    }

    // Getters
    public double getOvertimeHours() { return overtimeHours; }
    public double getOvertimeRate() { return overtimeRate; }
    public double getBonus() { return bonus; }

    public double totalAllowances() { return (overtimeHours * overtimeRate) + bonus; }
}
