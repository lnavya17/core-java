public class MapExecutor {
    public static void main(String[] args) {

        Map m1 = new Map("World Political Map", "1:10,000,000", "Mercator", false, 120.0, 80.0, "Global", 1, "National Geographic", 2023, "Vibrant", true, "Paper", 0.0, "WGS84", 500, false, "English", 25.99, false);
        Map m2 = new Map("Himalayan Trekking Guide", "1:50,000", "UTM", true, 0.0, 0.0, "Nepal", 15, "Garmin", 2024, "Terrain", true, "GPX", 45.5, "WGS84", 120, true, "English", 15.00, true);
        Map m3 = new Map("Ancient Rome Reconstruction", "None", "Equirectangular", false, 60.0, 60.0, "Rome", 1, "History Dept", 2010, "Sepia", true, "Parchment", 0.0, "Local", 50, false, "Latin", 55.00, false);
        Map m4 = new Map("New York Subway Map", "Not to scale", "Diagrammatic", true, 0.0, 0.0, "NYC", 5, "MTA", 2025, "Line Colors", false, "PDF", 12.2, "Plane", 472, false, "Multilingual", 0.00, true);
        Map m5 = new Map("Mars Geologic Map", "1:5,000,000", "Mollweide", true, 0.0, 0.0, "Mars", 25, "NASA", 2022, "Geologic Faults", true, "GeoTIFF", 1200.0, "Mars2000", 300, true, "English", 0.00, true);
        Map m6 = new Map("Pacific Ocean Bathymetry", "1:20,000,000", "Winkel Tripel", false, 150.0, 100.0, "Pacific", 1, "NOAA", 2018, "Oceanic Blue", true, "Laminated", 0.0, "WGS84", 200, true, "English", 40.00, false);
        Map m7 = new Map("Amazon Rainforest Canopy", "1:100,000", "Albers", true, 0.0, 0.0, "South America", 40, "Greenpeace", 2026, "Infrared", true, "Shapefile", 850.0, "SIRGAS2000", 1000, true, "Portuguese", 0.00, true);
        Map m8 = new Map("London Street Atlas", "1:15,000", "Cassini", false, 25.0, 35.0, "London", 1, "A-Z Maps", 2024, "Standard Street", true, "Book", 0.0, "OSGB36", 5000, false, "English", 12.99, false);
        Map m9 = new Map("Grand Canyon Topo", "1:24,000", "Lambert", false, 50.0, 70.0, "Arizona", 1, "USGS", 2021, "Topo Standard", true, "Synthetic Paper", 0.0, "NAD83", 80, true, "English", 8.00, false);
        Map m10 = new Map("Tokyo Real-time Traffic", "Dynamic", "Web Mercator", true, 0.0, 0.0, "Tokyo", 10, "Google", 2026, "Heatmap", false, "API Stream", 5.0, "WGS84", 10000, false, "Japanese", 0.00, true);

        m1.display();
        m2.display();
        m3.display();
        m4.display();
        m5.display();
        m6.display();
        m7.display();
        m8.display();
        m9.display();
        m10.display();
    }
}