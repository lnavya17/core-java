class NetflixExecutor {
    public static void main(String[] net) {

        Netflix netflix = new Netflix();

        netflix.addSeries("Squid Game");
        netflix.addSeries("Stranger Things");
        netflix.addSeries("Money Heist");
        netflix.addSeries("Bridgerton");
        netflix.addSeries("Wednesday");
        netflix.addSeries("Dark");
        netflix.addSeries("The Witcher");
        netflix.addSeries("Lupin");
        netflix.addSeries("Narcos");
        netflix.addSeries("Ozark");
        netflix.addSeries("Sex Education");
        netflix.addSeries("The Crown");
        netflix.addSeries("Black Mirror");
        netflix.addSeries("Beef");
        netflix.addSeries("The Queen's Gambit");
        netflix.addSeries("Arcane");
        netflix.addSeries("All of Us Are Dead");
        netflix.addSeries("The Umbrella Academy");
        netflix.addSeries("You");

        System.out.println("All Web Series:");
        netflix.getSeries();

        int i = 17;
        String series = netflix.getWebSeriesByIndex(i);
        System.out.println("Web series at index " + i + " is: " + series);

        String name = "The Crown";
        int index = netflix.getIndexByWebSeries(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating series...");
        boolean isUpdated = netflix.updateSeriesName("You", "YOU Season 5");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        netflix.getSeries();

        System.out.println("Deleting series...");
        boolean isDeleted = netflix.deleteSeries("Dark");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        netflix.getSeries();
    }
}