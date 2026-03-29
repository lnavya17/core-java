class Museum {
    private String historicalMonuments[] = new String[16];
    int index;

    public boolean addMonument(String monument) {
        boolean isAdded = false;

        if (monument != null && !monument.isEmpty()) {
            historicalMonuments[index++] = monument;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getMonuments() {
        for (String m : historicalMonuments) {
            if (m != null) {
                System.out.println(m);
            }
        }
    }

    public String getMonumentByIndex(int index) {
        String monument = null;

        if (index < historicalMonuments.length) {
            monument = historicalMonuments[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return monument;
    }

    public int getIndexByMonument(String monument) {
        int indexValue = 0;

        for (String m : historicalMonuments) {
            if (monument != null && !monument.isEmpty()) {
                if (monument != m) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid monument: " + monument);
            }
        }

        return indexValue;
    }

    public boolean updateMonument(String existingMonument, String updatedMonument) {
        boolean isUpdated = false;

        for (int i = 0; i < historicalMonuments.length; i++) {
            if (updatedMonument != null && !updatedMonument.isEmpty()) {
                if (historicalMonuments[i] == existingMonument) {
                    historicalMonuments[i] = updatedMonument;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating monument");
            }
        }

        if (!isUpdated) {
            System.out.println("Monument not found in array");
        }

        return isUpdated;
    }

    public boolean deleteMonument(String monumentToDelete) {
        boolean isDeleted = false;

        if (monumentToDelete != null && !monumentToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (historicalMonuments[i] != null && historicalMonuments[i].equals(monumentToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        historicalMonuments[j] = historicalMonuments[j + 1];
                    }
                    historicalMonuments[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Monument not found: " + monumentToDelete);
            }

        } else {
            System.out.println("Invalid monument: " + monumentToDelete);
        }

        return isDeleted;
    }
}