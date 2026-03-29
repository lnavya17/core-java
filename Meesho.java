class Meesho {
    private String productNames[] = new String[26];
    int index;

    public boolean addProductName(String product) {
        boolean isProductAdded = false;

        if (product != null && !product.isEmpty()) {
            productNames[index] = product;
            index++;
            isProductAdded = true;
        } else {
            System.out.println("Channel name is not valid");
        }

        return isProductAdded;
    }

    public void getProducts() {
        for (String product : productNames) {
            if (product != null) {
                System.out.println(product);
            }
        }
    }

    public String getProductByIndex(int index) {
        String product = null;

        if (index < productNames.length) {
            product = productNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return product;
    }

    public int getIndexByProduct(String product) {
        int indexValue = 0;

        for (String p : productNames) {
            if (product != null && !product.isEmpty()) {
                if (product != p) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid product: " + product);
            }
        }

        return indexValue;
    }

    public boolean updateProduct(String existingProduct, String updatedProduct) {
        boolean isUpdated = false;

        for (int i = 0; i < productNames.length; i++) {
            if (updatedProduct != null && !updatedProduct.isEmpty()) {
                if (productNames[i] == existingProduct) {
                    productNames[i] = updatedProduct;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating product");
            }
        }

        if (!isUpdated) {
            System.out.println("Product not found in array");
        }

        return isUpdated;
    }

    public boolean deleteProduct(String productToDelete) {
        boolean isDeleted = false;

        if (productToDelete != null && !productToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (productNames[i] != null && productNames[i].equals(productToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        productNames[j] = productNames[j + 1];
                    }
                    productNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Product not found: " + productToDelete);
            }

        } else {
            System.out.println("Invalid product: " + productToDelete);
        }

        return isDeleted;
    }
}