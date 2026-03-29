class AirAsiaExecutor {
    public static void main(String[] args) {

        AirAsia aManage = new AirAsia();

        aManage.addPassenger("Rahul Sharma");
        aManage.addPassenger("Ananya Reddy");
        aManage.addPassenger("Arjun Mehta");
        aManage.addPassenger("Sneha Iyer");
        aManage.addPassenger("Kiran Kumar");
        aManage.addPassenger("Priya Nair");
        aManage.addPassenger("Rohit Verma");
        aManage.addPassenger("Neha Gupta");
        aManage.addPassenger("Amit Patel");
        aManage.addPassenger("Pooja Singh");
        aManage.addPassenger("Vikram Joshi");
        aManage.addPassenger("Divya Shetty");
        aManage.addPassenger("Suresh Babu");
        aManage.addPassenger("Meena Krishnan");
        aManage.addPassenger("Nikhil Jain");
        aManage.addPassenger("Kavya Nair");
        aManage.addPassenger("Manish Agarwal");
        aManage.addPassenger("Deepika Rao");
        aManage.addPassenger("Rakesh Yadav");
        aManage.addPassenger("Swathi R");
        aManage.addPassenger("Abhishek Das");
        aManage.addPassenger("Shreya Kulkarni");
        aManage.addPassenger("Gaurav Mishra");
        aManage.addPassenger("Tanvi Shah");
        aManage.addPassenger("Harish Gowda");
        aManage.addPassenger("Lakshmi Devi");
        aManage.addPassenger("Sunil Chandra");
        aManage.addPassenger("Asha Menon");
        aManage.addPassenger("Karthik Reddy");
        aManage.addPassenger("Preeti Malhotra");

        System.out.println("All Passengers:");
        aManage.getPassengers();

        int i = 10;
        String passenger = aManage.getPassengerByIndex(i);
        System.out.println("Passenger at index " + i + " is: " + passenger);

        String name = "Rahul Sharma";
        int index = aManage.getIndexByPassenger(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating passenger...");
        boolean isUpdated = aManage.updatePassenger("Rahul Sharma", "Rahul S");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        aManage.getPassengers();

        System.out.println("Deleting passenger...");
        boolean isDeleted = aManage.deletePassenger("Pooja Singh");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        aManage.getPassengers();
    }
}