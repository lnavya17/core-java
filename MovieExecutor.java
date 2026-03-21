public class MovieExecutor {
	public static void main(String[] args) {

		Movie m1 = new Movie("Avengers: Endgame", "Sci-Fi/Action", 2798.0);
		ProductionHouse h1 = new ProductionHouse(301, "Marvel Studios", "Martin Goodman", m1);
		h1.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m2 = new Movie("Oppenheimer", "Biographical Thriller", 975.0);
		ProductionHouse h2 = new ProductionHouse(302, "Syncopy Inc.", "Christopher Nolan", m2);
		h2.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m3 = new Movie("Toy Story 4", "Animation", 1073.0);
		ProductionHouse h3 = new ProductionHouse(303, "Pixar", "Edwin Catmull", m3);
		h3.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m4 = new Movie("Star Wars: A New Hope", "Space Opera", 775.4);
		ProductionHouse h4 = new ProductionHouse(304, "Lucasfilm", "George Lucas", m4);
		h4.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m5 = new Movie("Everything Everywhere All At Once", "Absurdist Comedy", 143.4);
		ProductionHouse h5 = new ProductionHouse(305, "A24", "Daniel Katz", m5);
		h5.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m6 = new Movie("Avatar: The Way of Water", "Action/Adventure", 2320.0);
		ProductionHouse h6 = new ProductionHouse(306, "Lightstorm Entertainment", "James Cameron", m6);
		h6.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m7 = new Movie("Jurassic Park", "Sci-Fi", 1057.0);
		ProductionHouse h7 = new ProductionHouse(307, "Amblin Entertainment", "Steven Spielberg", m7);
		h7.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m8 = new Movie("Spirited Away", "Fantasy", 395.8);
		ProductionHouse h8 = new ProductionHouse(308, "Studio Ghibli", "Hayao Miyazaki", m8);
		h8.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m9 = new Movie("Harry Potter and the Sorcerer's Stone", "Fantasy", 1024.0);
		ProductionHouse h9 = new ProductionHouse(309, "Heyday Films", "David Heyman", m9);
		h9.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m10 = new Movie("Dune: Part Two", "Sci-Fi Epic", 711.0);
		ProductionHouse h10 = new ProductionHouse(310, "Legendary Pictures", "Thomas Tull", m10);
		h10.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m11 = new Movie("Moonlight", "Drama", 65.3);
		ProductionHouse h11 = new ProductionHouse(311, "Plan B Entertainment", "Brad Pitt", m11);
		h11.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m12 = new Movie("Star Trek", "Sci-Fi", 385.7);
		ProductionHouse h12 = new ProductionHouse(312, "Bad Robot", "J.J. Abrams", m12);
		h12.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m13 = new Movie("Get Out", "Horror", 255.4);
		ProductionHouse h13 = new ProductionHouse(313, "Blumhouse Productions", "Jason Blum", m13);
		h13.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m14 = new Movie("Notting Hill", "Rom-Com", 363.8);
		ProductionHouse h14 = new ProductionHouse(314, "Working Title Films", "Tim Bevan", m14);
		h14.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m15 = new Movie("The Return of the King", "Fantasy/Epic", 1146.0);
		ProductionHouse h15 = new ProductionHouse(315, "WingNut Films", "Peter Jackson", m15);
		h15.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m16 = new Movie("Shrek 2", "Animation", 928.7);
		ProductionHouse h16 = new ProductionHouse(316, "DreamWorks", "Jeffrey Katzenberg", m16);
		h16.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m17 = new Movie("Brahmastra", "Fantasy/Action", 52.0);
		ProductionHouse h17 = new ProductionHouse(317, "Dharma Productions", "Yash Johar", m17);
		h17.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m18 = new Movie("Jawan", "Action Thriller", 138.0);
		ProductionHouse h18 = new ProductionHouse(318, "Red Chillies", "Shah Rukh Khan", m18);
		h18.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m19 = new Movie("Pathaan", "Spy Thriller", 126.0);
		ProductionHouse h19 = new ProductionHouse(319, "Yash Raj Films", "Yash Chopra", m19);
		h19.getProductionHouseDetails();
		System.out.println("-------------------------");

		Movie m20 = new Movie("A Beautiful Mind", "Drama", 313.5);
		ProductionHouse h20 = new ProductionHouse(320, "Imagine Entertainment", "Ron Howard", m20);
		h20.getProductionHouseDetails();
		System.out.println("-------------------------");
	}
}