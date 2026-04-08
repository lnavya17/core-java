class UberPortal {

    UberUserAccount users[] = new UberUserAccount[19];
    int index;

    public boolean createAccount(UberUserAccount user) {

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isPickupValid = false;
        boolean isDropValid = false;
        boolean isFareValid = false;

        if (user.getName() != null && !user.getName().isEmpty()) {
            isNameValid = true;
        }

        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            isEmailValid = true;
        }

        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            isPasswordValid = true;
        }

        if (user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()) {
            isConfirmValid = true;
        }

        if (user.getPhoneNumber() > 0) {
            isPhoneValid = true;
        }

        if (user.getPickupLocation() != null && !user.getPickupLocation().isEmpty()) {
            isPickupValid = true;
        }

        if (user.getDropLocation() != null && !user.getDropLocation().isEmpty()) {
            isDropValid = true;
        }

        if (user.getFareAmount() > 0) {
            isFareValid = true;
        }

        if (isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
            isPhoneValid && isPickupValid && isDropValid && isFareValid) {

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo() {
        System.out.println("List of Uber Users:");

        for (UberUserAccount user : users) {
            if (user != null) {
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Pickup: " + user.getPickupLocation());
                System.out.println("Drop: " + user.getDropLocation());
                System.out.println("Fare: " + user.getFareAmount());
            }
        }
    }
}