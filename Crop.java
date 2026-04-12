class Crop {
    int cropId;
    Season season;

    Crop() {}

    Crop(int cropId, Season season) {
        System.out.println("Constructor is started");
        this.cropId = cropId;
        this.season = season;
        System.out.println("Constructor is ended");
    }

    public boolean addSeason(Season season) {
        boolean isSeasonAdded = false;
        System.out.println("Add Season Method started:");
        this.season = season;
        isSeasonAdded = true;
        System.out.println("Add Season Method ended:");
        return isSeasonAdded;
    }

    public void getSeason() {
        System.out.println("Season info:");
        System.out.println("Season Name: " + season.name);
        System.out.println("Duration (months): " + season.durationMonths);
        System.out.println("Average Temperature: " + season.avgTemperature);
        System.out.println("Rainfall: " + season.rainfall);
        System.out.println("Suitable Region: " + season.region);
        System.out.println("Is Harvest Season: " + season.isHarvestSeason);
    }
}