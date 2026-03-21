class Application {
    String appName;
    String version;
    double sizeInMB;
	
	public Application(String appName, String version, double sizeInMB){
		this.appName = appName;
		this.version = version;
		this.sizeInMB = sizeInMB;
	}

    public void getAppDetails() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Size: " + sizeInMB + " MB");
    }
}