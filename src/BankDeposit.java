public class BankDeposit extends Asset {
    private double annualInterestRate;
    private int termMonths;
    private int monthsRemaining;

    public BankDeposit(String name, String assetId, double investedAmount, double annualInterestRate, int termMonths) {
        super(name, assetId, investedAmount, 0.1);
        this.annualInterestRate = annualInterestRate;
        this.termMonths = termMonths;
        this.monthsRemaining = termMonths;
        this.monthlyReturn = annualInterestRate / 12.0;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public int getMonthsRemaining() {
        return monthsRemaining;
    }

    public void decreaseRemainingMonth() {
        if (monthsRemaining > 0) {
            monthsRemaining = monthsRemaining - 1;
        }
    }

    public boolean isActive() {
        return monthsRemaining > 0;
    }

    public void updateMonthlyReturn(MarketConditions market) {
        if (monthsRemaining <= 0) {
            this.monthlyReturn = 0.0;
            return;
        }
        double rateAdjustment = 1.0 + market.getInterestRateTrend();
        double adjustedRate = annualInterestRate * rateAdjustment;
        if (adjustedRate < 0.0) {
            adjustedRate = 0.0;
        }
        this.monthlyReturn = adjustedRate / 12.0;
    }

    public String getAssetType() {
        return "Банковский депозит";
    }
}