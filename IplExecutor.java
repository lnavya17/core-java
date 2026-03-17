public class IplExecutor {
	public static void main(String[] args) {

		Ipl t1 = new Ipl();
		t1.teamId = 1;
		t1.teamName = "Chennai Super Kings";
		t1.homeGround = "M. A. Chidambaram Stadium";
		Player p1 = new Player();
		p1.playerName = "MS Dhoni";
		p1.role = "Wicketkeeper-Batsman";
		p1.jerseyNumber = 7;
		t1.player = p1;
		t1.getIplDetails();

		Ipl t2 = new Ipl();
		t2.teamId = 2;
		t2.teamName = "Royal Challengers Bengaluru";
		t2.homeGround = "M. Chinnaswamy Stadium";
		Player p2 = new Player();
		p2.playerName = "Virat Kohli";
		p2.role = "Batsman";
		p2.jerseyNumber = 18;
		t2.player = p2;
		t2.getIplDetails();

		Ipl t3 = new Ipl();
		t3.teamId = 3;
		t3.teamName = "Mumbai Indians";
		t3.homeGround = "Wankhede Stadium";
		Player p3 = new Player();
		p3.playerName = "Rohit Sharma";
		p3.role = "Batsman";
		p3.jerseyNumber = 45;
		t3.player = p3;
		t3.getIplDetails();

		Ipl t4 = new Ipl();
		t4.teamId = 4;
		t4.teamName = "Kolkata Knight Riders";
		t4.homeGround = "Eden Gardens";
		Player p4 = new Player();
		p4.playerName = "Shreyas Iyer";
		p4.role = "Batsman";
		p4.jerseyNumber = 96;
		t4.player = p4;
		t4.getIplDetails();

		Ipl t5 = new Ipl();
		t5.teamId = 5;
		t5.teamName = "Gujarat Titans";
		t5.homeGround = "Narendra Modi Stadium";
		Player p5 = new Player();
		p5.playerName = "Shubman Gill";
		p5.role = "Batsman";
		p5.jerseyNumber = 77;
		t5.player = p5;
		t5.getIplDetails();

		Ipl t6 = new Ipl();
		t6.teamId = 6;
		t6.teamName = "Rajasthan Royals";
		t6.homeGround = "Sawai Mansingh Stadium";
		Player p6 = new Player();
		p6.playerName = "Sanju Samson";
		p6.role = "Wicketkeeper-Batsman";
		p6.jerseyNumber = 11;
		t6.player = p6;
		t6.getIplDetails();

		Ipl t7 = new Ipl();
		t7.teamId = 7;
		t7.teamName = "Sunrisers Hyderabad";
		t7.homeGround = "Rajiv Gandhi Intl Stadium";
		Player p7 = new Player();
		p7.playerName = "Pat Cummins";
		p7.role = "Bowler";
		p7.jerseyNumber = 30;
		t7.player = p7;
		t7.getIplDetails();

		Ipl t8 = new Ipl();
		t8.teamId = 8;
		t8.teamName = "Lucknow Super Giants";
		t8.homeGround = "Ekana Cricket Stadium";
		Player p8 = new Player();
		p8.playerName = "KL Rahul";
		p8.role = "Batsman";
		p8.jerseyNumber = 1;
		t8.player = p8;
		t8.getIplDetails();

		Ipl t9 = new Ipl();
		t9.teamId = 9;
		t9.teamName = "Delhi Capitals";
		t9.homeGround = "Arun Jaitley Stadium";
		Player p9 = new Player();
		p9.playerName = "Rishabh Pant";
		p9.role = "Wicketkeeper-Batsman";
		p9.jerseyNumber = 17;
		t9.player = p9;
		t9.getIplDetails();

		Ipl t10 = new Ipl();
		t10.teamId = 10;
		t10.teamName = "Punjab Kings";
		t10.homeGround = "PCA Stadium";
		Player p10 = new Player();
		p10.playerName = "Shikhar Dhawan";
		p10.role = "Batsman";
		p10.jerseyNumber = 42;
		t10.player = p10;
		t10.getIplDetails();

		Ipl t11 = new Ipl();
		t11.teamId = 11;
		t11.teamName = "Mumbai Indians B";
		t11.homeGround = "Brabourne Stadium";
		Player p11 = new Player();
		p11.playerName = "Jasprit Bumrah";
		p11.role = "Bowler";
		p11.jerseyNumber = 93;
		t11.player = p11;
		t11.getIplDetails();

		Ipl t12 = new Ipl();
		t12.teamId = 12;
		t12.teamName = "CSK Reserve";
		t12.homeGround = "Chepauk";
		Player p12 = new Player();
		p12.playerName = "Ravindra Jadeja";
		p12.role = "All-rounder";
		p12.jerseyNumber = 8;
		t12.player = p12;
		t12.getIplDetails();

		Ipl t13 = new Ipl();
		t13.teamId = 13;
		t13.teamName = "RCB Legends";
		t13.homeGround = "Chinnaswamy";
		Player p13 = new Player();
		p13.playerName = "Glenn Maxwell";
		p13.role = "All-rounder";
		p13.jerseyNumber = 32;
		t13.player = p13;
		t13.getIplDetails();

		Ipl t14 = new Ipl();
		t14.teamId = 14;
		t14.teamName = "KKR Elite";
		t14.homeGround = "Eden Gardens";
		Player p14 = new Player();
		p14.playerName = "Andre Russell";
		p14.role = "All-rounder";
		p14.jerseyNumber = 12;
		t14.player = p14;
		t14.getIplDetails();

		Ipl t15 = new Ipl();
		t15.teamId = 15;
		t15.teamName = "RR Royals";
		t15.homeGround = "Jaipur";
		Player p15 = new Player();
		p15.playerName = "Yashasvi Jaiswal";
		p15.role = "Batsman";
		p15.jerseyNumber = 64;
		t15.player = p15;
		t15.getIplDetails();

		Ipl t16 = new Ipl();
		t16.teamId = 16;
		t16.teamName = "SRH Eagles";
		t16.homeGround = "Hyderabad";
		Player p16 = new Player();
		p16.playerName = "Abhishek Sharma";
		p16.role = "All-rounder";
		p16.jerseyNumber = 4;
		t16.player = p16;
		t16.getIplDetails();

		Ipl t17 = new Ipl();
		t17.teamId = 17;
		t17.teamName = "LSG Titans";
		t17.homeGround = "Lucknow";
		Player p17 = new Player();
		p17.playerName = "Nicholas Pooran";
		p17.role = "Batsman";
		p17.jerseyNumber = 29;
		t17.player = p17;
		t17.getIplDetails();

		Ipl t18 = new Ipl();
		t18.teamId = 18;
		t18.teamName = "DC Stars";
		t18.homeGround = "Delhi";
		Player p18 = new Player();
		p18.playerName = "Axar Patel";
		p18.role = "All-rounder";
		p18.jerseyNumber = 20;
		t18.player = p18;
		t18.getIplDetails();

		Ipl t19 = new Ipl();
		t19.teamId = 19;
		t19.teamName = "PBKS Kings";
		t19.homeGround = "Mullanpur";
		Player p19 = new Player();
		p19.playerName = "Sam Curran";
		p19.role = "All-rounder";
		p19.jerseyNumber = 58;
		t19.player = p19;
		t19.getIplDetails();

		Ipl t20 = new Ipl();
		t20.teamId = 20;
		t20.teamName = "GT Strikers";
		t20.homeGround = "Ahmedabad";
		Player p20 = new Player();
		p20.playerName = "Rashid Khan";
		p20.role = "Bowler";
		p20.jerseyNumber = 19;
		t20.player = p20;
		t20.getIplDetails();
	}
}