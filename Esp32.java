class Esp32 {
	private int id;
	private String moduleName;
	private String wifi;
	private String bluetooth;
	private int pins;
	private String processor;
	private String usage;

	public void setId(int id){ 
		this.id = id; 
	}
	
	public int getId(){ 
		return this.id; 
	}

	public void setModuleName(String moduleName){ 
		this.moduleName = moduleName; 
	}
	
	public String getModuleName(){ 
		return this.moduleName; 
	}

	public void setWifi(String wifi){ 
		this.wifi = wifi; 
	}
	
	public String getWifi(){ 
		return this.wifi; 
	}

	public void setBluetooth(String bluetooth){ 
		this.bluetooth = bluetooth; 
	}
	
	public String getBluetooth(){ 
		return this.bluetooth; 
	}

	public void setPins(int pins){ 
		this.pins = pins; 
	}
	
	public int getPins(){ 
		return this.pins; 
	}

	public void setProcessor(String processor){ 
		this.processor = processor; 
	}
	
	public String getProcessor(){ 
		return this.processor; 
	}

	public void setUsage(String usage){ 
		this.usage = usage; 
	}
	
	public String getUsage(){ 
		return this.usage; 
	}
}