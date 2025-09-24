
class BankAccount {
    int accNo;
    double balance;

    BankAccount(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void displayAccountType() {
        System.out.println("Savings Account");
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class CheckingAccount extends BankAccount {
    double withdrawLimit;

    CheckingAccount(int accNo, double balance, double withdrawLimit) {
        super(accNo, balance);
        this.withdrawLimit = withdrawLimit;
    }

    void displayAccountType() {
        System.out.println("Checking Account");
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
        System.out.println("Withdraw Limit: " + withdrawLimit);
    }
}

class FixedDepositAccount extends BankAccount {
    int term; 

    FixedDepositAccount(int accNo, double balance, int term) {
        super(accNo, balance);
        this.term = term;
    }

    void displayAccountType() {
        System.out.println("Fixed Deposit Account");
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
        System.out.println("Term: " + term + " months");
    }
}

public class BankSystemDemo {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(101, 5000, 4.5);
        CheckingAccount ca = new CheckingAccount(102, 3000, 1000);
        FixedDepositAccount fda = new FixedDepositAccount(103, 10000, 12);

        sa.displayAccountType();
        System.out.println();
        ca.displayAccountType();
        System.out.println();
        fda.displayAccountType();
    }
}
