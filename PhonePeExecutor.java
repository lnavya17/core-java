class PhonePeExecutor {
    public static void main(String[] phone) {

        PhonePe phonePe = new PhonePe();

        phonePe.addInsurance("Star Health and Allied Insurance");
        phonePe.addInsurance("Care Health Insurance");
        phonePe.addInsurance("HDFC ERGO");
        phonePe.addInsurance("Bajaj Allianz");
        phonePe.addInsurance("Bajaj Allianz General Insurance");
        phonePe.addInsurance("ACKO General Insurance");
        phonePe.addInsurance("Kotak General Insurance");
        phonePe.addInsurance("Reliance General Insurance");
        phonePe.addInsurance("United India Insurance");
        phonePe.addInsurance("HDFC Life");
        phonePe.addInsurance("Tata AIA");
        phonePe.addInsurance("Bajaj Allianz Life");
        phonePe.addInsurance("Iffco Tokio Health Insurance");
        phonePe.addInsurance("Future Generali Health Insurance");
        phonePe.addInsurance("New India Health Insurance");
        phonePe.addInsurance("Universal Sompo Health Insurance");
        phonePe.addInsurance("Bharti AXA Health Insurance");
        phonePe.addInsurance("Max Life Insurance");
        phonePe.addInsurance("ICICI Prudential Life Insurance");
        phonePe.addInsurance("SBI Life Insurance");
        phonePe.addInsurance("PNB MetLife India Insurance");
        phonePe.addInsurance("Aditya Birla Sun Life Insurance");
        phonePe.addInsurance("Canara HSBC OBC Life Insurance");
        phonePe.addInsurance("IndiaFirst Life Insurance");
        phonePe.addInsurance("Aegon Life Insurance");
        phonePe.addInsurance("Edelweiss Tokio Life Insurance");
        phonePe.addInsurance("Tata AIA Life Insurance");

        System.out.println("All Insurance Providers:");
        phonePe.getInsurance();

        int i = 10;
        String insurance = phonePe.getInsuranceByIndex(i);
        System.out.println("Insurance at index " + i + " is: " + insurance);

        String name = "HDFC Life";
        int index = phonePe.getIndexByInsurance(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating insurance...");
        boolean isUpdated = phonePe.updateInsurance("HDFC Life", "HDFC Life Premium");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        phonePe.getInsurance();

        System.out.println("Deleting insurance...");
        boolean isDeleted = phonePe.deleteInsurance("ACKO General Insurance");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        phonePe.getInsurance();
    }
}