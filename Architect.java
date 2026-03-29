class Architect {
    private String interiorDesignNames[] = new String[11];
    int index;

    public boolean addDesign(String design) {
        boolean isAdded = false;

        if (design != null && !design.isEmpty()) {
            interiorDesignNames[index++] = design;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getDesigns() {
        for (String d : interiorDesignNames) {
            if (d != null) {
                System.out.println(d);
            }
        }
    }

    public String getDesignByIndex(int index) {
        String design = null;

        if (index < interiorDesignNames.length) {
            design = interiorDesignNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return design;
    }

    public int getIndexByDesign(String design) {
        int indexValue = 0;

        for (String d : interiorDesignNames) {
            if (design != null && !design.isEmpty()) {
                if (design != d) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid design: " + design);
            }
        }

        return indexValue;
    }

    public boolean updateDesign(String existingDesign, String updatedDesign) {
        boolean isUpdated = false;

        for (int i = 0; i < interiorDesignNames.length; i++) {
            if (updatedDesign != null && !updatedDesign.isEmpty()) {
                if (interiorDesignNames[i] == existingDesign) {
                    interiorDesignNames[i] = updatedDesign;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating design");
            }
        }

        if (!isUpdated) {
            System.out.println("Design not found in array");
        }

        return isUpdated;
    }

    public boolean deleteDesign(String designToDelete) {
        boolean isDeleted = false;

        if (designToDelete != null && !designToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (interiorDesignNames[i] != null && interiorDesignNames[i].equals(designToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        interiorDesignNames[j] = interiorDesignNames[j + 1];
                    }
                    interiorDesignNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Design not found: " + designToDelete);
            }

        } else {
            System.out.println("Invalid design: " + designToDelete);
        }

        return isDeleted;
    }
}