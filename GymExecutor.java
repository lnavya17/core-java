class GymExecutor {
    public static void main(String[] gym) {

        Gym equip = new Gym();

        equip.addEquipment("Treadmill");
        equip.addEquipment("Dumbbells");
        equip.addEquipment("Squat Rack");
        equip.addEquipment("Exercise Bike");
        equip.addEquipment("Bench Press");
        equip.addEquipment("Lat Pulldown Machine");
        equip.addEquipment("Kettlebell");
        equip.addEquipment("Rowing Machine");
        equip.addEquipment("Elliptical");
        equip.addEquipment("Smith Machine");
        equip.addEquipment("Leg Press");
        equip.addEquipment("Resistance Band");
        equip.addEquipment("Cable Crossover");
        equip.addEquipment("Medicine Ball");
        equip.addEquipment("Battle Ropes");
        equip.addEquipment("Foam Roller");

        System.out.println("All Equipment:");
        equip.getEquipment();

        int i = 5;
        String equipment = equip.getEquipmentByIndex(i);
        System.out.println("Equipment at index " + i + " is: " + equipment);

        String name = "Treadmill";
        int index = equip.getIndexByEquipment(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating equipment...");
        boolean isUpdated = equip.updateEquipment("Treadmill", "Advanced Treadmill");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        equip.getEquipment();

        System.out.println("Deleting equipment...");
        boolean isDeleted = equip.deleteEquipment("Kettlebell");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        equip.getEquipment();
    }
}