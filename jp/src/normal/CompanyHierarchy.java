package normal;

import java.util.Scanner;

class Employee {
    protected int id;
    protected String name;
    protected String dob; 

    public Employee(int id, String name, String dob) {
        this.id = id;
        this.name = name;
        this.dob = dob;
    }

    public void displayInfo() {
        System.out.println("\n----- Details -----");
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Date of Birth : " + dob);
    }
}

class Manager extends Employee {
    protected double salary;

    public Manager(int id, String name, String dob, double salary) {
        super(id, name, dob);
        this.salary = salary;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Salary : " + salary);
    }
}

class SalesManager extends Manager {
    private double commission;

    public SalesManager(int id, String name, String dob, double salary, double commission) {
        super(id, name, dob, salary);
        this.commission = commission;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Commission : " + commission);
        System.out.println("Total Earnings : " + (salary + commission));
    }
}

public class CompanyHierarchy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    
        System.out.println("Enter details for Employee:");
        System.out.print("ID: ");
        int id1 = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Name: ");
        String name1 = sc.nextLine();
        System.out.print("DOB: ");
        String dob1 = sc.nextLine();
        Employee emp = new Employee(id1, name1, dob1);
        emp.displayInfo();


        System.out.println("\n--------------");
        System.out.println("Enter details for Manager:");
        System.out.print("ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name2 = sc.nextLine();
        System.out.print("DOB: ");
        String dob2 = sc.nextLine();
        System.out.print("Salary: ");
        double salary2 = sc.nextDouble();
        Manager mgr = new Manager(id2, name2, dob2, salary2);
        mgr.displayInfo();

  
        System.out.println("\n--------------");
        System.out.println("Enter details for SalesManager:");
        System.out.print("ID: ");
        int id3 = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Name: ");
        String name3 = sc.nextLine();
        System.out.print("DOB: ");
        String dob3 = sc.nextLine();
        System.out.print("Salary: ");
        double salary3 = sc.nextDouble();
        System.out.print("Commission: ");
        double comm = sc.nextDouble();

        SalesManager sm = new SalesManager(id3, name3, dob3, salary3, comm);
        sm.displayInfo();

        sc.close();
    }
}