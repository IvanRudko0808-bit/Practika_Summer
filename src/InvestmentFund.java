public class InvestmentFund {
    private double capital;
    private Portfolio portfolio;
    private MarketConditions market;
    private FundStatistics statistics;
    private double taxRate;
    private int currentMonth;

    public InvestmentFund(double initialCapital, double taxRate, int maxPortfolioItems) {
        this.capital = initialCapital;
        this.taxRate = taxRate;
        this.portfolio = new Portfolio(maxPortfolioItems);
        this.market = new MarketConditions();
        this.statistics = new FundStatistics();
        this.currentMonth = 0;
    }

    public double getCapital() {
        return capital;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public MarketConditions getMarket() {
        return market;
    }

    public FundStatistics getStatistics() {
        return statistics;
    }

    public int getCurrentMonth() {
        return currentMonth;
    }

    public void addAssetToPortfolio(Asset asset, double amount) {
        if (amount <= capital) {
            portfolio.addAsset(asset, amount);
            capital = capital - amount;
        }
    }

    public void processMonth() {
        currentMonth = currentMonth + 1;
        market.updateForNewMonth();

        double oldTotalWealth = capital + portfolio.getTotalValue();

        portfolio.updateAllAssets(market);

        double portfolioReturn = portfolio.calculateMonthlyReturn();
        double portfolioProfit = portfolio.getTotalValue() * portfolioReturn;

        double totalProfit = portfolioProfit;
        double taxAmount = totalProfit * taxRate;
        if (taxAmount < 0.0) {
            taxAmount = 0.0;
        }

        double netProfit = totalProfit - taxAmount;

        this.capital = this.capital + netProfit;

        double newTotalWealth = capital + portfolio.getTotalValue();
        statistics.recordMonth(currentMonth, totalProfit, taxAmount, netProfit, newTotalWealth);
    }

    public double getTotalWealth() {
        return capital + portfolio.getTotalValue();
    }

    public String getPortfolioSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Портфель (всего ");
        sb.append(portfolio.getItemCount());
        sb.append(" активов):\n");

        for (int i = 0; i < portfolio.getItemCount(); i = i + 1) {
            PortfolioItem item = portfolio.getItem(i);
            if (item != null) {
                Asset asset = item.getAsset();
                sb.append("  - ");
                sb.append(asset.getName());
                sb.append(" (");
                sb.append(asset.getAssetType());
                sb.append("): ");
                sb.append(String.format("%.2f", item.getCurrentValue()));
                sb.append(" руб. (");
                sb.append(String.format("%.1f", item.getCurrentWeight() * 100.0));
                sb.append("%)\n");
            }
        }
        return sb.toString();
    }
}