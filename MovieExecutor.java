public class MovieExecutor {
	public static void main(String[] args) {

		ProductionHouse h1 = new ProductionHouse();
		h1.houseId = 301;
		h1.houseName = "Marvel Studios";
		h1.founder = "Martin Goodman";
		Movie m1 = new Movie();
		m1.title = "Avengers: Endgame";
		m1.genre = "Sci-Fi/Action";
		m1.boxOfficeCollection = 2798.0;
		h1.movie = m1;
		h1.getProductionHouseDetails();

		ProductionHouse h2 = new ProductionHouse();
		h2.houseId = 302;
		h2.houseName = "Syncopy Inc.";
		h2.founder = "Christopher Nolan";
		Movie m2 = new Movie();
		m2.title = "Oppenheimer";
		m2.genre = "Biographical Thriller";
		m2.boxOfficeCollection = 975.0;
		h2.movie = m2;
		h2.getProductionHouseDetails();

		ProductionHouse h3 = new ProductionHouse();
		h3.houseId = 303;
		h3.houseName = "Pixar";
		h3.founder = "Edwin Catmull";
		Movie m3 = new Movie();
		m3.title = "Toy Story 4";
		m3.genre = "Animation";
		m3.boxOfficeCollection = 1073.0;
		h3.movie = m3;
		h3.getProductionHouseDetails();

		ProductionHouse h4 = new ProductionHouse();
		h4.houseId = 304;
		h4.houseName = "Lucasfilm";
		h4.founder = "George Lucas";
		Movie m4 = new Movie();
		m4.title = "Star Wars: A New Hope";
		m4.genre = "Space Opera";
		m4.boxOfficeCollection = 775.4;
		h4.movie = m4;
		h4.getProductionHouseDetails();

		ProductionHouse h5 = new ProductionHouse();
		h5.houseId = 305;
		h5.houseName = "A24";
		h5.founder = "Daniel Katz";
		Movie m5 = new Movie();
		m5.title = "Everything Everywhere All At Once";
		m5.genre = "Absurdist Comedy";
		m5.boxOfficeCollection = 143.4;
		h5.movie = m5;
		h5.getProductionHouseDetails();

		ProductionHouse h6 = new ProductionHouse();
		h6.houseId = 306;
		h6.houseName = "Lightstorm Entertainment";
		h6.founder = "James Cameron";
		Movie m6 = new Movie();
		m6.title = "Avatar: The Way of Water";
		m6.genre = "Action/Adventure";
		m6.boxOfficeCollection = 2320.0;
		h6.movie = m6;
		h6.getProductionHouseDetails();

		ProductionHouse h7 = new ProductionHouse();
		h7.houseId = 307;
		h7.houseName = "Amblin Entertainment";
		h7.founder = "Steven Spielberg";
		Movie m7 = new Movie();
		m7.title = "Jurassic Park";
		m7.genre = "Sci-Fi";
		m7.boxOfficeCollection = 1057.0;
		h7.movie = m7;
		h7.getProductionHouseDetails();

		ProductionHouse h8 = new ProductionHouse();
		h8.houseId = 308;
		h8.houseName = "Studio Ghibli";
		h8.founder = "Hayao Miyazaki";
		Movie m8 = new Movie();
		m8.title = "Spirited Away";
		m8.genre = "Fantasy";
		m8.boxOfficeCollection = 395.8;
		h8.movie = m8;
		h8.getProductionHouseDetails();

		ProductionHouse h9 = new ProductionHouse();
		h9.houseId = 309;
		h9.houseName = "Heyday Films";
		h9.founder = "David Heyman";
		Movie m9 = new Movie();
		m9.title = "Harry Potter and the Sorcerer's Stone";
		m9.genre = "Fantasy";
		m9.boxOfficeCollection = 1024.0;
		h9.movie = m9;
		h9.getProductionHouseDetails();

		ProductionHouse h10 = new ProductionHouse();
		h10.houseId = 310;
		h10.houseName = "Legendary Pictures";
		h10.founder = "Thomas Tull";
		Movie m10 = new Movie();
		m10.title = "Dune: Part Two";
		m10.genre = "Sci-Fi Epic";
		m10.boxOfficeCollection = 711.0;
		h10.movie = m10;
		h10.getProductionHouseDetails();

		ProductionHouse h11 = new ProductionHouse();
		h11.houseId = 311;
		h11.houseName = "Plan B Entertainment";
		h11.founder = "Brad Pitt";
		Movie m11 = new Movie();
		m11.title = "Moonlight";
		m11.genre = "Drama";
		m11.boxOfficeCollection = 65.3;
		h11.movie = m11;
		h11.getProductionHouseDetails();

		ProductionHouse h12 = new ProductionHouse();
		h12.houseId = 312;
		h12.houseName = "Bad Robot";
		h12.founder = "J.J. Abrams";
		Movie m12 = new Movie();
		m12.title = "Star Trek";
		m12.genre = "Sci-Fi";
		m12.boxOfficeCollection = 385.7;
		h12.movie = m12;
		h12.getProductionHouseDetails();

		ProductionHouse h13 = new ProductionHouse();
		h13.houseId = 313;
		h13.houseName = "Blumhouse Productions";
		h13.founder = "Jason Blum";
		Movie m13 = new Movie();
		m13.title = "Get Out";
		m13.genre = "Horror";
		m13.boxOfficeCollection = 255.4;
		h13.movie = m13;
		h13.getProductionHouseDetails();

		ProductionHouse h14 = new ProductionHouse();
		h14.houseId = 314;
		h14.houseName = "Working Title Films";
		h14.founder = "Tim Bevan";
		Movie m14 = new Movie();
		m14.title = "Notting Hill";
		m14.genre = "Rom-Com";
		m14.boxOfficeCollection = 363.8;
		h14.movie = m14;
		h14.getProductionHouseDetails();

		ProductionHouse h15 = new ProductionHouse();
		h15.houseId = 315;
		h15.houseName = "WingNut Films";
		h15.founder = "Peter Jackson";
		Movie m15 = new Movie();
		m15.title = "The Return of the King";
		m15.genre = "Fantasy/Epic";
		m15.boxOfficeCollection = 1146.0;
		h15.movie = m15;
		h15.getProductionHouseDetails();

		ProductionHouse h16 = new ProductionHouse();
		h16.houseId = 316;
		h16.houseName = "DreamWorks";
		h16.founder = "Jeffrey Katzenberg";
		Movie m16 = new Movie();
		m16.title = "Shrek 2";
		m16.genre = "Animation";
		m16.boxOfficeCollection = 928.7;
		h16.movie = m16;
		h16.getProductionHouseDetails();

		ProductionHouse h17 = new ProductionHouse();
		h17.houseId = 317;
		h17.houseName = "Dharma Productions";
		h17.founder = "Yash Johar";
		Movie m17 = new Movie();
		m17.title = "Brahmastra";
		m17.genre = "Fantasy/Action";
		m17.boxOfficeCollection = 52.0;
		h17.movie = m17;
		h17.getProductionHouseDetails();

		ProductionHouse h18 = new ProductionHouse();
		h18.houseId = 318;
		h18.houseName = "Red Chillies";
		h18.founder = "Shah Rukh Khan";
		Movie m18 = new Movie();
		m18.title = "Jawan";
		m18.genre = "Action Thriller";
		m18.boxOfficeCollection = 138.0;
		h18.movie = m18;
		h18.getProductionHouseDetails();

		ProductionHouse h19 = new ProductionHouse();
		h19.houseId = 319;
		h19.houseName = "Yash Raj Films";
		h19.founder = "Yash Chopra";
		Movie m19 = new Movie();
		m19.title = "Pathaan";
		m19.genre = "Spy Thriller";
		m19.boxOfficeCollection = 126.0;
		h19.movie = m19;
		h19.getProductionHouseDetails();

		ProductionHouse h20 = new ProductionHouse();
		h20.houseId = 320;
		h20.houseName = "Imagine Entertainment";
		h20.founder = "Ron Howard";
		Movie m20 = new Movie();
		m20.title = "A Beautiful Mind";
		m20.genre = "Drama";
		m20.boxOfficeCollection = 313.5;
		h20.movie = m20;
		h20.getProductionHouseDetails();
	}
}