class ArchitectExecutor {
    public static void main(String[] args) {

        Architect a = new Architect();

        a.addDesign("Minimalist");
        a.addDesign("Modern");
        a.addDesign("Industrial");
        a.addDesign("Scandinavian");
        a.addDesign("Bohemian");
        a.addDesign("Traditional");
        a.addDesign("Rustic");
        a.addDesign("Contemporary");
        a.addDesign("Art Deco");
        a.addDesign("Mid-Century Modern");
        a.addDesign("Vintage");

        System.out.println("All Designs:");
        a.getDesigns();

        int i = 4;
        String design = a.getDesignByIndex(i);
        System.out.println("Design at index " + i + " is: " + design);

        String name = "Modern";
        int index = a.getIndexByDesign(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating design...");
        boolean isUpdated = a.updateDesign("Modern", "Modern Luxury");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        a.getDesigns();

        System.out.println("Deleting design...");
        boolean isDeleted = a.deleteDesign("Vintage");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        a.getDesigns();
    }
}