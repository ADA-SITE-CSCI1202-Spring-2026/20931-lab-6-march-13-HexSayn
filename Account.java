
public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    
    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
    public int getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + ". new balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new InvalidAmountException("Insufficient balance attempted to withdraw: $" + 
                                           amount + ", but current balance is: $" + balance);
        }
        
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive. attempted: $" + amount);
        }
        
        balance -= amount;
        System.out.println("Withdrawn: $" + amount + ". New balance: $" + balance);
    }
    
    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber + 
               ", accountHolderName=" + accountHolderName + 
               ", balance=$" + balance + "]";
    }
}

class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
    
    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}

class Main {
    public static void main(String[] args) {
        Account account1 = new Account(1001, "John Doe", 500.0);
        System.out.println("account created: " + account1);

        account1.deposit(200.0);
        account1.deposit(-50.0);
        
        try {
            account1.withdraw(100.0);
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            account1.withdraw(1000.0);
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            account1.withdraw(-50.0);
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("\naccount status: " + account1);
    }
}