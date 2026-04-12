class MortuaryExecutorMethod {
    public static void main(String[] args) {

        DeadBody deadBody = new DeadBody();
        deadBody.name = "Unknown";
        deadBody.bodyId = 1001;
        deadBody.age = 45;
        deadBody.gender = "Male";
        deadBody.causeOfDeath = "Accident";
        deadBody.dateOfDeath = "10-04-2026";

        Mortuary mortuary = new Mortuary();
        mortuary.addDeadBody(deadBody);

        mortuary.getDeadBody();
    }
}