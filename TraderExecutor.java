public class TraderExecutor {
    public static void main(String[] args) {
        new HighFreqTrader(77);
        new HighFreqTrader("Arbitrage");
        new HighFreqTrader(0.0005);
        new HighFreqTrader(50000, "NASDAQ");
        new HighFreqTrader(15000.50, "USD", 1000000);
        new HighFreqTrader(0.01, 3);
        new HighFreqTrader("Goldman", true);
    }
}