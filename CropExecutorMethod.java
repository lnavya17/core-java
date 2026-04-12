class CropExecutorMethod {
    public static void main(String[] args) {

        Season season = new Season();
        season.name = "Kharif";
        season.durationMonths = 4;
        season.avgTemperature = 30.5;
        season.rainfall = 200.0;
        season.region = "India";
        season.isHarvestSeason = false;

        Crop crop = new Crop();
        crop.addSeason(season);

        crop.getSeason();
    }
}