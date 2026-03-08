class DslrLens {
    int lensId;
    String brand;
    String focalLength;
    double maxAperture;
    String mountType;
    int filterSizeMm;
    int elementCount;
    int groupCount;
    double minimumFocusDistanceMeters;
    boolean hasAutofocus;
    boolean hasImageStabilization;
    String lensType;
    double weightGrams;
    double price;
    boolean isFullFrameCompatible;
    String coatingType;
    int diaphragmBlades;
    boolean isMacro;
    String color;
    double userRating;

    DslrLens() {
        System.out.println("DslrLens constructor invoked");
    }
}