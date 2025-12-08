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
        int hours= 0;
        switch (val) {
            case 1: // full-time
                hours= partTimeHour ;
                break;
            case 2: // part-time
                hours= fullDayHour;
                break;
            default:
                hours= 0;// absent
        }
        dailySalary= wagePerHour*hours;
        System.out.println("Daily Pay: "+dailySalary);
    }
}
