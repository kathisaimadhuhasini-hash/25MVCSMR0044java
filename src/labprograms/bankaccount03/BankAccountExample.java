package labprograms.bankaccount03;

class BankAccount {
    private double balance;
    //setter method

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;

        } else {
            System.out.println("Negative balance not allowed");
        }
    }

    //setter method
    public double getBalance() {
        return balance;
    }

}

public class BankAccountExample {
    static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        //setting valid balance
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getBalance());
        //trying to set negative balance
        b1.setBalance(-2000);
        //balance should remain unchanged
        System.out.println("Balance:" + b1.getBalance());


        //direct access is not allowed
        //b1.balnce =-5000 //compilation Error

    }
}

