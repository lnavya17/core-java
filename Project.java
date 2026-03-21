class Project {
    String projectName;
    String technologyStack;
    int durationInMonths;
	
	public Project(String projectName , String technologyStack , int durationInMonths){
		this.projectName = projectName;
		this.technologyStack = technologyStack;
		this.durationInMonths = durationInMonths;
	}

    public void getProjectDetails() {
        System.out.println("Project Name: " + projectName);
        System.out.println("Tech Stack: " + technologyStack);
        System.out.println("Duration: " + durationInMonths + " Months");
    }
}