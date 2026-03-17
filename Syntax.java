class Syntax {
    String commentStyle;
    String keywordForMain; 
    boolean requiresSemicolon;

    public void getSyntaxDetails() {
        System.out.println("Comment Style: " + commentStyle);
        System.out.println("Entry Point: " + keywordForMain);
        System.out.println("Mandatory Semicolon: " + (requiresSemicolon ? "Yes" : "No"));
    }
}