class Cricket { 
	String team; 
	int players; 
	String format; 
	int overs;
	String captain; 
	int rank; 
	String country; 
	int runs; 
	int wickets; 
	int matches; 
	int wins; 
	int loss; 
	int draw; 
	String stadium; 
	int year; 
	String coach; 
	int fans; 
	int sponsors; 
	int trophies; 
	boolean home;

    Cricket() {
		System.out.println("Default Constructor is invoked.");
	}

    Cricket(String team, int players, String format, int overs, String captain, int rank, String country, int runs, int wickets, int matches, int wins, int loss, int draw, String stadium, int year, String coach, int fans, int sponsors, int trophies, boolean home) {
        this.team = team;
        this.players = players;
        this.format = format;
        this.overs = overs;
        this.captain = captain;
        this.rank = rank;
        this.country = country;
        this.runs = runs;
        this.wickets = wickets;
        this.matches = matches;
        this.wins = wins;
        this.loss = loss;
        this.draw = draw;
        this.stadium = stadium;
        this.year = year;
        this.coach = coach;
        this.fans = fans;
        this.sponsors = sponsors;
        this.trophies = trophies;
        this.home = home;
		System.out.println("Team:"+team+"  Players:"+players+ "  Format:"+format+"  Overs:"+overs+"  Captain:"+captain+"  Rank:"+rank+"  Country:"+country+"  Runs:"+runs+"  Wickets:"+wickets+"  Matches:"+matches+"  Wins:"+wins+"  Loss:"+loss+"  Draw:"+draw+"  Stadium:"+stadium+"  Year"+year+"  Coach:"+coach+"  Fans:"+fans+"  Sponsors:"+sponsors+" Tropies:"+trophies+"  Home:"+home);
		System.out.println("  ");
	}

}