public class Simulator {
    private InvestmentFund fund;
    private int totalMonths;
    private int currentMonth;

    public Simulator(double initialCapital, double taxRate, int totalMonths) {
        this.fund = new InvestmentFund(initialCapital, taxRate, 20);
        this.totalMonths = totalMonths;
        this.currentMonth = 0;
        initializeDefaultPortfolio();
    }

    private void initializeDefaultPortfolio() {
        BankDeposit deposit = new BankDeposit("СберБанк Депозит", "DEP001", 100000.0, 0.12, 12);
        fund.addAssetToPortfolio(deposit, 100000.0);

        PreciousMetal gold = new PreciousMetal("Золото", "GOLD01", 50.0, 4500.0, "Золото");
        fund.addAssetToPortfolio(gold, 225000.0);

        GovernmentBond bond = new GovernmentBond("ОФЗ 26230", "BOND001", 150000.0, 0.095, 24);
        fund.addAssetToPortfolio(bond, 150000.0);

        Stock stock = new Stock("СберБанк", "STK001", "СберБанк", 500, 180.0, 0.08);
        fund.addAssetToPortfolio(stock, 90000.0);
    }

    public void runSimulation() {
        for (int month = 0; month < totalMonths; month = month + 1) {
            currentMonth = month;
            fund.processMonth();
        }
    }

    public InvestmentFund getFund() {
        return fund;
    }

    public int getTotalMonths() {
        return totalMonths;
    }

    public int getCurrentMonth() {
        return currentMonth;
    }
}