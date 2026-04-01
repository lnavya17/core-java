class TraineeInfo {
	private int id;
	private String name;
	private String course;
	private String trainer;
	private String batch;
	private String duration;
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

	public void setCourse(String course){
		this.course = course;
	}
	
	public String getCourse(){
		return this.course;
	}

	public void setTrainer(String trainer){
		this.trainer = trainer;
	}
	
	public String getTrainer(){
		return this.trainer;
	}

	public void setBatch(String batch){
		this.batch = batch;
	}
	
	public String getBatch(){
		return this.batch;
	}

	public void setDuration(String duration){
		this.duration = duration;
	}
	
	public String getDuration(){
		return this.duration;
	}

	public void setStatus(String status){
		this.status = status;
	}
	
	public String getStatus(){
		return this.status;
	}
}