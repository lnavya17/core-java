class ComedyShow {
    String artist;
    String venue;
    String city;
    String genre;
    String lang;
    String date;
    String time;
    String tour;
    String promoter;
    String platform;
    double price;
    double duration;
    double rating;
    double revenue;
    double tax;
    double discount;
    double seats;
    double sold;
    double mics;
    double lights;

    public ComedyShow(String artist) { 
        this(artist, "The Cellar"); 
    }

    public ComedyShow(String artist, String venue) {
        this(artist, venue, "NY", "Improv", "English", "Dec 1", "9PM", "World", "LiveNation", "Netflix", 120.0, 60.0, 4.8, 10000.0, 15.0, 5.0, 100.0, 95.0, 1.0, 5.0);
    }

    public ComedyShow(String artist, String venue, String city, String genre, String lang, String date, String time, String tour, String promoter, String platform, double price, double duration, double rating, double revenue, double tax, double discount, double seats, double sold, double mics, double lights) {
        this.artist = artist;
        this.venue = venue;
        this.city = city;
        this.genre = genre;
        this.lang = lang;
        this.date = date;
        this.time = time;
        this.tour = tour;
        this.promoter = promoter;
        this.platform = platform;
        this.price = price;
        this.duration = duration;
        this.rating = rating;
        this.revenue = revenue;
        this.tax = tax;
        this.discount = discount;
        this.seats = seats;
        this.sold = sold;
        this.mics = mics;
        this.lights = lights;
    }

    public void display() {
        System.out.println("Artist: " + artist);
        System.out.println("Venue: " + venue);
        System.out.println("City: " + city);
        System.out.println("Genre: " + genre);
        System.out.println("Language: " + lang);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Tour: " + tour);
        System.out.println("Promoter: " + promoter);
        System.out.println("Platform: " + platform);
        System.out.println("Ticket Price: " + price);
        System.out.println("Duration (mins): " + duration);
        System.out.println("Rating: " + rating);
        System.out.println("Total Revenue: " + revenue);
        System.out.println("Tax Rate: " + tax);
        System.out.println("Discount: " + discount);
        System.out.println("Total Seats: " + seats);
        System.out.println("Tickets Sold: " + sold);
        System.out.println("Microphones: " + mics);
        System.out.println("Stage Lights: " + lights);
    }
}