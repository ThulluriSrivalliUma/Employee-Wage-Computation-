public class Employee {
    static int dailyattendance;
    static int wagePerHour= 20;
    static int fullDayHour=8;
    static int dailySalary=0;
    static int partTimeHour=4;
    static int maxHours=100;
    static int workingDayPerMonth=20;
    static int val = (int)(Math.random() * 3);
    public void calculateAttendance(){
        if(val==0){
            dailyattendance= 0;
            System.out.println("Absent");
        }
        else if (val==1){
            dailyattendance= 1;
            System.out.println("Part Time");

        } else{
            dailyattendance= 2;
            System.out.println("Present");
        }
    }
    public void dailyWage(){
        int hours= 0;
        switch (val) {
            case 1: // part-time
                hours= partTimeHour ;
                break;
            case 2: // full-time
                hours= fullDayHour;
                break;
            default:
                hours= 0;// absent
        }
        dailySalary= wagePerHour*hours;
        System.out.println("Daily Pay: "+dailySalary);
    }
    public static void calculateMonthlyWage() {
        int totalWage = 0;
        int totalHours = 0;
        int totalDays = 0;
        int presentDays = 0;
        while (totalHours < maxHours && totalDays < workingDayPerMonth) {
            totalDays++;
            int employeeAttendance = (int) (Math.random() * 2); // 0=absent, 1=present
            if (employeeAttendance==1) presentDays++;
            if(val==1 && employeeAttendance==1){
                totalWage= totalWage + dailySalary;
                totalHours += partTimeHour;
            }
            else if(val==2 && employeeAttendance==1){
                totalWage= totalWage + dailySalary;
                totalHours += fullDayHour;
            }
            else if(val==0 && employeeAttendance==1){ //if val is 0 it is considered as the full time employee was on leave when the initial single day attendance was checked(assumption
                totalWage= totalWage + (8*20);
                totalHours += fullDayHour;
            }
        }
        System.out.println("Present Days: "+presentDays);
        System.out.println("Totally monthly salary: "+totalWage);
    }
}

