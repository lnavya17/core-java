class HighFreqTrader {
    int botId; 
	String strategy; 
	double latency; 
	int trades; 
	String exchange;
    double profit; 
	String currency; 
	int volume; 
	double slippage; 
	int risk;
    String firm; 
	boolean active;

    HighFreqTrader(int botId) { 
        this.botId = botId; 
        System.out.println("Bot ID: " + botId);
    }
    HighFreqTrader(String strategy) { 
        this.strategy = strategy; 
        System.out.println("Strategy: " + strategy);
    }
    HighFreqTrader(double latency) { 
        this.latency = latency; 
        System.out.println("Latency: " + latency);
    }
    HighFreqTrader(int trades, String exchange) { 
        this.trades = trades; this.exchange = exchange; 
        System.out.println("Trades: " + trades + " | Exchange: " + exchange);
    }
    HighFreqTrader(double profit, String currency, int volume) { 
        this.profit = profit; this.currency = currency; this.volume = volume; 
        System.out.println("Profit: " + profit + " | Currency: " + currency + " | Volume: " + volume);
    }
    HighFreqTrader(double slippage, int risk) { 
        this.slippage = slippage; this.risk = risk; 
        System.out.println("Slippage: " + slippage + " | Risk Score: " + risk);
    }
    HighFreqTrader(String firm, boolean active) { 
        this.firm = firm; this.active = active; 
        System.out.println("Firm: " + firm + " | Active: " + active);
    }
}