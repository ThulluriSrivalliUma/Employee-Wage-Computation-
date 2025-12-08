public class Employee {
    int dailyattendance;
    int wagePerHour= 20;
    int fullDayHour=8;
    int dailySalary=0;
    public void calculateAttendance(){
        if(Math.random()<0.5){
            dailyattendance= 0;
            System.out.println("Absent");
        }
        else{
            dailyattendance= 1;
            System.out.println("Present");
        }
    }
    public void dailyWage(){
        if( dailyattendance==1){
            dailySalary= wagePerHour*fullDayHour;
            System.out.println("Daily Salary: "+dailySalary);
        }
        else{
            System.out.println("No Pay");
        }
    }
}
