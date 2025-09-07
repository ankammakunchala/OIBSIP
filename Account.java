public class Account {
    private String name;
    private long accountNum;
    private double balance;
    private int transactions = 0;
    private String transactionHistory = "";

    Account(String name1, long accountNum) {
        this.name = name1;
        this.accountNum = accountNum;
        this.balance = 5000; // default balance
    }

    public void withdraw(double amount) {
        try {
            if (amount <= balance) {
                balance -= amount;
                transactions++;
                System.out.println("## Withdraw Successfully Completed ##");
                String st = "Rs. " + amount + " Withdraw Successful\n";
                transactionHistory += st;
            } else {
                System.out.println("Account Balance Insufficient!! Please Check and re-try");
            }
        } catch (Exception e) {
            System.out.println("Error in withdraw: " + e);
        }
    }

    public void deposit(double deposit) {
        try {
            balance += deposit;
            transactions++;
            System.out.println("^^ Deposited Successfully ^^");
            String st = "Rs. " + deposit + " Deposited Successfully\n";
            transactionHistory += st;
        } catch (Exception e) {
            System.out.println("Error in deposit: " + e);
        }
    }

    public void transfer(long receiptnum, double amount) {
        try {
            if (amount <= balance) {
                balance -= amount;
                transactions++;
                System.out.println("@@ Transferred Successfully @@");
                String st = "Rs. " + amount + " transferred to " + receiptnum + " Successfully\n";
                transactionHistory += st;
            } else {
                System.out.println("Insufficient fund !!!!!");
            }
        } catch (Exception e) {
            System.out.println("Error in transfer: " + e);
        }
    }

    public void transactionHistory() {
        try {
            if (transactions == 0) {
                System.out.println("\nEmpty");
            } else {
                System.out.println("\n" + transactionHistory);
            }
        } catch (Exception e) {
            System.out.println("Error in transaction history: " + e);
        }
    }

    public void checkBalance() {
        System.out.println("Available Balance is: " + balance);
    }
}
