class CryptoLedger {
    int blockIndex; 
	String hash; 
	double volume; 
	int reward; 
	String algorithm;
    double gasPrice; 
	String network; 
	int nodeCount; 
	double dominance; 
	int difficulty;
    String creator; 
	boolean isVerified;

    CryptoLedger(int blockIndex) 
	{ 
		this.blockIndex = blockIndex; 
		System.out.println("Block Index:" + blockIndex); 
	}
	
    CryptoLedger(String hash) 
	{ 
		this.hash = hash; 
		System.out.println("Hash:" + hash); 
	}
	
    CryptoLedger(double volume) 
	{ 
		this.volume = volume; 
		System.out.println("Volume:" + volume); 
	}
	
    CryptoLedger(int reward, String algorithm) 
	{ 
		this.reward = reward; 
		this.algorithm = algorithm;
		System.out.println("Reward:"+reward);
		System.out.println("Algorithm:" + algorithm); 
	}
	
    CryptoLedger(double gasPrice, String network, int nodeCount) 
	{ 
		this.gasPrice = gasPrice; 
		this.network = network; 
		this.nodeCount = nodeCount;
		System.out.println("Gas Price:"+gasPrice);
		System.out.println("Network:"+network);
		System.out.println("Nodes count:" + nodeCount); 
	}
	
    CryptoLedger(double dominance, int difficulty) 
	{ 
		this.dominance = dominance; 
		this.difficulty = difficulty;
		System.out.println("Dominance:"+dominance);
		System.out.println("Difficulty:" + difficulty); 
	}
	
    CryptoLedger(String creator, boolean isVerified) 
	{ 
		this.creator = creator; 
		this.isVerified = isVerified; 
		System.out.println("Creator:"+creator);
		System.out.println("Verified:" + isVerified); 
	}
	
}