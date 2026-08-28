import java.util.*;
class Employee{
    private int empId;
    private String empName;
    private double salary;
    Employee(int empId, String empName, double salary){
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
    double getSalary(){
        return salary;
    }
}
class ManagerEmployee extends Employee{
    private double teamBonus;
    ManagerEmployee(int empId, String empName, double salary, double teamBonus){
        super(empId, empName, salary);
        this.teamBonus = teamBonus;
    }
    double effectiveSalary(){
        return getSalary() + teamBonus;
    }
}
class InternEmployee extends Employee{
    private double stipendCap;
    InternEmployee(int empId, String empName, double salary, double stipendCap){
        super(empId, empName, salary);
        this.stipendCap = stipendCap;
    }
    double effectiveSalary(){
        return Math.min(getSalary(), stipendCap);
    }
}
public class F2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double plainSalary = sc.nextDouble();
        double managerSalary = sc.nextDouble();
        double teamBonus = sc.nextDouble();
        double internSalary = sc.nextDouble();
        double stipendCap = sc.nextDouble();
        Employee plain = new Employee(1, "Plain Employee", plainSalary);
        ManagerEmployee manager =
            new ManagerEmployee(2, "Manager", managerSalary, teamBonus);
        InternEmployee intern =
            new InternEmployee(3, "Intern", internSalary, stipendCap);
        Employee[] employees = {plain, manager, intern};
        for(Employee emp : employees){
            if(emp instanceof ManagerEmployee){
                ManagerEmployee m = (ManagerEmployee) emp;
                System.out.println(
                    "Manager effective pay: Rs " + m.effectiveSalary()
                );
            }else if(emp instanceof InternEmployee){
                InternEmployee i = (InternEmployee) emp;
                System.out.println(
                    "Intern effective pay: Rs " + i.effectiveSalary()
                );
            }else{
                System.out.println(
                    "Plain employee pay: Rs " + emp.getSalary()
                );
            }
        }
        sc.close();
    }
}