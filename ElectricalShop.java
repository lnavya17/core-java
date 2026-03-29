class ElectricalShop {
    private String appliancesName[] = new String[20];
    int index;

    public boolean addAppliance(String appliance) {
        boolean isApplianceAdded = false;

        if (appliance != null && !appliance.isEmpty()) {
            appliancesName[index++] = appliance;
            isApplianceAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isApplianceAdded;
    }

    public void getAppliances() {
        for (String appliance : appliancesName) {
            if (appliance != null) {
                System.out.println(appliance);
            }
        }
    }

    public String getApplianceByIndex(int index) {
        String appliance = null;

        if (index < appliancesName.length) {
            appliance = appliancesName[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return appliance;
    }

    public int getIndexByAppliance(String appliance) {
        int indexValue = 0;

        for (String app : appliancesName) {
            if (appliance != null && !appliance.isEmpty()) {
                if (appliance != app) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid appliance: " + appliance);
            }
        }

        return indexValue;
    }

    public boolean updateAppliance(String existingAppliance, String updatedAppliance) {
        boolean isUpdated = false;

        for (int i = 0; i < appliancesName.length; i++) {
            if (updatedAppliance != null && !updatedAppliance.isEmpty()) {
                if (appliancesName[i] == existingAppliance) {
                    appliancesName[i] = updatedAppliance;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating appliance");
            }
        }

        if (!isUpdated) {
            System.out.println("Appliance not found in array");
        }

        return isUpdated;
    }

    public boolean deleteAppliance(String applianceToDelete) {
        boolean isDeleted = false;

        if (applianceToDelete != null && !applianceToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (appliancesName[i] != null && appliancesName[i].equals(applianceToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        appliancesName[j] = appliancesName[j + 1];
                    }
                    appliancesName[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Appliance not found: " + applianceToDelete);
            }

        } else {
            System.out.println("Invalid appliance: " + applianceToDelete);
        }

        return isDeleted;
    }
}