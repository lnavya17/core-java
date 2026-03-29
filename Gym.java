class Gym {
    private String gymEquipments[] = new String[16];
    int index;

    public boolean addEquipment(String equipment) {
        boolean isEquipmentAdd = false;

        if (equipment != null && !equipment.isEmpty()) {
            gymEquipments[index] = equipment;
            index++;
            isEquipmentAdd = true;
        } else {
            System.out.println("Enter valid value");
        }

        return isEquipmentAdd;
    }

    public void getEquipment() {
        for (String equipment : gymEquipments) {
            if (equipment != null) {
                System.out.println(equipment);
            }
        }
    }

    public String getEquipmentByIndex(int index) {
        String equipment = null;

        if (index < gymEquipments.length) {
            equipment = gymEquipments[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return equipment;
    }

    public int getIndexByEquipment(String equipment) {
        int indexValue = 0;

        for (String eq : gymEquipments) {
            if (equipment != null && !equipment.isEmpty()) {
                if (equipment != eq) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid equipment: " + equipment);
            }
        }

        return indexValue;
    }

    public boolean updateEquipment(String existingEquipment, String updatedEquipment) {
        boolean isUpdated = false;

        for (int i = 0; i < gymEquipments.length; i++) {
            if (updatedEquipment != null && !updatedEquipment.isEmpty()) {
                if (gymEquipments[i] == existingEquipment) {
                    gymEquipments[i] = updatedEquipment;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating equipment");
            }
        }

        if (!isUpdated) {
            System.out.println("Equipment not found in array");
        }

        return isUpdated;
    }

    public boolean deleteEquipment(String equipmentToDelete) {
        boolean isDeleted = false;

        if (equipmentToDelete != null && !equipmentToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (gymEquipments[i] != null && gymEquipments[i].equals(equipmentToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        gymEquipments[j] = gymEquipments[j + 1];
                    }
                    gymEquipments[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Equipment not found: " + equipmentToDelete);
            }

        } else {
            System.out.println("Invalid equipment: " + equipmentToDelete);
        }

        return isDeleted;
    }
}