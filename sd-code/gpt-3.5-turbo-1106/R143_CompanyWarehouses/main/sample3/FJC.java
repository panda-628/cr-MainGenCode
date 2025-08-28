import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class to represent a product.
 */
 class Product {
    private String name;
    private Supplier supplier;
    private boolean isToxic;
    private double volume;

    // Getters and setters
public Product() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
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
}

/**
 * Class to represent a supplier.
 */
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

/**
 * Class to represent a warehouse.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private Map<Product, Integer> products;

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

    /**
     * Retrieve a list of all toxic product names present in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> retrieveToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products.keySet()) {
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique supplier names.
     */
    public List<String> retrieveUniqueSuppliers() {
        List<String> uniqueSuppliers = new ArrayList<>();
        for (Product product : products.keySet()) {
            String supplierName = product.getSupplier().getName();
            if (!uniqueSuppliers.contains(supplierName)) {
                uniqueSuppliers.add(supplierName);
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the specified supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products.keySet()) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume() * products.get(product);
            }
        }
        return totalVolume;
    }

    /**
     * Verify if the warehouse contains a specific product by name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products.keySet()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verify if the company contains a specific product by name and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if the product is found, an empty list otherwise.
     */
    public List<String> getProductLocations(String productName) {
        List<String> productLocations = new ArrayList<>();
        for (Product product : products.keySet()) {
            if (product.getName().equals(productName)) {
                productLocations.add(city + ", " + address);
            }
        }
        return productLocations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:33:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
