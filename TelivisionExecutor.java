class TelivisionExecutor {
    public static void main(String[] teli) {

        Telivision telivision = new Telivision();

        telivision.addChannel("Star Plus");
        telivision.addChannel("Colors Tv");
        telivision.addChannel("Zee Tv");
        telivision.addChannel("Sony Entertainment Television");
        telivision.addChannel("Sony SAB");
        telivision.addChannel("&TV");
        telivision.addChannel("Colors Infinity");
        telivision.addChannel("Star World");
        telivision.addChannel("Star Gold");
        telivision.addChannel("Zee Cinema");
        telivision.addChannel("Sony Max");
        telivision.addChannel("&flix");
        telivision.addChannel("Movies Now");
        telivision.addChannel("Aaj Tak");
        telivision.addChannel("Times Now");
        telivision.addChannel("NDTV 24x7");
        telivision.addChannel("Discovery Channel");

        System.out.println("All Channels:");
        telivision.getChannel();

        int i = 8;
        String channel = telivision.getChannelByIndex(i);
        System.out.println("Channel at index " + i + " is: " + channel);

        String name = "Zee Tv";
        int index = telivision.getIndexByChannel(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating channel...");
        boolean isUpdated = telivision.updateChannel("Zee Tv", "Zee TV HD");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        telivision.getChannel();

        System.out.println("Deleting channel...");
        boolean isDeleted = telivision.deleteChannel("Aaj Tak");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        telivision.getChannel();
    }
}