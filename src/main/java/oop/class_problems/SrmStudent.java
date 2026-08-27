import java.util.*;
class SrmStudent{
    String name,regNo;
    double attendance;
    SrmStudent(String name,String regNo,double attendance){
        this.name=name;
        this.regNo=regNo;
        this.attendance=attendance;
    }//end of constructor
    void addAttendanceUpdate(double newAttendance){
        attendance=newAttendance;
    }//end of addAttendanceUpdate
    boolean isEligible(){
        if(attendance>=75){
            return true;
        }else{
            return false;
        }
    }//end of isEligible
    static double classAverage(SrmStudent[] students){
        double total=0;
        for(int i=0;i<students.length;i++){
            total+=students[i].attendance;
        }
        return total/students.length;
    }//end of classAverage
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        SrmStudent[] students=new SrmStudent[5];
        for(int i=0;i<5;i++){
            System.out.println("Enter details for student "+(i+1));
            System.out.print("Name: ");
            String name=sc.nextLine();
            System.out.print("Registration Number: ");
            String regNo=sc.nextLine();
            System.out.print("Attendance: ");
            double attendance=sc.nextDouble();
            sc.nextLine(); // Consume the newline character
            students[i]=new SrmStudent(name,regNo,attendance);
        }
        for (int i = 0; i < students.length; i++) {
            System.out.println(
                students[i].name + " - " +
                students[i].attendance + "% - " +
                (students[i].isEligible() ? "Eligible" : "Detained")
            );
        }
        System.out.println("Class Average: " + SrmStudent.classAverage(students));
    }//end of main
}//end of class