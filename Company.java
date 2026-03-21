class Company {
    int companyId;
    String companyName;
    String domain;
    Project project;
	
	public Company(int companyId, String companyName, String domain, Project project){
		this.companyId = companyId;
		this.companyName = companyName;
		this.domain = domain;
		this.project = project;
	}

    public void getCompanyDetails() {
        System.out.println("Company ID: " + companyId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Business Domain: " + domain);
        System.out.println("--- Current Active Project ---");
        this.project.getProjectDetails();
        System.out.println("================================");
    }
}