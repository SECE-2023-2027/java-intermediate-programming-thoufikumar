import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("=== Employee Payroll Class Hierarchy ===");

            System.out.print("Enter Employee Name: ");
            String empName=sc.nextLine();

            System.out.print("Enter Employee Base Salary: ");
            double empSalary=sc.nextDouble();
            sc.nextLine();

            Employee emp=new Employee(empName,empSalary);

            System.out.print("Enter Manager Name: ");
            String mgrName=sc.nextLine();

            System.out.print("Enter Manager Base Salary: ");
            double mgrSalary=sc.nextDouble();

            System.out.print("Enter Manager Bonus: ");
            double bonus=sc.nextDouble();

            Manager mgr=new Manager(mgrName,mgrSalary,bonus);

            System.out.println("Employee Salary: "+emp.calculateSalary());
            System.out.println("Manager Salary: "+mgr.calculateSalary());
        }
    }
}

class Employee{
    protected String name;
    protected double baseSalary;

    public Employee(String name,double baseSalary){
        this.name=name;
        this.baseSalary=baseSalary;
    }

    public double calculateSalary(){
        return baseSalary;
    }
}

class Manager extends Employee{
    private final double bonus;

    public Manager(String name,double baseSalary,double bonus){
        super(name,baseSalary);
        this.bonus=bonus;
    }

    @Override
    public double calculateSalary(){
        return super.calculateSalary()+bonus;
    }
}