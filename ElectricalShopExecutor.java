class ElectricalShopExecutor {
    public static void main(String[] args) {

        ElectricalShop e = new ElectricalShop();

        e.addAppliance("Fan");
        e.addAppliance("Air Conditioner");
        e.addAppliance("Heater");
        e.addAppliance("Mixer Grinder");
        e.addAppliance("Induction Stove");
        e.addAppliance("Refrigerator");
        e.addAppliance("Washing Machine");
        e.addAppliance("Television");
        e.addAppliance("Microwave Oven");
        e.addAppliance("Water Purifier");
        e.addAppliance("Iron Box");
        e.addAppliance("Hair Dryer");
        e.addAppliance("Electric Kettle");
        e.addAppliance("Toaster");
        e.addAppliance("Juicer");
        e.addAppliance("Vacuum Cleaner");
        e.addAppliance("Dishwasher");
        e.addAppliance("Room Heater");
        e.addAppliance("LED Bulb");
        e.addAppliance("Tube Light");

        System.out.println("All Appliances:");
        e.getAppliances();

        int i = 7;
        String appliance = e.getApplianceByIndex(i);
        System.out.println("Appliance at index " + i + " is: " + appliance);

        String name = "Refrigerator";
        int index = e.getIndexByAppliance(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating appliance...");
        boolean isUpdated = e.updateAppliance("Refrigerator", "Double Door Refrigerator");
		System.out.println("Is updated:"+isUpdated);

        System.out.println("After Update:");
        e.getAppliances();

        System.out.println("Deleting appliance...");
        boolean isDeleted = e.deleteAppliance("Fan");
		System.out.println("Is deleted:"+isDeleted);

        System.out.println("After Deletion:");
        e.getAppliances();
    }
}