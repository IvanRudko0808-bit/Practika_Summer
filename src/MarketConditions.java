import java.util.Random;

public class MarketConditions {
    private double stockMarketTrend;
    private double goldPriceTrend;
    private double interestRateTrend;
    private Random random;

    public MarketConditions() {
        this.random = new Random();
        this.stockMarketTrend = 0.0;
        this.goldPriceTrend = 0.0;
        this.interestRateTrend = 0.0;
    }

    public void updateForNewMonth() {
        int stockChange = random.nextInt(21) - 10;
        this.stockMarketTrend = (double) stockChange / 100.0;

        int goldChange = random.nextInt(15) - 5;
        this.goldPriceTrend = (double) goldChange / 100.0;

        int rateChange = random.nextInt(11) - 5;
        this.interestRateTrend = (double) rateChange / 100.0;
    }

    public double getStockMarketTrend() {
        return stockMarketTrend;
    }

    public double getGoldPriceTrend() {
        return goldPriceTrend;
    }

    public double getInterestRateTrend() {
        return interestRateTrend;
    }
}