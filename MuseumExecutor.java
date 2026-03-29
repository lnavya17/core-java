class MuseumExecutor {
    public static void main(String[] args) {

        Museum m = new Museum();

        m.addMonument("Taj Mahal");
        m.addMonument("Qutub Minar");
        m.addMonument("Red Fort");
        m.addMonument("Hampi");
        m.addMonument("Ajanta Caves");
        m.addMonument("Ellora Caves");
        m.addMonument("Mysore Palace");
        m.addMonument("Gateway of India");
        m.addMonument("Charminar");
        m.addMonument("India Gate");
        m.addMonument("Konark Sun Temple");
        m.addMonument("Khajuraho Temples");
        m.addMonument("Sanchi Stupa");
        m.addMonument("Golden Temple");
        m.addMonument("Meenakshi Temple");
        m.addMonument("Lotus Temple");

        System.out.println("All Monuments:");
        m.getMonuments();

        int i = 6;
        String monument = m.getMonumentByIndex(i);
        System.out.println("Monument at index " + i + " is: " + monument);

        String name = "Taj Mahal";
        int index = m.getIndexByMonument(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating monument...");
        boolean isUpdated = m.updateMonument("Taj Mahal", "Taj Mahal (Agra)");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        m.getMonuments();

        System.out.println("Deleting monument...");
        boolean isDeleted = m.deleteMonument("Hampi");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        m.getMonuments();
    }
}