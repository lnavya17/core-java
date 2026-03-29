class AirAsia {
    private String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String passenger) {
        boolean isAdded = false;

        if (passenger != null && !passenger.isEmpty()) {
            passengers[index++] = passenger;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getPassengers() {
        for (String p : passengers) {
            if (p != null) {
                System.out.println(p);
            }
        }
    }

    public String getPassengerByIndex(int index) {
        String passenger = null;

        if (index < passengers.length) {
            passenger = passengers[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return passenger;
    }

    public int getIndexByPassenger(String passenger) {
        int indexValue = 0;

        for (String p : passengers) {
            if (passenger != null && !passenger.isEmpty()) {
                if (passenger != p) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid passenger: " + passenger);
            }
        }

        return indexValue;
    }

    public boolean updatePassenger(String existingPassenger, String updatedPassenger) {
        boolean isUpdated = false;

        for (int i = 0; i < passengers.length; i++) {
            if (updatedPassenger != null && !updatedPassenger.isEmpty()) {
                if (passengers[i] == existingPassenger) {
                    passengers[i] = updatedPassenger;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating passenger");
            }
        }

        if (!isUpdated) {
            System.out.println("Passenger not found in array");
        }

        return isUpdated;
    }

    public boolean deletePassenger(String passengerToDelete) {
        boolean isDeleted = false;

        if (passengerToDelete != null && !passengerToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (passengers[i] != null && passengers[i].equals(passengerToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        passengers[j] = passengers[j + 1];
                    }
                    passengers[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Passenger not found: " + passengerToDelete);
            }

        } else {
            System.out.println("Invalid passenger: " + passengerToDelete);
        }

        return isDeleted;
    }
}