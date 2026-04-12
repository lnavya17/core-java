class FreeBusTravelExecutorMethod {
    public static void main(String[] args) {

        Aadhaar aadhaar = new Aadhaar();
        aadhaar.name = "Navya";
        aadhaar.aadhaarNumber = 123456789012L;
        aadhaar.dob = "01-01-2002";
        aadhaar.address = "Bangalore";
        aadhaar.mobile = 9876543210L;
        aadhaar.isVerified = true;

        FreeBusTravel travel = new FreeBusTravel();
        travel.addAadhaar(aadhaar);

        travel.getAadhaar();
    }
}