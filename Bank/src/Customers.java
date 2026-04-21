public class Customers {
    private String custName;
    private String custMobileNo;
    private double accountBalance;

    public Customers(String custName, String custMobileNo, double accountBalance) {
        this.custName = custName;
        this.custMobileNo = custMobileNo;
        this.accountBalance = accountBalance;
    }

    public String getCustName() {
        return custName;
    }

    public void deposit(double amount){
        accountBalance+=amount;
        System.out.println("Account credited...");
    }
    public void withdraw(double amount){
        if(amount <= accountBalance){
            accountBalance -= amount;
            System.out.println("Amount withdrawn :"+amount);
        }
        else{
            System.out.println("Insufficient Balance");
        }
    }
}
