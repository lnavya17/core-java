class Patient {
	private int id;
	private String name;
	private int age;
	private String disease;
	private String doctor;
	private String admissionDate;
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

	public void setAge(int age){ 
		this.age = age; 
	}
	
	public int getAge(){ 
		return this.age; 
	}

	public void setDisease(String disease){ 
		this.disease = disease; 
	}
	
	public String getDisease(){ 
		return this.disease; 
	}

	public void setDoctor(String doctor){ 
		this.doctor = doctor; 
	}
	
	public String getDoctor(){ 
		return this.doctor; 
	}

	public void setAdmissionDate(String admissionDate){ 
		this.admissionDate = admissionDate; 
	}
	
	public String getAdmissionDate(){ 
		return this.admissionDate; 
	}

	public void setStatus(String status){ 
		this.status = status; 
	}
	
	public String getStatus(){ 
		return this.status; 
	}
}