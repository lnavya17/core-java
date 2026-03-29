class State {
    private String highwayNames[] = new String[9];
    int index;

    public boolean addHighway(String highway) {
        boolean isAdded = false;

        if (highway != null && !highway.isEmpty()) {
            highwayNames[index++] = highway;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getHighways() {
        for (String h : highwayNames) {
            if (h != null) {
                System.out.println(h);
            }
        }
    }

    public String getHighwayByIndex(int index) {
        String highway = null;

        if (index < highwayNames.length) {
            highway = highwayNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return highway;
    }

    public int getIndexByHighway(String highway) {
        int indexValue = 0;

        for (String h : highwayNames) {
            if (highway != null && !highway.isEmpty()) {
                if (highway != h) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid highway: " + highway);
            }
        }

        return indexValue;
    }

    public boolean updateHighway(String existingHighway, String updatedHighway) {
        boolean isUpdated = false;

        for (int i = 0; i < highwayNames.length; i++) {
            if (updatedHighway != null && !updatedHighway.isEmpty()) {
                if (highwayNames[i] == existingHighway) {
                    highwayNames[i] = updatedHighway;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating highway");
            }
        }

        if (!isUpdated) {
            System.out.println("Highway not found in array");
        }

        return isUpdated;
    }

    public boolean deleteHighway(String highwayToDelete) {
        boolean isDeleted = false;

        if (highwayToDelete != null && !highwayToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (highwayNames[i] != null && highwayNames[i].equals(highwayToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        highwayNames[j] = highwayNames[j + 1];
                    }
                    highwayNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Highway not found: " + highwayToDelete);
            }

        } else {
            System.out.println("Invalid highway: " + highwayToDelete);
        }

        return isDeleted;
    }
}