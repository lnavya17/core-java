public class PlayStoreExecutor {
	public static void main(String[] args) {

		PlayStore s1 = new PlayStore();
		s1.storeId = 901;
		s1.category = "Social";
		s1.rating = 4.5;
		Application a1 = new Application();
		a1.appName = "Instagram";
		a1.version = "312.0.0.1";
		a1.sizeInMB = 55.4;
		s1.application = a1;
		s1.getPlayStoreDetails();

		PlayStore s2 = new PlayStore();
		s2.storeId = 902;
		s2.category = "Games";
		s2.rating = 4.8;
		Application a2 = new Application();
		a2.appName = "Genshin Impact";
		a2.version = "4.4.0";
		a2.sizeInMB = 2400.0;
		s2.application = a2;
		s2.getPlayStoreDetails();

		PlayStore s3 = new PlayStore();
		s3.storeId = 903;
		s3.category = "Productivity";
		s3.rating = 4.2;
		Application a3 = new Application();
		a3.appName = "Notion";
		a3.version = "0.22.1";
		a3.sizeInMB = 42.1;
		s3.application = a3;
		s3.getPlayStoreDetails();

		PlayStore s4 = new PlayStore();
		s4.storeId = 904;
		s4.category = "Education";
		s4.rating = 4.7;
		Application a4 = new Application();
		a4.appName = "Duolingo";
		a4.version = "5.132.4";
		a4.sizeInMB = 38.9;
		s4.application = a4;
		s4.getPlayStoreDetails();

		PlayStore s5 = new PlayStore();
		s5.storeId = 905;
		s5.category = "Music";
		s5.rating = 4.6;
		Application a5 = new Application();
		a5.appName = "Spotify";
		a5.version = "8.9.10";
		a5.sizeInMB = 28.5;
		s5.application = a5;
		s5.getPlayStoreDetails();

		PlayStore s6 = new PlayStore();
		s6.storeId = 906;
		s6.category = "Health";
		s6.rating = 4.4;
		Application a6 = new Application();
		a6.appName = "MyFitnessPal";
		a6.version = "24.5.1";
		a6.sizeInMB = 65.2;
		s6.application = a6;
		s6.getPlayStoreDetails();

		PlayStore s7 = new PlayStore();
		s7.storeId = 907;
		s7.category = "Finance";
		s7.rating = 4.1;
		Application a7 = new Application();
		a7.appName = "Google Pay";
		a7.version = "182.1.3";
		a7.sizeInMB = 52.0;
		s7.application = a7;
		s7.getPlayStoreDetails();

		PlayStore s8 = new PlayStore();
		s8.storeId = 908;
		s8.category = "Entertainment";
		s8.rating = 4.3;
		Application a8 = new Application();
		a8.appName = "Netflix";
		a8.version = "8.101.0";
		a8.sizeInMB = 110.0;
		s8.application = a8;
		s8.getPlayStoreDetails();

		PlayStore s9 = new PlayStore();
		s9.storeId = 909;
		s9.category = "Communication";
		s9.rating = 4.7;
		Application a9 = new Application();
		a9.appName = "WhatsApp";
		a9.version = "2.24.5";
		a9.sizeInMB = 35.8;
		s9.application = a9;
		s9.getPlayStoreDetails();

		PlayStore s10 = new PlayStore();
		s10.storeId = 910;
		s10.category = "Travel";
		s10.rating = 4.5;
		Application a10 = new Application();
		a10.appName = "Uber";
		a10.version = "4.502.1";
		a10.sizeInMB = 88.3;
		s10.application = a10;
		s10.getPlayStoreDetails();

		PlayStore s11 = new PlayStore();
		s11.storeId = 911;
		s11.category = "Shopping";
		s11.rating = 4.2;
		Application a11 = new Application();
		a11.appName = "Amazon";
		a11.version = "26.14.2";
		a11.sizeInMB = 72.5;
		s11.application = a11;
		s11.getPlayStoreDetails();

		PlayStore s12 = new PlayStore();
		s12.storeId = 912;
		s12.category = "Photography";
		s12.rating = 4.6;
		Application a12 = new Application();
		a12.appName = "Lightroom";
		a12.version = "9.2.1";
		a12.sizeInMB = 120.4;
		s12.application = a12;
		s12.getPlayStoreDetails();

		PlayStore s13 = new PlayStore();
		s13.storeId = 913;
		s13.category = "Food";
		s13.rating = 4.4;
		Application a13 = new Application();
		a13.appName = "Zomato";
		a13.version = "17.4.2";
		a13.sizeInMB = 45.6;
		s13.application = a13;
		s13.getPlayStoreDetails();

		PlayStore s14 = new PlayStore();
		s14.storeId = 914;
		s14.category = "Games";
		s14.rating = 4.9;
		Application a14 = new Application();
		a14.appName = "Minecraft";
		a14.version = "1.20.60";
		a14.sizeInMB = 650.0;
		s14.application = a14;
		s14.getPlayStoreDetails();

		PlayStore s15 = new PlayStore();
		s15.storeId = 915;
		s15.category = "Productivity";
		s15.rating = 4.1;
		Application a15 = new Application();
		a15.appName = "Slack";
		a15.version = "23.12.1";
		a15.sizeInMB = 32.7;
		s15.application = a15;
		s15.getPlayStoreDetails();

		PlayStore s16 = new PlayStore();
		s16.storeId = 916;
		s16.category = "Social";
		s16.rating = 4.0;
		Application a16 = new Application();
		a16.appName = "X";
		a16.version = "10.30.0";
		a16.sizeInMB = 48.2;
		s16.application = a16;
		s16.getPlayStoreDetails();

		PlayStore s17 = new PlayStore();
		s17.storeId = 917;
		s17.category = "Tools";
		s17.rating = 4.3;
		Application a17 = new Application();
		a17.appName = "Speedtest";
		a17.version = "5.3.2";
		a17.sizeInMB = 22.1;
		s17.application = a17;
		s17.getPlayStoreDetails();

		PlayStore s18 = new PlayStore();
		s18.storeId = 918;
		s18.category = "Weather";
		s18.rating = 4.5;
		Application a18 = new Application();
		a18.appName = "AccuWeather";
		a18.version = "8.12.3";
		a18.sizeInMB = 41.5;
		s18.application = a18;
		s18.getPlayStoreDetails();

		PlayStore s19 = new PlayStore();
		s19.storeId = 919;
		s19.category = "Finance";
		s19.rating = 4.7;
		Application a19 = new Application();
		a19.appName = "Robinhood";
		a19.version = "2024.10";
		a19.sizeInMB = 68.9;
		s19.application = a19;
		s19.getPlayStoreDetails();

		PlayStore s20 = new PlayStore();
		s20.storeId = 920;
		s20.category = "Games";
		s20.rating = 4.3;
		Application a20 = new Application();
		a20.appName = "Among Us";
		a20.version = "2024.2.8";
		a20.sizeInMB = 155.0;
		s20.application = a20;
		s20.getPlayStoreDetails();
	}
}