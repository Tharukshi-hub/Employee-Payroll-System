package Data;

 
public class Payroll {
    private final String Name;
    private final double basicSalary;
    private final double otHours;
    private final double otRate;
    private final double bonus;
    private final double EPF;
    private final double ETF;
    private final double grossSalary;
    private final double NetSalary;

    public Payroll(String Name, double basicSalary, double otHours, double otRate, double bonus, double EPF, double ETF, double grossSalary, double NetSalary, double NetSalary1) 
    {
        this.Name = Name;
        this.basicSalary = basicSalary;
        this.otHours = otHours;
        this.otRate = otRate;
        this.bonus = bonus;
        this.EPF = EPF;
        this.ETF = ETF;
        this.grossSalary = grossSalary;
        this.NetSalary = NetSalary;
    }
    public String getName(){
        return Name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getOtHours() {
        return otHours;
    }

    public double getOtRate() {
        return otRate;
    }

    public double getBonus() {
        return bonus;
    }

    public double getEPF() {
        return EPF;
    }

    public double getETF() {
        return ETF;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getNetSalary() {
        return NetSalary;
    }
    
   public String toString(){
       return "Employee: " +Name +
              "\nBasic Salary: " + basicSalary +
              "\nOT Hours: " + otHours +
              "\nOT Rate: " + otRate + 
              "\nBonus: " + bonus +
              "\nEPF: " + EPF +
              "\nETF: " + ETF +
              "\nGross Salary:" + grossSalary +
              "\nNet Salary: " + NetSalary;
   } 
}
