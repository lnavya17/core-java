public class CryptoExecutor {
    public static void main(String[] args) {
        
        CryptoLedger block = new CryptoLedger(74201);
        CryptoLedger signature = new CryptoLedger("0x7f8e9a2b");
        CryptoLedger market = new CryptoLedger(15000000.50);
        CryptoLedger mining = new CryptoLedger(6, "SHA-256");
        CryptoLedger txn = new CryptoLedger(25.5, "Ethereum Mainnet", 12000);
        CryptoLedger stats = new CryptoLedger(42.8, 9);
        CryptoLedger auth = new CryptoLedger("Satoshi", true);

    }
}