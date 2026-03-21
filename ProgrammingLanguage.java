class ProgrammingLanguage {
    int langId;
    String languageName;
    String creator;
    Syntax syntax;
	
	public ProgrammingLanguage(int langId, String languageName,String creator, Syntax syntax){
		this.langId = langId;
		this.languageName = languageName;
		this.creator = creator;
		this.syntax = syntax;
	}

    public void getLanguageDetails() {
        System.out.println("Language ID: " + langId);
        System.out.println("Name: " + languageName);
        System.out.println("Creator: " + creator);
        System.out.println("--- Syntax Rules ---");
        this.syntax.getSyntaxDetails();
        System.out.println("================================");
    }
}