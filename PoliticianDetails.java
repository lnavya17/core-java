class PoliticianDetails {
	private int id;
	private String name;
	private String party;
	private String position;
	private String constituency;
	private int age;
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

	public void setParty(String party){
		this.party = party;
	}
	
	public String getParty(){
		return this.party;
	}

	public void setPosition(String position){
		this.position = position;
	}
	
	public String getPosition(){
		return this.position;
	}

	public void setConstituency(String constituency){
		this.constituency = constituency;
	}
	
	public String getConstituency(){
		return this.constituency;
	}

	public void setAge(int age){
		this.age = age;
	}
	
	public int getAge(){
		return this.age;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
}