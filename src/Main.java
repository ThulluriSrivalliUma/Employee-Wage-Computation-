import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Welcome to Employee Wage Computation Program on Master Branch");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of companies that you wanted to caliculate the Employee Wasges: ");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++) {
            System.out.println("Enter the company name: ");
            String comapnyName= sc.nextLine();
            System.out.println("Enter the Wage: ");
            int wage= sc.nextInt();
            System.out.println("Enter the number of working days: ");
            int workingDays= sc.nextInt();
            System.out.println("Enter the number of working hours per month: ");
            int workingHours=sc.nextInt();
            sc.nextLine();
            Employee.calculateMonthlyWage(comapnyName,wage,workingDays,workingHours);
        }
    }
}
