class Form {
    String formName;
    String originCountry;
    String complexityLevel;
	
	public Form(String formName, String originCountry, String complexityLevel){
		this.formName = formName;
		this.originCountry = originCountry;
		this.complexityLevel = complexityLevel;
	}

    public void getFormDetails() {
        System.out.println("Dance Form: " + formName);
        System.out.println("Origin: " + originCountry);
        System.out.println("Complexity: " + complexityLevel);
    }
}