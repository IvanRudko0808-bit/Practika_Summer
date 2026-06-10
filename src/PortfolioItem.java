public class PortfolioItem {
    private Asset asset;
    private double investedAmount;
    private double currentWeight;

    public PortfolioItem(Asset asset, double investedAmount) {
        this.asset = asset;
        this.investedAmount = investedAmount;
        this.currentWeight = 0.0;
    }

    public Asset getAsset() {
        return asset;
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public double getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(double currentWeight) {
        this.currentWeight = currentWeight;
    }

    public void setInvestedAmount(double investedAmount) {
        this.investedAmount = investedAmount;
    }

    public double getCurrentValue() {
        return asset.getCurrentValue();
    }

    public void updateValueFromAsset() {
        this.investedAmount = asset.getCurrentValue();
    }
}