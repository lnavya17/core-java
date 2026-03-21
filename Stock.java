class Stock {
    String stockTicker;
    double currentPrice;
    String sector; 
	
	public Stock(String stockTicker, double currentPrice, String sector){
		this.stockTicker = stockTicker;
		this.currentPrice = currentPrice;
		this.sector = sector;
	}

    public void getStockDetails() {
        System.out.println("Ticker: " + stockTicker);
        System.out.println("Market Price: ₹" + currentPrice);
        System.out.println("Industry Sector: " + sector);
    }
}