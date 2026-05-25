import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class BankAccount {

    public void deposit(Customer customer, double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative or zero.");
        }

        customer.setBalance(customer.getBalance() + amount);
        saveTransaction("Deposited ₹" + amount + " to Account " + customer.getAccountNumber());
        System.out.println("Deposit successful.");
    }

    public void withdraw(Customer customer, double amount)
            throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative or zero.");
        }

        if (amount > customer.getBalance()) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        customer.setBalance(customer.getBalance() - amount);
        saveTransaction("Withdrawn ₹" + amount + " from Account " + customer.getAccountNumber());
        System.out.println("Withdraw successful.");
    }

    private void saveTransaction(String message) {
        try (FileWriter fw = new FileWriter("transactions.txt", true)) {
            fw.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            System.out.println("Transaction file error.");
        }
    }
}