class Universe {
    private String galaxies[] = new String[17];
    int index;

    public boolean addGalaxy(String galaxy) {
        boolean isAdded = false;

        if (galaxy != null && !galaxy.isEmpty()) {
            galaxies[index++] = galaxy;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getGalaxies() {
        for (String g : galaxies) {
            if (g != null) {
                System.out.println(g);
            }
        }
    }

    public String getGalaxyByIndex(int index) {
        String galaxy = null;

        if (index < galaxies.length) {
            galaxy = galaxies[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return galaxy;
    }

    public int getIndexByGalaxy(String galaxy) {
        int indexValue = 0;

        for (String g : galaxies) {
            if (galaxy != null && !galaxy.isEmpty()) {
                if (galaxy != g) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid galaxy: " + galaxy);
            }
        }

        return indexValue;
    }

    public boolean updateGalaxy(String existingGalaxy, String updatedGalaxy) {
        boolean isUpdated = false;

        for (int i = 0; i < galaxies.length; i++) {
            if (updatedGalaxy != null && !updatedGalaxy.isEmpty()) {
                if (galaxies[i] == existingGalaxy) {
                    galaxies[i] = updatedGalaxy;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating galaxy");
            }
        }

        if (!isUpdated) {
            System.out.println("Galaxy not found in array");
        }

        return isUpdated;
    }

    public boolean deleteGalaxy(String galaxyToDelete) {
        boolean isDeleted = false;

        if (galaxyToDelete != null && !galaxyToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (galaxies[i] != null && galaxies[i].equals(galaxyToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        galaxies[j] = galaxies[j + 1];
                    }
                    galaxies[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Galaxy not found: " + galaxyToDelete);
            }

        } else {
            System.out.println("Invalid galaxy: " + galaxyToDelete);
        }

        return isDeleted;
    }
}