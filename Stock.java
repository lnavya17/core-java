class Stock {
    String stockTicker;
    double currentPrice;
    String sector; // e.g., IT, Banking, Energy

    public void getStockDetails() {
        System.out.println("Ticker: " + stockTicker);
        System.out.println("Market Price: ₹" + currentPrice);
        System.out.println("Industry Sector: " + sector);
    }
}