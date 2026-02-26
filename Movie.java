class Movie {

    static String title;
    static String director;
    static int releaseYear;
    static double rating;
    static int duration;
    static String genre;
    static String language;

    public static boolean createMovie(String movieTitle, String movieDirector, int year, double movieRating, int runtime, String movieGenre, String movieLanguage) {

        boolean isMovieCreated = false;

        boolean isTitleValid = false;
        boolean isDirectorValid = false;
        boolean isYearValid = false;
        boolean isRatingValid = false;
        boolean isDurationValid = false;
        boolean isGenreValid = false;
        boolean isLanguageValid = false;

        if (movieTitle != null && !movieTitle.isEmpty()) {
            title = movieTitle;
            System.out.println("Title is valid");
            isTitleValid = true;
        }

        if (movieDirector != null && !movieDirector.isEmpty()) {
            director = movieDirector;
            System.out.println("Director is valid");
            isDirectorValid = true;
        }

        if (year > 1888 && year <= 2026) {
            releaseYear = year;
            System.out.println("Release year is valid");
            isYearValid = true;
        }

        if (movieRating >= 0.0 && movieRating <= 10.0) {
            rating = movieRating;
            System.out.println("Rating is valid");
            isRatingValid = true;
        }

        if (runtime > 0) {
            duration = runtime;
            System.out.println("Duration is valid");
            isDurationValid = true;
        }

        if (movieGenre != null && !movieGenre.isEmpty()) {
            genre = movieGenre;
            System.out.println("Genre is valid");
            isGenreValid = true;
        }

        if (movieLanguage != null && !movieLanguage.isEmpty()) {
            language = movieLanguage;
            System.out.println("Language is valid");
            isLanguageValid = true;
        }

        if (isTitleValid == true && isDirectorValid == true && isYearValid == true && isRatingValid == true && isDurationValid == true && isGenreValid == true && isLanguageValid == true) {
            isMovieCreated = true;
            System.out.println("--- Movie Registered Successfully ---");
        } else {
            System.out.println("--- Movie Registration Failed ---");
        }

        return isMovieCreated;
    }

    public static void getMovieDetails() {
        System.out.println("\n--- Movie Information Details ---");
        System.out.println("Movie Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("IMDB Rating: " + rating + "/10");
        System.out.println("Runtime: " + duration + " minutes");
        System.out.println("Genre: " + genre);
        System.out.println("Language: " + language);
    }
}