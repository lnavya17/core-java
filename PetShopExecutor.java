class PetShopExecutor {
    public static void main(String[] args) {

        PetShop p = new PetShop();

        p.addAccessory("Dog Collar");
        p.addAccessory("Cat Toy");
        p.addAccessory("Bird Cage");
        p.addAccessory("Fish Tank");
        p.addAccessory("Pet Shampoo");
        p.addAccessory("Dog Food");
        p.addAccessory("Cat Food");
        p.addAccessory("Leash");
        p.addAccessory("Pet Bed");
        p.addAccessory("Nail Clipper");
        p.addAccessory("Brush");
        p.addAccessory("Aquarium Pump");
        p.addAccessory("Pet Carrier");
        p.addAccessory("Chew Toy");
        p.addAccessory("Food Bowl");
        p.addAccessory("Water Bowl");
        p.addAccessory("Pet Jacket");
        p.addAccessory("Litter Box");
        p.addAccessory("Training Pads");
        p.addAccessory("Pet Blanket");

        System.out.println("All Accessories:");
        p.getAccessories();

        int i = 6;
        String accessory = p.getAccessoryByIndex(i);
        System.out.println("Accessory at index " + i + " is: " + accessory);

        String name = "Dog Collar";
        int index = p.getIndexByAccessory(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating accessory...");
        boolean isUpdated = p.updateAccessory("Dog Collar", "Premium Dog Collar");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        p.getAccessories();

        System.out.println("Deleting accessory...");
        boolean isDeleted = p.deleteAccessory("Fish Tank");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        p.getAccessories();
    }
}