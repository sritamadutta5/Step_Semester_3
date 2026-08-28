class Employee{
    private int empId;
    private String empName;
    private double salary;
    Employee(int empId,String empName,double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
    double getSalary(){
        return salary;
    }
    String getEmpName(){
        return empName;
    }
}
class ManagerEmployee extends Employee{
    private double teamBonus;
    ManagerEmployee(int empId,String empName,double salary,double teamBonus){
        super(empId,empName,salary);
        this.teamBonus=teamBonus;
    }
    double effectiveSalary(){
        return getSalary()+teamBonus;
    }
}
class InternEmployee extends Employee{
    private double stipendCap;
    InternEmployee(int empId,String empName,double salary,double stipendCap) {
        super(empId, empName, salary);
        this.stipendCap = stipendCap;
    }
    double effectiveSalary(){
        return Math.min(getSalary(), stipendCap);
    }
}
class ParkingSlot{
    private String slotNo;
    private int capacity;
    private int occupiedCount;
    ParkingSlot(String slotNo,int capacity,int occupiedCount){
        this.slotNo = slotNo;
        this.capacity = capacity;
        this.occupiedCount = occupiedCount;
    }
    void allot(String vehicleNo){
        if (occupiedCount<capacity){
            occupiedCount++;
        }
    }
    String getSlotNo(){
        return slotNo;
    }
    static ParkingSlot findAvailableSlot(ParkingSlot[]slots){
        if (slots==null){
            return null;
        }
        for (int i=0;i<slots.length;i++){
            if (slots[i]!=null&&
                slots[i].occupiedCount<slots[i].capacity) {
                return slots[i];
            }
        }
        return null;
    }
    static void safeAllot(ParkingSlot[] slots,String vehicleNo){
        ParkingSlot availableSlot =
            findAvailableSlot(slots);
        if(availableSlot!=null){
            availableSlot.allot(vehicleNo);
        }else{
            System.out.println(
                "No slots available for "+vehicleNo
            );
        }
    }
}
class CompanyEmployeeRecord{
    private String name;
    private String empId;
    private Employee employee;
    private ParkingSlot slot;
    private static int totalRecords = 0;
    CompanyEmployeeRecord(String name,String empId,Employee employee,ParkingSlot slot){
        this.name = name;
        this.empId = empId;
        this.employee = employee;
        this.slot = slot;
        totalRecords++;
    }
    String fullProfile(){
        double effectivePay;
        if(employee instanceof ManagerEmployee){
            ManagerEmployee manager=
                (ManagerEmployee)employee;
            effectivePay=manager.effectiveSalary();
        }else if(employee instanceof InternEmployee){
            InternEmployee intern=
                (InternEmployee) employee;
            effectivePay=intern.effectiveSalary();
        }else{
            effectivePay=employee.getSalary();
        }
        String slotInfo;
        if(slot!=null){
            slotInfo=slot.getSlotNo();
        }else{
            slotInfo="no parking assigned";
        }
        return name
            + " | Pay: Rs "
            + effectivePay
            + " | Slot: "
            + slotInfo;
    }
    static void totalRecords(){
        System.out.println("Total records: "+totalRecords);
    }
}
public class F5{
    public static void main(String[] args){
        ParkingSlot[] slots={
            new ParkingSlot("A1", 1, 0),
            new ParkingSlot("A2", 1, 0)
        };
        ManagerEmployee divya=
            new ManagerEmployee(
                101,
                "Divya",
                70000,
                8000
            );
        Employee karan=
            new Employee(
                102,
                "Karan",
                40000
            );
        InternEmployee meera=
            new InternEmployee(
                103,
                "Meera",
                12000,
                10000
            );
        ParkingSlot.safeAllot(slots, "Divya");
        ParkingSlot.safeAllot(slots, "Karan");
        CompanyEmployeeRecord record1=
            new CompanyEmployeeRecord(
                "Divya",
                "E101",
                divya,
                slots[0]
            );
        CompanyEmployeeRecord record2=
            new CompanyEmployeeRecord(
                "Karan",
                "E102",
                karan,
                slots[1]
            );
        CompanyEmployeeRecord record3=
            new CompanyEmployeeRecord(
                "Meera",
                "E103",
                meera,
                null
            );
        System.out.println(record1.fullProfile());
        System.out.println(record2.fullProfile());
        System.out.println(record3.fullProfile());
        CompanyEmployeeRecord.totalRecords();
    }
}