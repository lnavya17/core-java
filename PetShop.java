class PetShop {
    private String petAccessories[] = new String[20];
    int index;

    public boolean addAccessory(String accessory) {
        boolean isAdded = false;

        if (accessory != null && !accessory.isEmpty()) {
            petAccessories[index++] = accessory;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getAccessories() {
        for (String a : petAccessories) {
            if (a != null) {
                System.out.println(a);
            }
        }
    }

    public String getAccessoryByIndex(int index) {
        String accessory = null;

        if (index < petAccessories.length) {
            accessory = petAccessories[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return accessory;
    }

    public int getIndexByAccessory(String accessory) {
        int indexValue = 0;

        for (String a : petAccessories) {
            if (accessory != null && !accessory.isEmpty()) {
                if (accessory != a) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid accessory: " + accessory);
            }
        }

        return indexValue;
    }

    public boolean updateAccessory(String existingAccessory, String updatedAccessory) {
        boolean isUpdated = false;

        for (int i = 0; i < petAccessories.length; i++) {
            if (updatedAccessory != null && !updatedAccessory.isEmpty()) {
                if (petAccessories[i] == existingAccessory) {
                    petAccessories[i] = updatedAccessory;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating accessory");
            }
        }

        if (!isUpdated) {
            System.out.println("Accessory not found in array");
        }

        return isUpdated;
    }

    public boolean deleteAccessory(String accessoryToDelete) {
        boolean isDeleted = false;

        if (accessoryToDelete != null && !accessoryToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (petAccessories[i] != null && petAccessories[i].equals(accessoryToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        petAccessories[j] = petAccessories[j + 1];
                    }
                    petAccessories[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Accessory not found: " + accessoryToDelete);
            }

        } else {
            System.out.println("Invalid accessory: " + accessoryToDelete);
        }

        return isDeleted;
    }
}