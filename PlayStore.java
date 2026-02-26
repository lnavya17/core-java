class PlayStore {

    static String appName;
    static String version;
    static String developer;
    static double rating;
    static int downloadCount;
    static int fileSize;
    static String category;
    static String lastUpdate;
    static String ageRating;

    public static boolean createApp(String name, String ver, String dev, double rate, int downloads, int size, String cat, String update, String age) {

        boolean isAppCreated = false;

        boolean isNameValid = false;
        boolean isVersionValid = false;
        boolean isDeveloperValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isSizeValid = false;
        boolean isCategoryValid = false;
        boolean isUpdateValid = false;
        boolean isAgeValid = false;

        if (name != null && !name.isEmpty()) {
            appName = name;
            System.out.println("App Name is valid");
            isNameValid = true;
        }

        if (ver != null && !ver.isEmpty()) {
            version = ver;
            System.out.println("Version is valid");
            isVersionValid = true;
        }

        if (dev != null && !dev.isEmpty()) {
            developer = dev;
            System.out.println("Developer is valid");
            isDeveloperValid = true;
        }

        if (rate > 0.0 && rate <= 5.0) {
            rating = rate;
            System.out.println("Rating is valid");
            isRatingValid = true;
        }

        if (downloads >= 0) {
            downloadCount = downloads;
            System.out.println("Download count is valid");
            isDownloadsValid = true;
        }

        if (size > 0) {
            fileSize = size;
            System.out.println("File size is valid");
            isSizeValid = true;
        }

        if (cat != null && !cat.isEmpty()) {
            category = cat;
            System.out.println("Category is valid");
            isCategoryValid = true;
        }

        if (update != null && !update.isEmpty()) {
            lastUpdate = update;
            System.out.println("Last update date is valid");
            isUpdateValid = true;
        }

        if (age != null && !age.isEmpty()) {
            ageRating = age;
            System.out.println("Age rating is valid");
            isAgeValid = true;
        }

        if (isNameValid==true && isVersionValid==true && isDeveloperValid==true && isRatingValid==true && isDownloadsValid==true && isSizeValid==true && isCategoryValid==true && isUpdateValid==true && isAgeValid==true) {
            isAppCreated = true;
            System.out.println("--- App Registered Successfully ---");
        } else {
            System.out.println("--- App Registration Failed ---");
        }

        return isAppCreated;
    }

    public static void getAppDetails() {
        System.out.println("\n--- Play Store App Details ---");
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Developer: " + developer);
        System.out.println("Rating: " + rating + " Stars");
        System.out.println("Downloads: " + downloadCount);
        System.out.println("Size: " + fileSize + " MB");
        System.out.println("Category: " + category);
        System.out.println("Last Updated: " + lastUpdate);
        System.out.println("Age Rating: " + ageRating);
    }
}