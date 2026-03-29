class TravelAgencyExecutor {
    public static void main(String[] args) {

        TravelAgency t = new TravelAgency();

        t.addPlace("Paris");
        t.addPlace("London");
        t.addPlace("New York");
        t.addPlace("Dubai");
        t.addPlace("Singapore");
        t.addPlace("Bali");
        t.addPlace("Maldives");
        t.addPlace("Tokyo");
        t.addPlace("Sydney");
        t.addPlace("Rome");
        t.addPlace("Barcelona");
        t.addPlace("Bangkok");
        t.addPlace("Istanbul");
        t.addPlace("Amsterdam");
        t.addPlace("Zurich");
        t.addPlace("Cape Town");
        t.addPlace("Los Angeles");

        System.out.println("All Places:");
        t.getPlaces();

        int i = 5;
        String place = t.getPlaceByIndex(i);
        System.out.println("Place at index " + i + " is: " + place);

        String name = "Paris";
        int index = t.getIndexByPlace(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating place...");
        boolean isUpdated = t.updatePlace("Paris", "Paris, France");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        t.getPlaces();

        System.out.println("Deleting place...");
        boolean isDeleted = t.deletePlace("Dubai");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        t.getPlaces();
    }
}