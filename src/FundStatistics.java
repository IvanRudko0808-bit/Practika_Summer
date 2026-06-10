public class FundStatistics {
    private int[] months;
    private double[] profits;
    private double[] taxes;
    private double[] netProfits;
    private double[] totalWealth;
    private int recordsCount;
    private int maxRecords;

    public FundStatistics() {
        this.maxRecords = 60;
        this.months = new int[maxRecords];
        this.profits = new double[maxRecords];
        this.taxes = new double[maxRecords];
        this.netProfits = new double[maxRecords];
        this.totalWealth = new double[maxRecords];
        this.recordsCount = 0;
    }

    public void recordMonth(int month, double profit, double tax, double netProfit, double wealth) {
        if (recordsCount < maxRecords) {
            months[recordsCount] = month;
            profits[recordsCount] = profit;
            taxes[recordsCount] = tax;
            netProfits[recordsCount] = netProfit;
            totalWealth[recordsCount] = wealth;
            recordsCount = recordsCount + 1;
        }
    }

    public int getRecordsCount() {
        return recordsCount;
    }

    public int getMonth(int index) {
        if (index >= 0 && index < recordsCount) {
            return months[index];
        }
        return 0;
    }

    public double getProfit(int index) {
        if (index >= 0 && index < recordsCount) {
            return profits[index];
        }
        return 0.0;
    }

    public double getTax(int index) {
        if (index >= 0 && index < recordsCount) {
            return taxes[index];
        }
        return 0.0;
    }

    public double getNetProfit(int index) {
        if (index >= 0 && index < recordsCount) {
            return netProfits[index];
        }
        return 0.0;
    }

    public double getTotalWealth(int index) {
        if (index >= 0 && index < recordsCount) {
            return totalWealth[index];
        }
        return 0.0;
    }

    public double getFinalWealth() {
        if (recordsCount == 0) {
            return 0.0;
        }
        return totalWealth[recordsCount - 1];
    }

    public double getAverageMonthlyReturn() {
        if (recordsCount <= 1) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 1; i < recordsCount; i = i + 1) {
            if (totalWealth[i - 1] > 0.0) {
                double monthlyReturn = (totalWealth[i] - totalWealth[i - 1]) / totalWealth[i - 1];
                sum = sum + monthlyReturn;
            }
        }
        return sum / (double) (recordsCount - 1);
    }
}