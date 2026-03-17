class NewsPaper {
    int paperId;
    String publicationName;
    String language;
    Article article;

    public void getNewsPaperDetails() {
        System.out.println("Paper ID: " + paperId);
        System.out.println("Publication: " + publicationName);
        System.out.println("Language: " + language);
        System.out.println("--- Front Page Article ---");
        this.article.getArticleDetails();
        System.out.println("================================");
    }
}