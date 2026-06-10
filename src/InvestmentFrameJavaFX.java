import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class InvestmentFrameJavaFX {

    private TableView<PortfolioItemRow> portfolioTable;
    private TableView<MonthlyStatsRow> statsTable;
    private LineChart<Number, Number> wealthChart;
    private Simulator simulator;
    private InvestmentFund fund;
    private Stage stage;
    private Label totalWealthLabel;
    private Label totalProfitLabel;
    private Label avgReturnLabel;

    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("💰 Инвестиционный фонд - Система управления портфелем");
        stage.setWidth(1100);
        stage.setHeight(800);

        TabPane tabPane = new TabPane();
        tabPane.setStyle("-fx-background-color: #f0f4f8; -fx-tab-min-height: 40px; -fx-tab-max-height: 40px;");

        Tab resultsTab = new Tab("📊 Результаты");
        resultsTab.setClosable(false);
        resultsTab.setContent(createResultsPanel());

        Tab chartTab = new Tab("📈 График динамики");
        chartTab.setClosable(false);
        chartTab.setContent(createChartPanel());

        Tab infoTab = new Tab("ℹ️ Информация");
        infoTab.setClosable(false);
        infoTab.setContent(createInfoPanel());

        tabPane.getTabs().addAll(resultsTab, chartTab, infoTab);

        Scene scene = new Scene(tabPane);
        stage.setScene(scene);
        stage.show();
    }

    private BorderPane createResultsPanel() {
        BorderPane panel = new BorderPane();
        panel.setStyle("-fx-background-color: linear-gradient(to bottom, #f0f4f8, #e2e8f0); -fx-padding: 20;");

        VBox topBox = new VBox(15);
        topBox.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("📈 ИНВЕСТИЦИОННЫЙ ФОНД - РЕЗУЛЬТАТЫ СИМУЛЯЦИИ");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titleLabel.setStyle("-fx-text-fill: #1a365d;");

        HBox statsCards = new HBox(20);
        statsCards.setAlignment(Pos.CENTER);
        statsCards.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-radius: 15; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        totalWealthLabel = createCard("💰 ОБЩЕЕ БОГАТСТВО", "0 ₽", "#2d6a4f");
        totalProfitLabel = createCard("📈 АБСОЛЮТНЫЙ ПРИРОСТ", "0 ₽", "#1a365d");
        avgReturnLabel = createCard("📊 СРЕДНЯЯ ДОХОДНОСТЬ", "0%", "#0d9488");

        statsCards.getChildren().addAll(totalWealthLabel, totalProfitLabel, avgReturnLabel);

        topBox.getChildren().addAll(titleLabel, statsCards);

        TabPane innerTabs = new TabPane();
        innerTabs.setStyle("-fx-background-color: transparent;");

        Tab portfolioTab = new Tab("📋 СОСТАВ ПОРТФЕЛЯ");
        portfolioTab.setClosable(false);
        portfolioTab.setContent(createPortfolioTable());

        Tab monthlyTab = new Tab("📅 ПОМЕСЯЧНАЯ ДИНАМИКА");
        monthlyTab.setClosable(false);
        monthlyTab.setContent(createMonthlyStatsTable());

        innerTabs.getTabs().addAll(portfolioTab, monthlyTab);

        Button startButton = new Button("▶ ЗАПУСТИТЬ СИМУЛЯЦИ Ю (24 месяца)");
        startButton.setStyle("-fx-background-color: linear-gradient(to right, #0078d7, #00a2e8); -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-background-radius: 25; -fx-padding: 12 25; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);");
        startButton.setPrefHeight(45);
        startButton.setPrefWidth(350);

        startButton.setOnMouseEntered(e -> startButton.setStyle("-fx-background-color: linear-gradient(to right, #005a9e, #0078d7); -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-background-radius: 25; -fx-padding: 12 25; -fx-cursor: hand;"));
        startButton.setOnMouseExited(e -> startButton.setStyle("-fx-background-color: linear-gradient(to right, #0078d7, #00a2e8); -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-background-radius: 25; -fx-padding: 12 25; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);"));

        startButton.setOnAction(e -> {
            startButton.setDisable(true);
            startButton.setText("⏳ СИМУЛЯЦИЯ ЗАПУЩЕНА...");

            runSimulation();
            updateTables();
            updateChart();
            updateCards();

            startButton.setText("▶ ЗАПУСТИТЬ СИМУЛЯЦИЮ (24 месяца)");
            startButton.setDisable(false);
        });

        VBox buttonBox = new VBox(startButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));

        panel.setTop(topBox);
        panel.setCenter(innerTabs);
        panel.setBottom(buttonBox);

        return panel;
    }

    private Label createCard(String title, String value, String color) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white; -fx-padding: 15 25; -fx-border-radius: 15; -fx-background-radius: 15;");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        titleLabel.setStyle("-fx-text-fill: #64748b;");

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        valueLabel.setStyle("-fx-text-fill: " + color + ";");

        card.getChildren().addAll(titleLabel, valueLabel);

        Label result = new Label(title);
        result.setUserData(valueLabel);
        return result;
    }

    private TableView<PortfolioItemRow> createPortfolioTable() {
        portfolioTable = new TableView<>();
        portfolioTable.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 10; -fx-background-radius: 10;");

        TableColumn<PortfolioItemRow, String> nameCol = new TableColumn<>("Актив");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(200);
        nameCol.setStyle("-fx-font-weight: bold;");

        TableColumn<PortfolioItemRow, String> typeCol = new TableColumn<>("Тип");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(200);

        TableColumn<PortfolioItemRow, Double> valueCol = new TableColumn<>("Стоимость (₽)");
        valueCol.setCellValueFactory(new PropertyValueFactory<>("value"));
        valueCol.setPrefWidth(150);
        valueCol.setStyle("-fx-alignment: CENTER-RIGHT;");

        TableColumn<PortfolioItemRow, Double> weightCol = new TableColumn<>("Доля (%)");
        weightCol.setCellValueFactory(new PropertyValueFactory<>("weight"));
        weightCol.setPrefWidth(120);
        weightCol.setStyle("-fx-alignment: CENTER-RIGHT;");

        portfolioTable.getColumns().addAll(nameCol, typeCol, valueCol, weightCol);
        portfolioTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        return portfolioTable;
    }

    private TableView<MonthlyStatsRow> createMonthlyStatsTable() {
        statsTable = new TableView<>();
        statsTable.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 10; -fx-background-radius: 10;");

        TableColumn<MonthlyStatsRow, Integer> monthCol = new TableColumn<>("Месяц");
        monthCol.setCellValueFactory(new PropertyValueFactory<>("month"));
        monthCol.setPrefWidth(80);
        monthCol.setStyle("-fx-font-weight: bold; -fx-alignment: CENTER;");

        TableColumn<MonthlyStatsRow, Double> wealthCol = new TableColumn<>("Богатство (₽)");
        wealthCol.setCellValueFactory(new PropertyValueFactory<>("wealth"));
        wealthCol.setPrefWidth(180);
        wealthCol.setStyle("-fx-alignment: CENTER-RIGHT;");

        TableColumn<MonthlyStatsRow, Double> profitCol = new TableColumn<>("Прибыль (₽)");
        profitCol.setCellValueFactory(new PropertyValueFactory<>("profit"));
        profitCol.setPrefWidth(150);
        profitCol.setStyle("-fx-alignment: CENTER-RIGHT;");

        TableColumn<MonthlyStatsRow, Double> changeCol = new TableColumn<>("Изменение (%)");
        changeCol.setCellValueFactory(new PropertyValueFactory<>("changePercent"));
        changeCol.setPrefWidth(130);
        changeCol.setStyle("-fx-alignment: CENTER-RIGHT;");

        statsTable.getColumns().addAll(monthCol, wealthCol, profitCol, changeCol);
        statsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        return statsTable;
    }

    private BorderPane createChartPanel() {
        BorderPane panel = new BorderPane();
        panel.setStyle("-fx-background-color: #f0f4f8; -fx-padding: 20;");

        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Месяц");
        yAxis.setLabel("Богатство (руб.)");
        xAxis.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px;");
        yAxis.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px;");

        wealthChart = new LineChart<>(xAxis, yAxis);
        wealthChart.setTitle("📈 Динамика роста богатства фонда");
        wealthChart.setCreateSymbols(true);
        wealthChart.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 15; -fx-background-radius: 15; -fx-padding: 15;");
        wealthChart.lookup(".chart-title").setStyle("-fx-text-fill: #1e293b; -fx-font-size: 16px; -fx-font-weight: bold;");
        wealthChart.lookup(".chart-plot-background").setStyle("-fx-background-color: white;");

        panel.setCenter(wealthChart);

        Label infoLabel = new Label("💡 Нажмите «Запустить симуляцию» на вкладке «Результаты» для построения графика");
        infoLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        infoLabel.setStyle("-fx-text-fill: #64748b; -fx-padding: 10;");
        infoLabel.setAlignment(javafx.geometry.Pos.CENTER);
        panel.setTop(infoLabel);

        return panel;
    }

    private GridPane createInfoPanel() {
        GridPane panel = new GridPane();
        panel.setStyle("-fx-padding: 30; -fx-hgap: 25; -fx-vgap: 20; -fx-background-color: linear-gradient(to bottom, #f0f4f8, #e2e8f0);");

        Label titleLabel = new Label("ℹ️ ИНВЕСТИЦИОННЫЙ ФОНД - ИНФОРМАЦИЯ О СИСТЕМЕ");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setStyle("-fx-text-fill: #1a365d;");

        VBox infoBox = new VBox(12);
        infoBox.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-border-radius: 15; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        String[] infoTexts = {
                "• Симуляция работы инвестиционного фонда на 24 месяца",
                "• Налог на прибыль: 17%",
                "• Начальный капитал: 565 000 ₽",
                "• Портфель: депозит, золото, облигации, акции",
                "• Рыночные тренды меняются случайно каждый месяц",
                "• Доходность пересчитывается с учётом дивидендов и роста цен",
                " ",
                "ТИПЫ АКТИВОВ:",
                "  - Банковский депозит: фиксированная ставка 12% годовых",
                "  - Драгоценные металлы: цена зависит от рыночного тренда",
                "  - Государственные облигации: купон 9.5% годовых",
                "  - Акции: цена зависит от тренда + волатильности, есть дивиденды 8%"
        };

        for (String text : infoTexts) {
            Label label = new Label(text);
            label.setFont(Font.font("Arial", 13));
            label.setStyle("-fx-text-fill: #334155;");
            infoBox.getChildren().add(label);
        }

        panel.add(titleLabel, 0, 0);
        panel.add(infoBox, 0, 1);

        return panel;
    }

    private void runSimulation() {
        simulator = new Simulator(565000.0, 0.17, 24);
        simulator.runSimulation();
        fund = simulator.getFund();
    }

    private void updateTables() {
        portfolioTable.getItems().clear();

        for (int i = 0; i < fund.getPortfolio().getItemCount(); i = i + 1) {
            PortfolioItem item = fund.getPortfolio().getItem(i);
            if (item != null) {
                Asset asset = item.getAsset();
                portfolioTable.getItems().add(new PortfolioItemRow(
                        asset.getName(),
                        asset.getAssetType(),
                        item.getCurrentValue(),
                        item.getCurrentWeight() * 100.0
                ));
            }
        }

        statsTable.getItems().clear();
        FundStatistics stats = fund.getStatistics();

        for (int i = 0; i < stats.getRecordsCount(); i = i + 1) {
            int month = stats.getMonth(i);
            double wealth = stats.getTotalWealth(i);
            double profit = stats.getNetProfit(i);
            double changePercent = 0.0;

            if (i > 0) {
                double prevWealth = stats.getTotalWealth(i - 1);
                changePercent = (wealth - prevWealth) / prevWealth * 100.0;
            }

            statsTable.getItems().add(new MonthlyStatsRow(month, wealth, profit, changePercent));
        }
    }

    private void updateCards() {
        FundStatistics stats = fund.getStatistics();
        double finalWealth = stats.getFinalWealth();
        double absoluteGrowth = finalWealth - 565000.0;
        double avgReturn = stats.getAverageMonthlyReturn() * 100.0;

        totalWealthLabel.setText(String.format("%,.0f ₽", finalWealth));
        totalProfitLabel.setText(String.format("%,.0f ₽", absoluteGrowth));
        avgReturnLabel.setText(String.format("%.2f%%", avgReturn));
    }

    private void updateChart() {
        Platform.runLater(() -> {
            wealthChart.getData().clear();

            FundStatistics stats = fund.getStatistics();

            XYChart.Series<Number, Number> series = new XYChart.Series<>();
            series.setName("💰 Богатство фонда");

            for (int i = 0; i < stats.getRecordsCount(); i = i + 1) {
                int month = stats.getMonth(i);
                double wealth = stats.getTotalWealth(i);
                series.getData().add(new XYChart.Data<>(month, wealth));
            }

            wealthChart.getData().add(series);
        });
    }

    // Класс для строки таблицы портфеля
    public static class PortfolioItemRow {
        private final String name;
        private final String type;
        private final double value;
        private final double weight;

        public PortfolioItemRow(String name, String type, double value, double weight) {
            this.name = name;
            this.type = type;
            this.value = value;
            this.weight = weight;
        }

        public String getName(){ return name; }
        public String getType() { return type; }
        public double getValue() { return value; }
        public double getWeight() { return weight; }
    }

    // Класс для строки таблицы помесячной статистики
    public static class MonthlyStatsRow {
        private final int month;
        private final double wealth;
        private final double profit;
        private final double changePercent;

        public MonthlyStatsRow(int month, double wealth, double profit, double changePercent) {
            this.month = month;
            this.wealth = wealth;
            this.profit = profit;
            this.changePercent = changePercent;
        }

        public int getMonth() { return month; }
        public double getWealth() { return wealth; }
        public double getProfit() { return profit; }
        public double getChangePercent() { return changePercent; }
    }

    private void updateCardsFromLabels() {
        FundStatistics stats = fund.getStatistics();
        double finalWealth = stats.getFinalWealth();
        double absoluteGrowth = finalWealth - 565000.0;
        double avgReturn = stats.getAverageMonthlyReturn() * 100.0;

        totalWealthLabel.setText(String.format("%,.0f ₽", finalWealth));
        totalProfitLabel.setText(String.format("%,.0f ₽", absoluteGrowth));
        avgReturnLabel.setText(String.format("%.2f%%", avgReturn));
    }
}