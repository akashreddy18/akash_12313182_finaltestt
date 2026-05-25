import java.io.*;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Customer> customers = new HashMap<>();
    static ArrayList<Loan> loans = new ArrayList<>();
    static LinkedList<String> transactions = new LinkedList<>();
    static TreeMap<Integer, Double> loanReport = new TreeMap<>();

    static BankAccount bankAccount = new BankAccount();

    public static void main(String[] args) {
        loadCustomers();
        loadLoans();
        loadTransactions();

        int choice;

        do {
            System.out.println("\n===== FinNova Bank =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Create Loan");
            System.out.println("4. Calculate Simple Interest");
            System.out.println("5. Calculate Compound Interest");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. View Transactions");
            System.out.println("9. Generate Loan Report");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addCustomer();
                    case 2 -> viewCustomers();
                    case 3 -> createLoan();
                    case 4 -> calculateSI();
                    case 5 -> calculateCI();
                    case 6 -> depositMoney();
                    case 7 -> withdrawMoney();
                    case 8 -> viewTransactions();
                    case 9 -> generateLoanReport();
                    case 10 -> {
                        saveCustomers();
                        saveLoans();
                        System.out.println("Thank you for using FinNova Bank.");
                    }
                    default -> System.out.println("Invalid menu choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter numbers only.");
                sc.nextLine();
                choice = 0;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                choice = 0;
            } finally {
                System.out.println("Operation completed.");
            }

        } while (choice != 10);
    }

    static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (customers.containsKey(id)) {
            System.out.println("Duplicate customer ID not allowed.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Customer c = new Customer(id, name, phone, acc, balance, false, salary);
        customers.put(id, c);

        System.out.println("Customer added successfully.");
    }

    static void viewCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer c : customers.values()) {
            c.displayDetails();
        }
    }

    static void createLoan() throws InvalidLoanException {
        System.out.print("Enter Customer ID: ");
        int cid = sc.nextInt();

        Customer customer = customers.get(cid);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.print("Enter Loan ID: ");
        int loanId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Loan Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time in Years: ");
        double time = sc.nextDouble();

        double maxLoan = getEligibleLoan(customer.getSalary());

        if (principal > maxLoan) {
            throw new InvalidLoanException("Loan amount exceeds eligible limit. Max allowed: ₹" + maxLoan);
        }

        Loan loan = new Loan(loanId, type, cid, principal, rate, time);
        loans.add(loan);
        customer.setLoanTaken(true);

        System.out.println("Loan created successfully.");
    }

    static double getEligibleLoan(double salary) {
        if (salary < 25000) {
            return 200000;
        } else if (salary <= 50000) {
            return 500000;
        } else {
            return 1000000;
        }
    }

    static Loan findLoanById() {
        System.out.print("Enter Loan ID: ");
        int id = sc.nextInt();

        for (Loan l : loans) {
            if (l.getLoanId() == id) {
                return l;
            }
        }

        return null;
    }

    static void calculateSI() {
        Loan loan = findLoanById();

        if (loan == null) {
            System.out.println("Loan not found.");
            return;
        }

        System.out.println("Simple Interest = ₹" + loan.calculateSimpleInterest());
    }

    static void calculateCI() {
        Loan loan = findLoanById();

        if (loan == null) {
            System.out.println("Loan not found.");
            return;
        }

        System.out.println("Compound Interest = ₹" + loan.calculateCompoundInterest());
    }

    static void depositMoney() {
        try {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            Customer c = customers.get(id);

            if (c == null) {
                System.out.println("Customer not found.");
                return;
            }

            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();

            bankAccount.deposit(c, amount);

        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }

    static void withdrawMoney() {
        try {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            Customer c = customers.get(id);

            if (c == null) {
                System.out.println("Customer not found.");
                return;
            }

            System.out.print("Enter Withdraw Amount: ");
            double amount = sc.nextDouble();

            bankAccount.withdraw(c, amount);

        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewTransactions() {
        loadTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (String t : transactions) {
            System.out.println(t);
        }
    }

    static void generateLoanReport() {
        loanReport.clear();

        for (Loan l : loans) {
            loanReport.put(l.getLoanId(), l.calculateCompoundInterest());
        }

        if (loanReport.isEmpty()) {
            System.out.println("No loan report found.");
            return;
        }

        System.out.println("Sorted Loan Report:");
        for (Map.Entry<Integer, Double> entry : loanReport.entrySet()) {
            System.out.println("Loan ID: " + entry.getKey() +
                    ", Compound Interest: ₹" + entry.getValue());
        }
    }

    static void saveCustomers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("customers.txt"))) {
            for (Customer c : customers.values()) {
                pw.println(c.getPersonId() + "," +
                        c.getName() + "," +
                        c.getPhoneNumber() + "," +
                        c.getAccountNumber() + "," +
                        c.getBalance() + "," +
                        c.isLoanTaken() + "," +
                        c.getSalary());
            }
        } catch (IOException e) {
            System.out.println("Customer file saving error.");
        }
    }

    static void loadCustomers() {
        File file = new File("customers.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                Customer c = new Customer(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Double.parseDouble(data[4]),
                        Boolean.parseBoolean(data[5]),
                        Double.parseDouble(data[6])
                );

                customers.put(c.getPersonId(), c);
            }

        } catch (FileNotFoundException e) {
            System.out.println("customers.txt not found.");
        } catch (IOException e) {
            System.out.println("Customer file loading error.");
        }
    }

    static void saveLoans() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("loans.txt"))) {
            for (Loan l : loans) {
                pw.println(l.getLoanId() + "," +
                        l.getLoanType() + "," +
                        l.getCustomerId() + "," +
                        l.getPrincipalAmount() + "," +
                        l.getRateOfInterest() + "," +
                        l.getTimeInYears());
            }
        } catch (IOException e) {
            System.out.println("Loan file saving error.");
        }
    }

    static void loadLoans() {
        File file = new File("loans.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                Loan loan = new Loan(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        Double.parseDouble(data[5])
                );

                loans.add(loan);
            }

        } catch (IOException e) {
            System.out.println("Loan file loading error.");
        }
    }

    static void loadTransactions() {
        transactions.clear();

        File file = new File("transactions.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                transactions.add(line);
            }

        } catch (IOException e) {
            System.out.println("Transaction file loading error.");
        }
    }
}