class Article {
    String headline;
    String author;
    int wordCount;

    public void getArticleDetails() {
        System.out.println("Headline: " + headline);
        System.out.println("Written By: " + author);
        System.out.println("Length: " + wordCount + " words");
    }
}