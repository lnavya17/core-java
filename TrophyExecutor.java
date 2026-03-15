public class TrophyExecutor {
    public static void main(String[] args) {

        Trophy t1 = new Trophy("FIFA World Cup", "18-carat Gold", 6.1, 36.5, 2022, "Argentina", "FIFA World Cup", false, 20000000.0, "Stabilimento Artistico Bertoni", "Malachite", true, 0, "Gold", true, 13.0, "FIFA Museum", true, 1, "Icon of global football");
        Trophy t2 = new Trophy("Wimbledon Men's Trophy", "Silver Gilt", 3.5, 47.0, 2023, "Carlos Alcaraz", "Wimbledon", true, 15000.0, "Unknown", "Silver", true, 2, "Gold", true, 19.0, "All England Club", true, 2, "Oldest tennis championship trophy");
        Trophy t3 = new Trophy("Vince Lombardi Trophy", "Sterling Silver", 3.2, 56.0, 2024, "Kansas City Chiefs", "Super Bowl LVIII", false, 50000.0, "Tiffany & Co.", "Silver", true, 0, "Silver", false, 15.0, "Team Headquarters", false, 1, "Top prize in American Football");
        Trophy t4 = new Trophy("Stanley Cup", "Silver and Nickel Alloy", 15.5, 89.5, 2023, "Vegas Golden Knights", "NHL", false, 650000.0, "Silversmiths", "Silver", true, 2, "Silver", true, 43.0, "Hockey Hall of Fame", false, 4, "Oldest professional sports trophy in North America");
        Trophy t5 = new Trophy("The Ashes Urn", "Terracotta", 0.15, 11.0, 2023, "Australia", "The Ashes", false, 5000.0, "Unknown", "Wood", false, 2, "Brown", true, 5.0, "Lord's Cricket Ground", true, 0, "Symbol of England-Australia cricket rivalry");
        Trophy t6 = new Trophy("Olympic Gold Medal", "Silver with Gold Plating", 0.55, 1.0, 2024, "Noah Lyles", "Paris Olympics 100m", true, 900.0, "Monnaie de Paris", "N/A", true, 0, "Gold", false, 8.5, "Private Collection", false, 0, "Highest achievement in Olympic sports");
        Trophy t7 = new Trophy("The Oscars", "Britannium", 3.8, 34.0, 2024, "Cillian Murphy", "Academy Awards", true, 400.0, "Epner Technology", "Black Marble", true, 0, "Gold", false, 13.0, "Private Home", false, 1, "Most prestigious film award");
        Trophy t8 = new Trophy("Larry O'Brien Trophy", "Sterling Silver", 7.0, 61.0, 2023, "Denver Nuggets", "NBA", true, 13500.0, "Tiffany & Co.", "Silver", true, 0, "Gold", false, 25.0, "Team Facility", false, 1, "NBA Championship symbol");
        Trophy t9 = new Trophy("Spelling Bee Trophy", "Glass", 2.0, 30.0, 2023, "Dev Shah", "Scripps National Spelling Bee", false, 200.0, "Glass Works", "Wood", true, 0, "Clear", false, 10.0, "Personal Library", true, 0, "Academic excellence award");
        Trophy t10 = new Trophy("Claret Jug", "Silver", 2.4, 14.5, 2023, "Brian Harman", "The Open Championship", false, 25000.0, "Mackay Cunningham & Co", "Silver", true, 1, "Silver", true, 12.0, "R&A Clubhouse", true, 2, "Iconic golf championship trophy");

        t1.display();
        t2.display();
        t3.display();
        t4.display();
        t5.display();
        t6.display();
        t7.display();
        t8.display();
        t9.display();
        t10.display();
    }
}