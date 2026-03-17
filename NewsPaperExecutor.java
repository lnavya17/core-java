public class NewsPaperExecutor {
    public static void main(String[] args) {

        NewsPaper n1 = new NewsPaper();
        n1.paperId = 101;
        n1.publicationName = "The Times of India";
        n1.language = "English";
        Article a1 = new Article();
        a1.headline = "India's Tech Sector Sees 20% Growth";
        a1.author = "Amit Sharma";
        a1.wordCount = 850;
        n1.article = a1;
        n1.getNewsPaperDetails();

        NewsPaper n2 = new NewsPaper();
        n2.paperId = 102;
        n2.publicationName = "The Hindu";
        n2.language = "English";
        Article a2 = new Article();
        a2.headline = "New Environmental Policy Outlined";
        a2.author = "Priya Iyer";
        a2.wordCount = 1200;
        n2.article = a2;
        n2.getNewsPaperDetails();

        NewsPaper n3 = new NewsPaper();
        n3.paperId = 103;
        n3.publicationName = "Dainik Jagran";
        n3.language = "Hindi";
        Article a3 = new Article();
        a3.headline = "Local Infrastructure Projects Greenlit";
        a3.author = "Rajesh Gupta";
        a3.wordCount = 600;
        n3.article = a3;
        n3.getNewsPaperDetails();

        NewsPaper n4 = new NewsPaper();
        n4.paperId = 104;
        n4.publicationName = "Le Monde";
        n4.language = "French";
        Article a4 = new Article();
        a4.headline = "Paris Prepares for Global Summit";
        a4.author = "Jean-Pierre";
        a4.wordCount = 950;
        n4.article = a4;
        n4.getNewsPaperDetails();

        NewsPaper n5 = new NewsPaper();
        n5.paperId = 105;
        n5.publicationName = "The New York Times";
        n5.language = "English";
        Article a5 = new Article();
        a5.headline = "SpaceX Successfully Launches Mars Probe";
        a5.author = "Sarah Jenkins";
        a5.wordCount = 1500;
        n5.article = a5;
        n5.getNewsPaperDetails();

        NewsPaper n6 = new NewsPaper();
        n6.paperId = 106;
        n6.publicationName = "Deccan Herald";
        n6.language = "English";
        Article a6 = new Article();
        a6.headline = "Bengaluru Metro Expansion Update";
        a6.author = "Kiran Kumar";
        a6.wordCount = 700;
        n6.article = a6;
        n6.getNewsPaperDetails();

        NewsPaper n7 = new NewsPaper();
        n7.paperId = 107;
        n7.publicationName = "The Guardian";
        n7.language = "English";
        Article a7 = new Article();
        a7.headline = "Global Economic Shift in 2026";
        a7.author = "Robert Fox";
        a7.wordCount = 1100;
        n7.article = a7;
        n7.getNewsPaperDetails();

        NewsPaper n8 = new NewsPaper();
        n8.paperId = 108;
        n8.publicationName = "Mainichi Shimbun";
        n8.language = "Japanese";
        Article a8 = new Article();
        a8.headline = "Advancements in Robotics in Tokyo";
        a8.author = "Kenji Tanaka";
        a8.wordCount = 800;
        n8.article = a8;
        n8.getNewsPaperDetails();

        NewsPaper n9 = new NewsPaper();
        n9.paperId = 109;
        n9.publicationName = "The Wall Street Journal";
        n9.language = "English";
        Article a9 = new Article();
        a9.headline = "Stock Market Reaches Record High";
        a9.author = "David Miller";
        a9.wordCount = 1300;
        n9.article = a9;
        n9.getNewsPaperDetails();

        NewsPaper n10 = new NewsPaper();
        n10.paperId = 110;
        n10.publicationName = "El País";
        n10.language = "Spanish";
        Article a10 = new Article();
        a10.headline = "Cultural Festival Begins in Madrid";
        a10.author = "Elena Torres";
        a10.wordCount = 550;
        n10.article = a10;
        n10.getNewsPaperDetails();

        NewsPaper n11 = new NewsPaper();
        n11.paperId = 111;
        n11.publicationName = "The Straits Times";
        n11.language = "English";
        Article a11 = new Article();
        a11.headline = "Singapore Increases R&D Funding";
        a11.author = "Lee Wei";
        a11.wordCount = 720;
        n11.article = a11;
        n11.getNewsPaperDetails();

        NewsPaper n12 = new NewsPaper();
        n12.paperId = 112;
        n12.publicationName = "The Sydney Morning Herald";
        n12.language = "English";
        Article a12 = new Article();
        a12.headline = "Great Barrier Reef Recovery Noted";
        a12.author = "Chloe Brown";
        a12.wordCount = 1050;
        n12.article = a12;
        n12.getNewsPaperDetails();

        NewsPaper n13 = new NewsPaper();
        n13.paperId = 113;
        n13.publicationName = "Al Jazeera";
        n13.language = "Arabic";
        Article a13 = new Article();
        a13.headline = "Renewable Energy Projects in Middle East";
        a13.author = "Omar Hassan";
        a13.wordCount = 900;
        n13.article = a13;
        n13.getNewsPaperDetails();

        NewsPaper n14 = new NewsPaper();
        n14.paperId = 114;
        n14.publicationName = "China Daily";
        n14.language = "Chinese";
        Article a14 = new Article();
        a14.headline = "AI Ethics Board Established";
        a14.author = "Zhang Wei";
        a14.wordCount = 1400;
        n14.article = a14;
        n14.getNewsPaperDetails();

        NewsPaper n15 = new NewsPaper();
        n15.paperId = 115;
        n15.publicationName = "Toronto Star";
        n15.language = "English";
        Article a15 = new Article();
        a15.headline = "Affordable Housing Plan Released";
        a15.author = "Emily Clark";
        a15.wordCount = 880;
        n15.article = a15;
        n15.getNewsPaperDetails();

        NewsPaper n16 = new NewsPaper();
        n16.paperId = 116;
        n16.publicationName = "Die Zeit";
        n16.language = "German";
        Article a16 = new Article();
        a16.headline = "German Engineering Hits New Milestone";
        a16.author = "Hans Schmidt";
        a16.wordCount = 1250;
        n16.article = a16;
        n16.getNewsPaperDetails();

        NewsPaper n17 = new NewsPaper();
        n17.paperId = 117;
        n17.publicationName = "The Irish Times";
        n17.language = "English";
        Article a17 = new Article();
        a17.headline = "Dublin Becomes Europe's Tech Hub";
        a17.author = "Niamh O'Brien";
        a17.wordCount = 970;
        n17.article = a17;
        n17.getNewsPaperDetails();

        NewsPaper n18 = new NewsPaper();
        n18.paperId = 118;
        n18.publicationName = "Kompas";
        n18.language = "Indonesian";
        Article a18 = new Article();
        a18.headline = "Jakarta's Sustainable City Vision";
        a18.author = "Budi Santoso";
        a18.wordCount = 680;
        n18.article = a18;
        n18.getNewsPaperDetails();

        NewsPaper n19 = new NewsPaper();
        n19.paperId = 119;
        n19.publicationName = "Financial Times";
        n19.language = "English";
        Article a19 = new Article();
        a19.headline = "Interest Rates Stabilize Across Europe";
        a19.author = "George Wright";
        a19.wordCount = 1150;
        n19.article = a19;
        n19.getNewsPaperDetails();

        NewsPaper n20 = new NewsPaper();
        n20.paperId = 120;
        n20.publicationName = "South China Morning Post";
        n20.language = "English";
        Article a20 = new Article();
        a20.headline = "Hong Kong’s Digital Art Scene Booms";
        a20.author = "Natalie Wong";
        a20.wordCount = 820;
        n20.article = a20;
        n20.getNewsPaperDetails();
    }
}