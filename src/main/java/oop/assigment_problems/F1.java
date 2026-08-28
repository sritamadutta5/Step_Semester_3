import java.util.*;
class BookIssue{
    private String title;
    private String borrowerName;
    private int daysOverdue;
    BookIssue(String title, String borrowerName, int daysOverdue){
        this.title = title;
        this.borrowerName=borrowerName;
        this.daysOverdue=daysOverdue;
    }
    double fineAmount(){
        if(daysOverdue>0){
            return daysOverdue*5;
        }else{
            return 0;
        }
    }
    boolean isSeverelyOverdue(){
        return daysOverdue>14;
    }
    static double totalFineCollected(BookIssue[] issues){
        double total=0;
        for (int i=0;i<issues.length;i++) {
            total=total+issues[i].fineAmount();
        }
        return total;
    }
    String getTitle(){
        return title;
    }
    int getDaysOverdue(){
        return daysOverdue;
    }
}
public class F1{
    public static void main(String[] args) {
        BookIssue[] books = new BookIssue[5];
        books[0] = new BookIssue("Clean Code", "Rahul", 18);
        books[1] = new BookIssue("Effective Java", "Ananya", 5);
        books[2] = new BookIssue("Refactoring", "Riya", 0);
        books[3] = new BookIssue("DSA Handbook", "Arjun", 21);
        books[4] = new BookIssue("Design Patterns", "Sneha", 9);
        // Print status of each book
        for (int i=0;i<books.length;i++){
            System.out.print(
                books[i].getTitle() + " - " +
                books[i].getDaysOverdue() + " days - "
            );
            if (books[i].isSeverelyOverdue()) {
                System.out.println("Severely overdue");
            } else {
                System.out.println("OK");
            }
        }
        double total = BookIssue.totalFineCollected(books);
        System.out.println("Total fine collected: Rs " + total);
    }
}