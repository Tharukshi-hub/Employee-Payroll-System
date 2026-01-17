package Data;

 
public class PayrollCal {
    private final double basicSalary;
    private final double otHours;
    private final double otRate;
    private final double bonus;
    private final double tax;
     
    
    public PayrollCal(double basicSalary, double otHours, double otRate, double bonus, double tax) 
    {
        this.basicSalary = basicSalary;
        this.otHours = otHours;
        this.otRate = otRate;
        this.bonus = bonus;
        this.tax = tax;
    }
    
    //can Read
    public double getEPF(){
        return basicSalary * 0.08;
    }
    
    public double getETF(){
        return basicSalary * 0.03;
    }
    
    public double getOTAmount(){
        return otHours * otRate;
    }
    
    public double grossSalary(){
        return basicSalary + getOTAmount() + bonus;
    }
    
    public double getNetSalary(){
        return grossSalary() + (getEPF() + tax);
    }

     

     

    
}
