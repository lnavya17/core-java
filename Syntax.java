class Syntax {
    String commentStyle;
    String keywordForMain; 
    boolean requiresSemicolon;
	
	public Syntax(String commentStyle, String keywordForMain, boolean requiresSemicolon){
		this.commentStyle = commentStyle;
		this.keywordForMain = keywordForMain;
		this.requiresSemicolon =requiresSemicolon;
	}

    public void getSyntaxDetails() {
        System.out.println("Comment Style: " + commentStyle);
        System.out.println("Entry Point: " + keywordForMain);
        System.out.println("Mandatory Semicolon: " + (requiresSemicolon ? "Yes" : "No"));
    }
}