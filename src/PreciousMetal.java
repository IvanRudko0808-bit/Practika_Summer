public class PreciousMetal extends Asset {
    private double weightGrams;
    private double pricePerGram;
    private String metalType;

    public PreciousMetal(String name, String assetId, double weightGrams, double pricePerGram, String metalType) {
        super(name, assetId, weightGrams * pricePerGram, 0.25);
        this.weightGrams = weightGrams;
        this.pricePerGram = pricePerGram;
        this.metalType = metalType;
    }

    public double getWeightGrams() {
        return weightGrams;
    }

    public double getPricePerGram() {
        return pricePerGram;
    }

    public String getMetalType() {
        return metalType;
    }

    public void updatePricePerGram(MarketConditions market) {
        double trend = market.getGoldPriceTrend();
        pricePerGram = pricePerGram * (1.0 + trend);
        if (pricePerGram < 0.01) {
            pricePerGram = 0.01;
        }
        this.currentValue = weightGrams * pricePerGram;
    }

    public void updateMonthlyReturn(MarketConditions market) {
        double oldValue = this.currentValue;
        updatePricePerGram(market);
        if (oldValue > 0.0) {
            this.monthlyReturn = (this.currentValue - oldValue) / oldValue;
        } else {
            this.monthlyReturn = 0.0;
        }
    }

    public String getAssetType() {
        return "Драгоценный металл (" + metalType + ")";
    }
}