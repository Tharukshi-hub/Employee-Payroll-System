package Data;

 
public class Employee {

    
    private String Name;
    private String Address;
    private String Date_of_Birth;
    private String Email;
    private String Gender;
    private String Phone_Number;
    private String Designation;
    private double Salary;
    private String Highest_Education;

    //Constructor
    public Employee(String Name, String Address, String Date_of_Birth , String Email, String Gender, String Phone_Number, String Designation, double Salary, String Highest_Education)
    {
        this.Name = Name;
        this.Address = Address;
        this.Date_of_Birth = Date_of_Birth;
        this.Email = Email;
        this.Gender = Gender;
        this.Phone_Number = Phone_Number;
        this.Designation = Designation;
        this.Salary = Salary;
        this.Highest_Education = Highest_Education;
    }

    //Can read 
    public String getName() {
        return Name;
    }

    public String getAddress() {
        return Address;
    }

    public String getDate_of_Birth() {
        return Date_of_Birth;
    }

    public String getEmail() {
        return Email;
    }

    public String getGender() {
        return Gender;
    }

    public String getPhone_Number() {
        return Phone_Number;
    }

    public String getDesignation() {
        return Designation;
    }

    public double getSalary() {
        return Salary;
    }

    public String getHighest_Education() {
        return Highest_Education;
    }
    
    public void setName(String Name){
        this.Name = Name;
    }
    
     //Can update
     public void setAddress(String Address){
        this.Address = Address;
    }
     
      public void setDate_of_Birth(String Date_of_Birth){
        this.Date_of_Birth = Date_of_Birth;
    }
      
       public void setEmail(String Email){
        this.Email = Email;
    }
       
        public void setGender(String Gender){
        this.Gender = Gender;
    }
        
        public void setPhone_Number(String Phone_Number){
        this.Phone_Number = Phone_Number;
    }
        
        public void setDesignation(String Designation){
        this.Designation = Designation;
    }
        
        public void setSalary(double Salary){
        this.Salary = Salary;
    }
        
        public void setHighest_Education(String Highest_Education){
        this.Highest_Education = Highest_Education;
    }

     
}
