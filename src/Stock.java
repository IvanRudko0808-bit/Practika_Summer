public class Stock extends Asset {
    private int sharesCount;
    private double pricePerShare;
    private String companyName;
    private double dividendYield;

    public Stock(String name, String assetId, String companyName, int sharesCount, double pricePerShare, double dividendYield) {
        super(name, assetId, (double) sharesCount * pricePerShare, 0.4);
        this.companyName = companyName;
        this.sharesCount = sharesCount;
        this.pricePerShare = pricePerShare;
        this.dividendYield = dividendYield;
    }

    public int getSharesCount() {
        return sharesCount;
    }

    public double getPricePerShare() {
        return pricePerShare;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getDividendYield() {
        return dividendYield;
    }

    public void updatePricePerShare(MarketConditions market) {
        double trend = market.getStockMarketTrend();
        double volatility = this.riskLevel * 2.0;
        if (trend < 0.0) {
            volatility = volatility * (-trend);
        } else {
            volatility = volatility * trend;
        }
        double totalChange = trend + volatility;
        pricePerShare = pricePerShare * (1.0 + totalChange);
        if (pricePerShare < 0.01) {
            pricePerShare = 0.01;
        }
        this.currentValue = (double) sharesCount * pricePerShare;
    }

    public void updateMonthlyReturn(MarketConditions market) {
        double oldValue = this.currentValue;
        updatePricePerShare(market);
        double dividendIncome = this.currentValue * (dividendYield / 12.0);
        this.currentValue = this.currentValue + dividendIncome;

        if (oldValue > 0.0) {
            this.monthlyReturn = (this.currentValue - oldValue) / oldValue;
        } else {
            this.monthlyReturn = 0.0;
        }
    }

    public String getAssetType() {
        return "Акция (" + companyName + ")";
    }
}