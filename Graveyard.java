class Graveyard {
	private int id;
	private String name;
	private String location;
	private int capacity;
	private String type;
	private String caretaker;
	private String status;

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

	public void setLocation(String location){
		this.location = location;
	}
	
	public String getLocation(){
		return this.location;
	}

	public void setCapacity(int capacity){
		this.capacity = capacity;
	}
	
	public int getCapacity(){
		return this.capacity;
	}

	public void setType(String type){
		this.type = type;
	}
	
	public String getType(){
		return this.type;
	}

	public void setCaretaker(String caretaker){
		this.caretaker = caretaker;
	}
	
	public String getCaretaker(){
		return this.caretaker;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
}