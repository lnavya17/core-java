class FreeBusTravel {
    int travelId;
    Aadhaar aadhaar;

    FreeBusTravel() {}

    FreeBusTravel(int travelId, Aadhaar aadhaar) {
        System.out.println("Constructor is started");
        this.travelId = travelId;
        this.aadhaar = aadhaar;
        System.out.println("Constructor is ended");
    }

    public boolean addAadhaar(Aadhaar aadhaar) {
        boolean isAadhaarAdded = false;
        System.out.println("Add Aadhaar Method started:");
        this.aadhaar = aadhaar;
        isAadhaarAdded = true;
        System.out.println("Add Aadhaar Method ended:");
        return isAadhaarAdded;
    }

    public void getAadhaar() {
        System.out.println("Aadhaar info:");
        System.out.println("Name: " + aadhaar.name);
        System.out.println("Aadhaar Number: " + aadhaar.aadhaarNumber);
        System.out.println("DOB: " + aadhaar.dob);
        System.out.println("Address: " + aadhaar.address);
        System.out.println("Mobile: " + aadhaar.mobile);
        System.out.println("Is Verified: " + aadhaar.isVerified);
    }
}