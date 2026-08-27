class FeeAccount{
    private String regNo;
    private double totalFee,amountPaid;
    FeeAccount(String regNo,double totalFee,double amountPaid){
        this.regNo=regNo;
        this.totalFee=totalFee;
        this.amountPaid=amountPaid;
    }
    boolean pay(double amount){
        if(amount>0){
            return true;
        }else{
            return false;
        }
    }//end of pay method
    double getDue(){
        return totalFee-amountPaid;
    }//end of getDue method
}//end of FeeAccount class
class HostelFeeAccount extends FeeAccount{
    HostelFeeAccount(String regNo,double totalFee,double amountPaid){
        super(regNo,totalFee,amountPaid);
    }
    void payInTwoInstallments(double amount){
        pay(amount/2);
        pay(amount/2);
    }
}//end of HostelFeeAccount class
class ScholarshipFeeAccount extends FeeAccount{
    private double scholarship;
    ScholarshipFeeAccount(String regNo,double totalFee,double amountPaid,double scholarship){
        super(regNo,totalFee,amountPaid);
        this.scholarship=scholarship;
    }
    double effectiveDue(){
        double amountDue=getDue();
        double amountToPay;
        amountToPay=amountDue-(amountDue*scholarship/100);
        return amountToPay;
    }
}//end of ScholarshipFeeAccount class
class FeeAccountMain{
    public static void main(String args[]){
         FeeAccount plain = new FeeAccount("101", 150000, 100000);
        HostelFeeAccount hostel =
            new HostelFeeAccount("102", 200000, 60000);
        ScholarshipFeeAccount scholarship =
            new ScholarshipFeeAccount("103", 180000, 0, 20);
        // Applying payments
        plain.pay(50000);
        hostel.payInTwoInstallments(40000);
        scholarship.pay(0);   // rejected because payment is not positive
        // Printing dues
        System.out.println("Plain account due: Rs " + plain.getDue());
        System.out.println("Hostel account due: Rs " + hostel.getDue());
        System.out.println("Scholarship account effective due: Rs "+ scholarship.effectiveDue());
}
}