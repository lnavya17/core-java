class Application {
    String appName;
    String version;
    double sizeInMB;

    public void getAppDetails() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Size: " + sizeInMB + " MB");
    }
}