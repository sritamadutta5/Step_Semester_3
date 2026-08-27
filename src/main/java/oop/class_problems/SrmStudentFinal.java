class SrmStudentFinal{
    String name;
    String regNo;
    HostelFeeAccount feeAccount;
    HostelRoom room;
    static int totalStudents = 0;
    SrmStudentFinal(String name,
               String regNo,
               HostelFeeAccount feeAccount,
               HostelRoom room) {

        this.name = name;
        this.regNo = regNo;
        this.feeAccount = feeAccount;
        this.room = room;

        totalStudents++;
    }
    String fullStatus() {
        String roomNumber;
        if (room != null) {
            roomNumber = room.roomNo;
        } else {
            roomNumber = "unallotted";
        }
        return name +
               " | Due: Rs " +
               feeAccount.getDue() +
               " | Room: " +
               roomNumber;
    }
    public static void main(String[] args) {
        HostelRoom[] rooms = new HostelRoom[2];
        rooms[0] = new HostelRoom("C-214", 2, 0);
        rooms[1] = new HostelRoom("C-507", 2, 0);
        HostelFeeAccount fee1 =
            new HostelFeeAccount(
                "RA2311003011",
                200000,
                60000
            );
        HostelFeeAccount fee2 =
            new HostelFeeAccount(
                "RA2311003012",
                200000,
                20000
            );
        HostelFeeAccount fee3 =
            new HostelFeeAccount(
                "RA2311003013",
                200000,
                0
            );
        SrmStudentFinal ravi =
            new SrmStudentFinal(
                "Ravi",
                "RA2311003011",
                fee1,
                null
            );
        SrmStudentFinal anitha =
            new SrmStudentFinal(
                "Anitha",
                "RA2311003012",
                fee2,
                null
            );
        SrmStudentFinal karthik =
            new SrmStudentFinal(
                "Karthik",
                "RA2311003013",
                fee3,
                null
            );
        fee1.pay(0);
        fee2.pay(0);
        boolean result = fee3.pay(-5000);
        if (!result) {
            System.out.println("Negative payment rejected");
        }
        HostelRoom room1 =
            HostelRoom.findAvailableRoom(rooms);
        if (room1 != null) {
            room1.allot(ravi.name);
            ravi.room = room1;
        }
        HostelRoom room2 =
            HostelRoom.findAvailableRoom(rooms);
        if (room2 != null) {
            room2.allot(anitha.name);
            anitha.room = room2;
        }
        System.out.println(ravi.fullStatus());
        System.out.println(anitha.fullStatus());
        System.out.println(karthik.fullStatus());
        System.out.println(
            "Total students: " +
            SrmStudentFinal.totalStudents
        );
    }
}