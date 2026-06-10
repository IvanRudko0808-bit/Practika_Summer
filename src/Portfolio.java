public class Portfolio {
    private PortfolioItem[] items;
    private int itemCount;
    private int capacity;
    private double totalValue;

    public Portfolio(int maxItems) {
        this.capacity = maxItems;
        this.items = new PortfolioItem[maxItems];
        this.itemCount = 0;
        this.totalValue = 0.0;
    }

    public void addAsset(Asset asset, double amount) {
        if (itemCount < capacity) {
            PortfolioItem newItem = new PortfolioItem(asset, amount);
            items[itemCount] = newItem;
            itemCount = itemCount + 1;
            recalculateTotalValue();
        }
    }

    public void removeAsset(int index) {
        if (index >= 0 && index < itemCount) {
            for (int i = index; i < itemCount - 1; i = i + 1) {
                items[i] = items[i + 1];
            }
            items[itemCount - 1] = null;
            itemCount = itemCount - 1;
            recalculateTotalValue();
        }
    }

    public PortfolioItem getItem(int index) {
        if (index >= 0 && index < itemCount) {
            return items[index];
        }
        return null;
    }

    public int getItemCount() {
        return itemCount;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void recalculateTotalValue() {
        totalValue = 0.0;
        for (int i = 0; i < itemCount; i = i + 1) {
            if (items[i] != null) {
                totalValue = totalValue + items[i].getCurrentValue();
            }
        }
    }

    public void updateAllAssets(MarketConditions market) {
        for (int i = 0; i < itemCount; i = i + 1) {
            if (items[i] != null) {
                Asset asset = items[i].getAsset();
                asset.updateMonthlyReturn(market);
                items[i].updateValueFromAsset();
            }
        }
        recalculateTotalValue();
        updateWeights();
    }

    private void updateWeights() {
        if (totalValue <= 0.0) {
            return;
        }
        for (int i = 0; i < itemCount; i = i + 1) {
            if (items[i] != null) {
                double weight = items[i].getCurrentValue() / totalValue;
                items[i].setCurrentWeight(weight);
            }
        }
    }

    public double calculateMonthlyReturn() {
        if (itemCount == 0) {
            return 0.0;
        }
        double weightedReturn = 0.0;
        for (int i = 0; i < itemCount; i = i + 1) {
            if (items[i] != null) {
                double assetReturn = items[i].getAsset().getMonthlyReturn();
                double weight = items[i].getCurrentWeight();
                weightedReturn = weightedReturn + (assetReturn * weight);
            }
        }
        return weightedReturn;
    }
}