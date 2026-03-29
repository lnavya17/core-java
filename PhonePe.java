class PhonePe {
    private String insuranceNames[] = new String[27];
    int index;

    public boolean addInsurance(String insurance) {
        boolean isInsuranceAdd = false;

        if (insurance != null && !insurance.isEmpty()) {
            insuranceNames[index] = insurance;
            index++;
            isInsuranceAdd = true;
        } else {
            System.out.println("Enter valid value");
        }

        return isInsuranceAdd;
    }

    public void getInsurance() {
        for (String insurance : insuranceNames) {
            if (insurance != null) {
                System.out.println(insurance);
            }
        }
    }

    public String getInsuranceByIndex(int index) {
        String insurance = null;

        if (index < insuranceNames.length) {
            insurance = insuranceNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return insurance;
    }

    public int getIndexByInsurance(String insurance) {
        int indexValue = 0;

        for (String ins : insuranceNames) {
            if (insurance != null && !insurance.isEmpty()) {
                if (insurance != ins) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid insurance: " + insurance);
            }
        }

        return indexValue;
    }

    public boolean updateInsurance(String existingInsurance, String updatedInsurance) {
        boolean isUpdated = false;

        for (int i = 0; i < insuranceNames.length; i++) {
            if (updatedInsurance != null && !updatedInsurance.isEmpty()) {
                if (insuranceNames[i] == existingInsurance) {
                    insuranceNames[i] = updatedInsurance;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating insurance");
            }
        }

        if (!isUpdated) {
            System.out.println("Insurance not found in array");
        }

        return isUpdated;
    }

    public boolean deleteInsurance(String insuranceToDelete) {
        boolean isDeleted = false;

        if (insuranceToDelete != null && !insuranceToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (insuranceNames[i] != null && insuranceNames[i].equals(insuranceToDelete)) {

                    for (int j = i; j < index - 1; j++) {
                        insuranceNames[j] = insuranceNames[j + 1];
                    }
                    insuranceNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }
            if (!isDeleted) {
                System.out.println("Insurance not found: " + insuranceToDelete);
            }
        } else {
            System.out.println("Invalid insurance: " + insuranceToDelete);
        }
        return isDeleted;
    }
}