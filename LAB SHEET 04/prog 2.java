2. SavingsAccount (Subclass of Account) – Adds Interest Rate

class Account {
    protected double balance;

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient funds!");
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends Account {
    private double interestRate;

    SavingsAccount(double rate) {
        this.interestRate = rate;
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(5.0);
        sa.deposit(10000);
        sa.addInterest();
        System.out.println("Balance after interest: " + sa.getBalance());
    }
}
