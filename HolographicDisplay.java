class HolographicDisplay {
    int unitId; 
	String tech; 
	double brightness; 
	int resolution; 
	String colorSpace;
    double frameRate; 
	String manufacturer; 
	int projectors; 
	double depth; 
	int angles;
    String model; 
	boolean is3D;

    HolographicDisplay(int unitId) { 
        this.unitId = unitId; 
        System.out.println("Unit ID: " + unitId);
    }
    HolographicDisplay(String tech) { 
        this.tech = tech; 
        System.out.println("Tech: " + tech);
    }
    HolographicDisplay(double brightness) { 
        this.brightness = brightness; 
        System.out.println("Brightness: " + brightness);
    }
    HolographicDisplay(int resolution, String colorSpace) { 
        this.resolution = resolution; this.colorSpace = colorSpace; 
        System.out.println("Resolution: " + resolution + " | ColorSpace: " + colorSpace);
    }
    HolographicDisplay(double frameRate, String manufacturer, int projectors) { 
        this.frameRate = frameRate; this.manufacturer = manufacturer; this.projectors = projectors; 
        System.out.println("FrameRate: " + frameRate + " | Manufacturer: " + manufacturer + " | Projectors: " + projectors);
    }
    HolographicDisplay(double depth, int angles) { 
        this.depth = depth; this.angles = angles; 
        System.out.println("Depth: " + depth + " | Angles: " + angles);
    }
    HolographicDisplay(String model, boolean is3D) { 
        this.model = model; this.is3D = is3D; 
        System.out.println("Model: " + model + " | is3D: " + is3D);
    }
}