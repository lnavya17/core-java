class PostMortemReport{
	private int reportId;
	private String patientName;
	private int patientAge;
	private String gender;
	private String disease;
	private String deathDate;
	private String deathReason;
	
	public void setReportId(int reportId){
		this.reportId = reportId;
	}
	
	public int getReportId(){
		return this.reportId;
	}
	
	public void setPatientName(String patientName){
		this.patientName = patientName;
	}
	
	public String getPatientName(){
		return this.patientName;
	}
	
	public void setPatientAge(int patientAge){
		this.patientAge = patientAge;
	}
	
	public int getPatientAge(){
		return this.patientAge;
	}
	
	public void setGender(String gender){
		this.gender = gender;
	}
	
	public String getGender(){
		return this.gender;
	}
	
	public void setDisease(String disease){
		this.disease = disease;
	}
	
	public String getDisease(){
		return this.disease;
	}
	
	public void setDeathDate(String deathDate){
		this.deathDate = deathDate;
	}
	
	public String getDeathDate(){
		return this.deathDate;
	}
	
	public void setDeathReason(String deathReason){
		this.deathReason = deathReason;
	}
	
	public String getDeathReason(){
		return this.deathReason;
	}
}