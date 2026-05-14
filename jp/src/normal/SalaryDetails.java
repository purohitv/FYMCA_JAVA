package normal;
import employee.Emp;
import java.util.Scanner;

public class SalaryDetails 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); //Because when we use sc.nextInt() it gives a new line by default so to consueme it we need this 

        System.out.print("Enter Category: ");
        String cat = sc.nextLine();

        System.out.print("Enter Basic Pay: ");
        double bp = sc.nextDouble();

        Emp e1 = new Emp(name, id, cat, bp);
        
        e1.calculateSalary();
        e1.display();

        sc.close();
    }
}