public class Customer extends Person {
    private int accountNumber;
    private double balance;
    private boolean loanTaken;
    private double salary;

    public Customer(int personId, String name, String phoneNumber,
                    int accountNumber, double balance, boolean loanTaken, double salary) {
        super(personId, name, phoneNumber);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.loanTaken = loanTaken;
        this.salary = salary;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + personId +
                ", Name: " + name +
                ", Phone: " + phoneNumber +
                ", Account: " + accountNumber +
                ", Balance: ₹" + balance +
                ", Loan Taken: " + loanTaken +
                ", Salary: ₹" + salary);
    }

    public int getPersonId() { return personId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public boolean isLoanTaken() { return loanTaken; }
    public double getSalary() { return salary; }

    public void setBalance(double balance) { this.balance = balance; }
    public void setLoanTaken(boolean loanTaken) { this.loanTaken = loanTaken; }
}