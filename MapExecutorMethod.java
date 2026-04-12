class MapExecutorMethod {
    public static void main(String[] args) {

        Location location = new Location();
        location.placeName = "MG Road";
        location.latitude = 12.9756;
        location.longitude = 77.6050;
        location.city = "Bangalore";
        location.state = "Karnataka";
        location.country = "India";

        Map map = new Map();
        map.addLocation(location);

        map.getLocation();
    }
}