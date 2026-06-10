public class GovernmentBond extends Asset {
    private double couponRate;
    private int termMonths;
    private int monthsRemaining;
    private double faceValue;

    public GovernmentBond(String name, String assetId, double faceValue, double couponRate, int termMonths) {
        super(name, assetId, faceValue, 0.15);
        this.faceValue = faceValue;
        this.couponRate = couponRate;
        this.termMonths = termMonths;
        this.monthsRemaining = termMonths;
        this.monthlyReturn = couponRate / 12.0;
    }

    public double getCouponRate() {
        return couponRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public int getMonthsRemaining() {
        return monthsRemaining;
    }

    public double getFaceValue() {
        return faceValue;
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
        double adjustedRate = couponRate * rateAdjustment;
        if (adjustedRate < 0.0) {
            adjustedRate = 0.0;
        }
        this.monthlyReturn = adjustedRate / 12.0;
    }

    public String getAssetType() {
        return "Государственная облигация";
    }
}