import java.util.ArrayList;
import java.util.List;

class Supplier {
    private String name;
    private String address;

    // Getter and setter methods

public Supplier() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and setter methods

public Product() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setToxic(boolean toxic) {
        isToxic = toxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and setter methods

public Warehouse() {
    }
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        if (products != null) {
            for (Product product : products) {
                if (product.isToxic()) {
                    toxicProductNames.add(product.getName());
                }
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        if (products != null) {
            for (Product product : products) {
                Supplier supplier = product.getSupplier();
                if (!uniqueSuppliers.contains(supplier)) {
                    uniqueSuppliers.add(supplier);
                }
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param productName The name of the product to verify.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        if (products != null) {
            for (Product product : products) {
                if (product.getName().equals(productName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product to verify.
     * @return A list of warehouse cities and addresses where the product is found.
     */
    public List<String> getProductLocations(String productName) {
        List<String> productLocations = new ArrayList<>();
        if (products != null) {
            for (Product product : products) {
                if (product.getName().equals(productName)) {
                    productLocations.add(this.city + " - " + this.address);
                }
            }
        }
        return productLocations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:32:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
