package employee;

public class Emp 
{
    public String name;
    public int empId;
    public String category;
    public double basicPay, hra, da, pf, allowance, grossPay, incomeTax, netPay;

    public Emp(String name, int id, String cat, double bp) 
    {
        this.name = name;
        this.empId = id;
        this.category = cat;
        this.basicPay = bp;
    }

    public void calculateSalary() 
    {
        hra = 0.20 * basicPay;         
        da = 0.10 * basicPay;          
        allowance = 0.05 * basicPay;   
        pf = 0.12 * basicPay;        
        
        grossPay = basicPay + hra + da + allowance;
        
        incomeTax = (grossPay > 50000) ? (0.10 * grossPay) : 0;
        
        netPay = grossPay - pf - incomeTax;
    }

    public void display() 
    {
        System.out.println("--- Salary Slip for " + name + " (ID: " + empId + ") ---");
        System.out.println("Category   : " + category);
        System.out.println("Basic Pay  : " + basicPay);
        System.out.println("HRA        : " + hra);
        System.out.println("DA         : " + da);
        System.out.println("Allowance  : " + allowance);
        System.out.println("Gross Pay  : " + grossPay);
        System.out.println("PF         : " + pf);
        System.out.println("Income Tax : " + incomeTax);
        System.out.println("---------------------------------");
        System.out.println("NET PAY    : " + netPay);
    }
}