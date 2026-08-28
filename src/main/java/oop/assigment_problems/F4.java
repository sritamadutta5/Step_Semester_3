class LibraryMember{
    private String name;
    private String memberId;
    private int booksIssued;
    private static String libraryName = "Central Library";
    private static int memberCount = 0;
    LibraryMember(String name, int booksIssued){
        this.name=name;
        this.booksIssued=booksIssued;
        memberCount++;
        this.memberId="LM-"+String.format("%03d", memberCount);
    }
    void printMemberCard(){
        System.out.println(name +" | "+memberId);
    }
    static void printTotalMembers(){
        System.out.println("Total members: "+memberCount);
    }
}
public class F4{
    public static void main(String[] args){
        System.out.println("Broken version:");
        BrokenLibraryMember member1=
            new BrokenLibraryMember("Aditi", "LM-1001", 2);
        member1.printMemberCard();
        BrokenLibraryMember member2=
            new BrokenLibraryMember("Rohan", "LM-1002", 3);
        member2.printMemberCard();
        System.out.println(
            "(Aditi's data was overwritten - both members now show Rohan)"
        );
        System.out.println();
        System.out.println("Fixed version: same two members created");
        LibraryMember aditi=
            new LibraryMember("Aditi", 2);
        LibraryMember rohan=
            new LibraryMember("Rohan", 3);
        aditi.printMemberCard();
        rohan.printMemberCard();
        LibraryMember.printTotalMembers();
    }
}
class BrokenLibraryMember{
    static String name;
    static String memberId;
    static int booksIssued;
    BrokenLibraryMember(String name, String memberId, int booksIssued){
        BrokenLibraryMember.name = name;
        BrokenLibraryMember.memberId = memberId;
        BrokenLibraryMember.booksIssued = booksIssued;
    }
    void printMemberCard(){
        System.out.println(name);
    }
}