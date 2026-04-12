class WeatherExecutorMethod {
    public static void main(String[] args) {

        Climate climate = new Climate();
        climate.temperature = 28.5;
        climate.humidity = 65;
        climate.windSpeed = 12.3;
        climate.condition = "Sunny";
        climate.rainfall = 2.5;
        climate.season = "Summer";

        Weather weather = new Weather();
        weather.addClimate(climate);

        weather.getClimate();
    }
}