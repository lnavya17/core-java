class NewsPaper {
    int paperId;
    String publicationName;
    String language;
    Article article;
	
	public NewsPaper(int paperId, String publicationName, String language, Article article){
		this.paperId = paperId;
		this.publicationName = publicationName;
		this.language = language;
		this.article = article;
	}

    public void getNewsPaperDetails() {
        System.out.println("Paper ID: " + paperId);
        System.out.println("Publication: " + publicationName);
        System.out.println("Language: " + language);
        System.out.println("--- Front Page Article ---");
        this.article.getArticleDetails();
        System.out.println("================================");
    }
}