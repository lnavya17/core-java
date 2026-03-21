class Movie {
    String title;
    String genre;
    double boxOfficeCollection;
	
	public Movie(String title, String genre, double boxOfficeCollection){
		this.title = title;
		this.genre = genre;
		this.boxOfficeCollection = boxOfficeCollection;
	}

    public void getMovieDetails() {
        System.out.println("Movie Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Box Office: $" + boxOfficeCollection + "M");
    }
}