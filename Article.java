class Article {
    String headline;
    String author;
    int wordCount;
	
	public Article(String headline, String author, int wordCount){
		this.headline = headline;
		this.author = author;
		this.wordCount = wordCount;
	}

    public void getArticleDetails() {
        System.out.println("Headline: " + headline);
        System.out.println("Written By: " + author);
        System.out.println("Length: " + wordCount + " words");
    }
}