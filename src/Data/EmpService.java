package Data;

 
public class EmpService {
    // SEARCH
        public static Employee searchEmployee(String keyword){
        for(Employee emp : EmpStorage.employees){
            if(emp.getName().equalsIgnoreCase(keyword) || emp.getPhone_Number().equals(keyword)){
                return emp;
            }
        }
        return null;
    } 
   
   //DELETE
        public static void deleteEmployee(Employee emp){
            EmpStorage.employees.remove(emp);
        }
       
   /*UPDATE
        public static void updateEmployee(Employee emp, String Name, String Address, String Date_of_Birth, String Email, 
                                          String Gender, String Phone_Number, String Designation, double Salary, String Highest_Education){
             emp.getName();
             emp.getAddress();
             emp.getDate_of_Birth();
             emp.getEmail();
             emp.getGender();
             emp.getPhone_Number();
             emp.getDesignation();
             emp.getSalary();
             emp.getHighest_Education();
        }*/
}
