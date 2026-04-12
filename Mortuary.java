class Mortuary {
    int mortuaryId;
    DeadBody deadBody;

    Mortuary() {}

    Mortuary(int mortuaryId, DeadBody deadBody) {
        System.out.println("Constructor is started");
        this.mortuaryId = mortuaryId;
        this.deadBody = deadBody;
        System.out.println("Constructor is ended");
    }

    public boolean addDeadBody(DeadBody deadBody) {
        boolean isDeadBodyAdded = false;
        System.out.println("Add DeadBody Method started:");
        this.deadBody = deadBody;
        isDeadBodyAdded = true;
        System.out.println("Add DeadBody Method ended:");
        return isDeadBodyAdded;
    }

    public void getDeadBody() {
        System.out.println("DeadBody info:");
        System.out.println("Name: " + deadBody.name);
        System.out.println("Body ID: " + deadBody.bodyId);
        System.out.println("Age: " + deadBody.age);
        System.out.println("Gender: " + deadBody.gender);
        System.out.println("Cause of Death: " + deadBody.causeOfDeath);
        System.out.println("Date of Death: " + deadBody.dateOfDeath);
    }
}