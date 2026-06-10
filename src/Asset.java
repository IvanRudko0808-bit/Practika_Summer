import java.util.Random;

public abstract class Asset {
    protected String name;
    protected String assetId;
    protected double currentValue;
    protected double riskLevel;
    protected double monthlyReturn;

    public Asset(String name, String assetId, double initialValue, double riskLevel) {
        this.name = name;
        this.assetId = assetId;
        this.currentValue = initialValue;
        this.riskLevel = riskLevel;
        this.monthlyReturn = 0.0;
    }

    public String getName() {
        return name;
    }

    public String getAssetId() {
        return assetId;
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public double getRiskLevel() {
        return riskLevel;
    }

    public double getMonthlyReturn() {
        return monthlyReturn;
    }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
    }

    protected void setMonthlyReturn(double monthlyReturn) {
        this.monthlyReturn = monthlyReturn;
    }

    public abstract void updateMonthlyReturn(MarketConditions market);
    public abstract String getAssetType();
}