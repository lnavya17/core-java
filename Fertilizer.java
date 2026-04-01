class Fertilizer {
	private int id;
	private String name;
	private String type;
	private double price;
	private String manufacturer;
	private String usage;
	private String expiry;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setName(String name){ 
		this.name = name; 
	}
	
	public String getName(){ 
		return this.name; 
	}

	public void setType(String type){ 
		this.type = type; 
	}
	
	public String getType(){ 
		return this.type; 
	}

	public void setPrice(double price){ 
		this.price = price; 
	}
	
	public double getPrice(){ 
		return this.price; 
	}

	public void setManufacturer(String manufacturer){ 
		this.manufacturer = manufacturer; 
	}
	
	public String getManufacturer(){ 
		return this.manufacturer; 
	}

	public void setUsage(String usage){ 
		this.usage = usage; 
	}
	
	public String getUsage(){ 
		return this.usage; 
	}

	public void setExpiry(String expiry){ 
		this.expiry = expiry; 
	}
	
	public String getExpiry(){ 
		return this.expiry; 
	}
}