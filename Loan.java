public class Loan {
    private int loanId;
    private String loanType;
    private int customerId;
    private double principalAmount;
    private double rateOfInterest;
    private double timeInYears;

    public Loan(int loanId, String loanType, int customerId,
                double principalAmount, double rateOfInterest, double timeInYears) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.customerId = customerId;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    public double calculateSimpleInterest() {
        return (principalAmount * rateOfInterest * timeInYears) / 100;
    }

    public double calculateCompoundInterest() {
        return principalAmount * Math.pow((1 + rateOfInterest / 100), timeInYears) - principalAmount;
    }

    public int getLoanId() { return loanId; }
    public String getLoanType() { return loanType; }
    public int getCustomerId() { return customerId; }
    public double getPrincipalAmount() { return principalAmount; }
    public double getRateOfInterest() { return rateOfInterest; }
    public double getTimeInYears() { return timeInYears; }

    public void displayLoan() {
        System.out.println("Loan ID: " + loanId +
                ", Type: " + loanType +
                ", Customer ID: " + customerId +
                ", Amount: ₹" + principalAmount +
                ", Rate: " + rateOfInterest +
                "%, Time: " + timeInYears + " years");
    }
}