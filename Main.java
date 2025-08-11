
import java.util.ArrayList;



abstract  class Emplaoyee{
    private String name;
    private int id;
    public Emplaoyee(String name, int id){
        this.name = name;
        this.id = id;

    }
    public String getName(){
        return name;  
    }
    public int getId(){
        return id;
    }
    public abstract double calculateSalary();
    @Override public String toString(){
        return "Employee[name="+name+", id="+id+",salary="+calculateSalary()+"]";
    }
}
class FullTimeEmployee extends Emplaoyee{
    private double MonthSalary;
    public FullTimeEmployee(String name, int id, double MonthSalary){
         super(name, id);
         this.MonthSalary = MonthSalary;

    }
    public double calculateSalary(){
        return MonthSalary;
        
    }
}
class PartTimeEmployee extends Emplaoyee{
    private int hoursWorked;
    private double hourlyRate;
    public PartTimeEmployee(String name, int id, int hoursWorked,double hourlyRate){
        super(name,id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary(){
        return hoursWorked * hourlyRate;
    }
}

class PayrollSystem{
    private ArrayList<Emplaoyee> employeelist;
    public PayrollSystem(){
        employeelist = new ArrayList<>();

    }
    public void addEmployee(Emplaoyee employee){
        employeelist.add(employee);
    }
    public void removeEmployee(int id){
        Emplaoyee employeeToremove = null;
        for(Emplaoyee emplaoyee : employeelist){
            if(emplaoyee.getId()==id){
                employeeToremove = emplaoyee;
                break;
            }
        }
        if(employeeToremove != null){
            employeelist.remove(employeeToremove);
        }
    }

    public void displayEmployee(){
        for(Emplaoyee emplaoyee : employeelist){
            System.out.println(emplaoyee);

        }
    }
}

public class Main{
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("vikas",1 , 70000);
        PartTimeEmployee emp2 = new PartTimeEmployee("janvi", 2, 40, 100);
        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initail employee details :");
        payrollSystem.displayEmployee();
        System.out.println("Removing employees : ");
        payrollSystem.removeEmployee(2);
        System.out.println("Remaining employees details : ");
        payrollSystem.displayEmployee();
    }
}