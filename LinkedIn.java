class LinkedIn {
    int userId;
    String accountType;
    String lastActive;
    Profile profile;

    public void getLinkedInDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Membership: " + accountType);
        System.out.println("Last Seen: " + lastActive);
        System.out.println("--- Professional Profile ---");
        this.profile.getProfileDetails();
        System.out.println("================================");
    }
}