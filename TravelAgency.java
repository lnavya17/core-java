class TravelAgency {
    private String places[] = new String[17];
    int index;

    public boolean addPlace(String place) {
        boolean isAdded = false;

        if (place != null && !place.isEmpty()) {
            places[index++] = place;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getPlaces() {
        for (String p : places) {
            if (p != null) {
                System.out.println(p);
            }
        }
    }

    public String getPlaceByIndex(int index) {
        String place = null;

        if (index < places.length) {
            place = places[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return place;
    }

    public int getIndexByPlace(String place) {
        int indexValue = 0;

        for (String p : places) {
            if (place != null && !place.isEmpty()) {
                if (place != p) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid place: " + place);
            }
        }

        return indexValue;
    }

    public boolean updatePlace(String existingPlace, String updatedPlace) {
        boolean isUpdated = false;

        for (int i = 0; i < places.length; i++) {
            if (updatedPlace != null && !updatedPlace.isEmpty()) {
                if (places[i] == existingPlace) {
                    places[i] = updatedPlace;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating place");
            }
        }

        if (!isUpdated) {
            System.out.println("Place not found in array");
        }

        return isUpdated;
    }

    public boolean deletePlace(String placeToDelete) {
        boolean isDeleted = false;

        if (placeToDelete != null && !placeToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (places[i] != null && places[i].equals(placeToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        places[j] = places[j + 1];
                    }
                    places[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Place not found: " + placeToDelete);
            }

        } else {
            System.out.println("Invalid place: " + placeToDelete);
        }

        return isDeleted;
    }
}