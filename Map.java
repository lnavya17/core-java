class Map {
    String title;
    String scale;
    String projection;
    boolean isDigital;
    double width;
    double height;
    String region;
    int layerCount;
    String creator;
    int yearPublished;
    String colorScheme;
    boolean hasLegend;
    String fileFormat;
    double fileSizeMB;
    String coordinateSystem;
    int landmarkCount;
    boolean isTopographic;
    String language;
    double price;
    boolean isInteractive;

    Map(String title, String scale, String projection, boolean isDigital, double width, double height, String region, int layerCount, String creator, int yearPublished, String colorScheme, boolean hasLegend, String fileFormat, double fileSizeMB, String coordinateSystem, int landmarkCount, boolean isTopographic, String language, double price, boolean isInteractive) {
        this.title = title;
        this.scale = scale;
        this.projection = projection;
        this.isDigital = isDigital;
        this.width = width;
        this.height = height;
        this.region = region;
        this.layerCount = layerCount;
        this.creator = creator;
        this.yearPublished = yearPublished;
        this.colorScheme = colorScheme;
        this.hasLegend = hasLegend;
        this.fileFormat = fileFormat;
        this.fileSizeMB = fileSizeMB;
        this.coordinateSystem = coordinateSystem;
        this.landmarkCount = landmarkCount;
        this.isTopographic = isTopographic;
        this.language = language;
        this.price = price;
        this.isInteractive = isInteractive;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Scale: " + scale);
        System.out.println("Projection: " + projection);
        System.out.println("Is Digital: " + isDigital);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Region: " + region);
        System.out.println("Layer Count: " + layerCount);
        System.out.println("Creator: " + creator);
        System.out.println("Year Published: " + yearPublished);
        System.out.println("Color Scheme: " + colorScheme);
        System.out.println("Has Legend: " + hasLegend);
        System.out.println("File Format: " + fileFormat);
        System.out.println("File Size MB: " + fileSizeMB);
        System.out.println("Coordinate System: " + coordinateSystem);
        System.out.println("Landmark Count: " + landmarkCount);
        System.out.println("Is Topographic: " + isTopographic);
        System.out.println("Language: " + language);
        System.out.println("Price: " + price);
        System.out.println("Is Interactive: " + isInteractive);
		System.out.println("------------------------");
    }
}