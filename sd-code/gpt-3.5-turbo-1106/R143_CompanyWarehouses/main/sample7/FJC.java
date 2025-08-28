import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Supplier {
    private String name;
    private String address;

    // Getters and setters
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

    // Getters and setters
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
    private Map<Product, Integer> products; // Product and its quantity in the warehouse

    // Getters and setters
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

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public void setProducts(Map<Product, Integer> products) {
        this.products = products;
    }

    // Method to retrieve a list of all toxic product names present in the warehouse
    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param
     * @return List of toxic product names
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            if (entry.getKey().isToxic()) {
                toxicProductNames.add(entry.getKey().getName());
            }
        }
        return toxicProductNames;
    }

    // Method to retrieve the list of all unique suppliers whose products are stored in the warehouse
    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param
     * @return List of unique suppliers
     */
    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (Product product : products.keySet()) {
            if (!uniqueSuppliers.contains(product.getSupplier())) {
                uniqueSuppliers.add(product.getSupplier());
            }
        }
        return uniqueSuppliers;
    }

    // Method to count the total volume of products supplied by a specific supplier name within the company
    /**
     * Count the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName
     * @return Total volume of products supplied
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            if (entry.getKey().getSupplier().getName().equals(supplierName)) {
                totalVolume += entry.getKey().getVolume() * entry.getValue();
            }
        }
        return totalVolume;
    }

    // Method to verify if a warehouse contains a specific product by product name
    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param productName
     * @return True if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (Product product : products.keySet()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    // Method to verify if the company contains a specific product by product name and return its locations
    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName
     * @return List of warehouse cities and addresses where the product is found
     */
    public List<String> getProductLocations(String productName) {
        List<String> productLocations = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            if (entry.getKey().getName().equals(productName)) {
                productLocations.add(this.city + ", " + this.address);
            }
        }
        return productLocations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:29:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
