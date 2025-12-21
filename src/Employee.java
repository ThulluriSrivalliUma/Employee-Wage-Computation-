public class Employee {
    public static void calculateMonthlyWage(String companyName, int wagePerHour, int workingDayPerMonth, int maxHoursPerMonth) {
        int totalWage = 0;
        int totalHours = 0;
        int totalDays = 0;
        int presentDays = 0;
        while (totalHours<maxHoursPerMonth && totalDays<workingDayPerMonth) {
            totalDays++;
            int attendance=(int)(Math.random()*3); // 0=Absent, 1=Part-time, 2=Full-time
            int hoursWorked=0;
            switch (attendance) {
                case 1:
                    hoursWorked=4;
                    presentDays++;
                    break;
                case 2:
                    hoursWorked=8;
                    presentDays++;
                    break;
                default:
                    hoursWorked=0;
            }
            totalHours+=hoursWorked;
            totalWage+=hoursWorked*wagePerHour;
        }
        System.out.println("Present Days: "+presentDays);
        System.out.println("Company: "+companyName);
        System.out.println("Total Working Days: "+totalDays);
        System.out.println("Total Working Hours: "+totalHours);
        System.out.println("Totally monthly salary: "+totalWage);
    }
}

