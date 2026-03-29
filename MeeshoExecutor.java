class MeeshoExecutor {
    public static void main(String[] meesho) {

        Meesho eCommerce = new Meesho();

        eCommerce.addProductName("iPhone 15");
        eCommerce.addProductName("Samsung Galaxy S23");
        eCommerce.addProductName("MacBook Air M2");
        eCommerce.addProductName("Dell XPS 13");
        eCommerce.addProductName("Sony Headphones");
        eCommerce.addProductName("Boat Earbuds");
        eCommerce.addProductName("Nike Shoes");
        eCommerce.addProductName("Adidas Jacket");
        eCommerce.addProductName("Puma T-Shirt");
        eCommerce.addProductName("LG Washing Machine");
        eCommerce.addProductName("Whirlpool Fridge");
        eCommerce.addProductName("HP Printer");
        eCommerce.addProductName("Canon Camera");
        eCommerce.addProductName("OnePlus Nord");
        eCommerce.addProductName("Realme Narzo");
        eCommerce.addProductName("Mi Smart TV");
        eCommerce.addProductName("Fire Stick");
        eCommerce.addProductName("Echo Dot");
        eCommerce.addProductName("Casio Watch");
        eCommerce.addProductName("Fossil Watch");
        eCommerce.addProductName("RayBan Sunglasses");
        eCommerce.addProductName("Wildcraft Bag");
        eCommerce.addProductName("American Tourister Luggage");
        eCommerce.addProductName("Philips Trimmer");
        eCommerce.addProductName("Havells Iron");
        eCommerce.addProductName("Prestige Cooker");

        System.out.println("All Products:");
        eCommerce.getProducts();

        int i = 12;
        String product = eCommerce.getProductByIndex(i);
        System.out.println("Product at index " + i + " is: " + product);

        String name = "Nike Shoes";
        int index = eCommerce.getIndexByProduct(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating product...");
        boolean isUpdated = eCommerce.updateProduct("Nike Shoes", "Nike Running Shoes");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        eCommerce.getProducts();

        System.out.println("Deleting product...");
        boolean isDeleted = eCommerce.deleteProduct("Boat Earbuds");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        eCommerce.getProducts();
    }
}