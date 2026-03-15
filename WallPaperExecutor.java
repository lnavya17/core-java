public class WallPaperExecutor {
    public static void main(String[] args) {
        
        WallPaper w1 = new WallPaper("Vinyl", "Damask", 0.53, 10.0, 50, "#EADDCA", true, 45.99, "Embossed", 10, "Brewster", true, 0.2, "Living Room", 53, "USA", true, 100, "Matte", 1.2);
        WallPaper w2 = new WallPaper("Paper", "Stripes", 0.52, 10.0, 30, "#FFFFFF", false, 25.50, "Smooth", 5, "Graham & Brown", false, 0.1, "Bedroom", 0, "UK", true, 250, "Satin", 0.8);
        WallPaper w3 = new WallPaper("Non-Woven", "Floral", 0.70, 10.0, 20, "#FFB6C1", true, 60.00, "Fabric-like", 12, "York Wallcoverings", true, 0.25, "Dining Room", 64, "Canada", true, 45, "Velvet", 1.5);
        WallPaper w4 = new WallPaper("Grasscloth", "Natural", 0.91, 5.5, 15, "#D2B48C", false, 120.00, "Rough", 8, "Phillip Jeffries", false, 0.4, "Office", 0, "Japan", true, 12, "Textured", 2.0);
        WallPaper w5 = new WallPaper("Foil", "Geometric", 0.53, 10.0, 10, "#C0C0C0", true, 85.00, "Metallic", 7, "Milton & King", true, 0.15, "Bar", 26, "Australia", false, 30, "Glossy", 1.1);
        WallPaper w6 = new WallPaper("Vinyl", "Brick", 0.53, 10.0, 100, "#A52A2A", true, 35.00, "3D Textured", 15, "Norwall", true, 0.3, "Kitchen", 53, "China", false, 500, "Matte", 1.8);
        WallPaper w7 = new WallPaper("Flock", "Baroque", 0.52, 10.0, 5, "#800020", false, 150.00, "Fuzzy", 6, "Osborne & Little", false, 0.5, "Master Suite", 60, "France", false, 8, "Suede", 2.2);
        WallPaper w8 = new WallPaper("Bamboo", "Reed", 0.90, 7.0, 25, "#F5F5DC", false, 95.00, "Ribbed", 10, "EcoWall", false, 0.45, "Yoga Studio", 0, "Vietnam", true, 40, "Natural", 2.5);
        WallPaper w9 = new WallPaper("Vinyl", "Abstract", 1.06, 15.0, 60, "#40E0D0", true, 110.00, "Grainy", 12, "Grandeco", true, 0.22, "Hallway", 32, "Belgium", true, 85, "Semi-Gloss", 3.0);
        WallPaper w10 = new WallPaper("Paper", "Polka Dot", 0.53, 10.0, 40, "#FFFF00", false, 19.99, "Smooth", 4, "RoomMates", true, 0.12, "Nursery", 10, "USA", true, 120, "Matte", 0.7);

        w1.display();
        w2.display();
        w3.display();
        w4.display();
        w5.display();
        w6.display();
        w7.display();
        w8.display();
        w9.display();
        w10.display();
    }
}