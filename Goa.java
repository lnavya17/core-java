class Goa {
    private String beachNames[] = new String[19];
    int index;

    public boolean addBeach(String beach) {
        boolean isAdded = false;

        if (beach != null && !beach.isEmpty()) {
            beachNames[index++] = beach;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getBeaches() {
        for (String b : beachNames) {
            if (b != null) {
                System.out.println(b);
            }
        }
    }

    public String getBeachByIndex(int index) {
        String beach = null;

        if (index < beachNames.length) {
            beach = beachNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return beach;
    }

    public int getIndexByBeach(String beach) {
        int indexValue = 0;

        for (String b : beachNames) {
            if (beach != null && !beach.isEmpty()) {
                if (beach != b) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid beach: " + beach);
            }
        }

        return indexValue;
    }

    public boolean updateBeach(String existingBeach, String updatedBeach) {
        boolean isUpdated = false;

        for (int i = 0; i < beachNames.length; i++) {
            if (updatedBeach != null && !updatedBeach.isEmpty()) {
                if (beachNames[i] == existingBeach) {
                    beachNames[i] = updatedBeach;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating beach");
            }
        }

        if (!isUpdated) {
            System.out.println("Beach not found in array");
        }

        return isUpdated;
    }

    public boolean deleteBeach(String beachToDelete) {
        boolean isDeleted = false;

        if (beachToDelete != null && !beachToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (beachNames[i] != null && beachNames[i].equals(beachToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        beachNames[j] = beachNames[j + 1];
                    }
                    beachNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Beach not found: " + beachToDelete);
            }

        } else {
            System.out.println("Invalid beach: " + beachToDelete);
        }

        return isDeleted;
    }
}