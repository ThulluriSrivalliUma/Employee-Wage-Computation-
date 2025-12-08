public class Employee {
    int dailyattendance;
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
}
