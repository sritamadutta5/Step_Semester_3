class SrmStudent1{
    String name;
    String regNo;
    int attendance;
    static String university = "SRM University";
    static int admissionCount = 0;
    SrmStudent1(String name, String regNo, int attendance){
        this.name = name;
        this.regNo = regNo;
        this.attendance = attendance;
        admissionCount++;
    }
    void printIdCard(){
        System.out.println(name + " | " + regNo);
    }
    static void printTotalAdmissions(){
        System.out.println("Students admitted so far: " + admissionCount);
    }
    public static void main(String[] args){
        System.out.println("Fixed version:");
        SrmStudent1 student1 =
            new SrmStudent1("Ravi", "RA2311003011", 90);
        SrmStudent1 student2 =
            new SrmStudent1("Meera", "RA2311003012", 85);
        student1.printIdCard();
        student2.printIdCard();
        SrmStudent1.printTotalAdmissions();
    }
}