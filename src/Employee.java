public class Employee {
    int dailyattendance;
    int wagePerHour= 20;
    int fullDayHour=8;
    int dailySalary=0;
    int partTimeHour=4;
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
        if(dailyattendance==1){
            dailySalary= wagePerHour*partTimeHour;
            System.out.println("Daily Salary for Part time Employee: "+dailySalary);
        }
        else if( dailyattendance==2){
            dailySalary= wagePerHour*fullDayHour;
            System.out.println("Daily Salary for Full time Employee: "+dailySalary);
        }
        else{
            System.out.println("No Pay");
        }
    }
}
