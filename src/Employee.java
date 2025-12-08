public class Employee {
    int dailyattendance;
    int wagePerHour= 20;
    int fullDayHour=8;
    int dailySalary=0;
    int partTimeHour=4;
    int workingDayPerMonth=20;
    int val = (int)(Math.random() * 3);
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
    public void calculateMonthlyWage() {
        int totalWage=0;
        int numberOfDays = (int)(Math.random() * 20); //number of days present in a month
        System.out.println("No of days the employee is present in a month: "+numberOfDays);
        if (val==0){
            totalWage= numberOfDays *8*20;  //if val is 0 it is considered as the full time employee was on leave when the initial single day attendance was checked(assumption)
        }
        else {
            totalWage = numberOfDays * dailySalary;
        }
        System.out.println("Totally monthly salary: "+totalWage);
    }
}
