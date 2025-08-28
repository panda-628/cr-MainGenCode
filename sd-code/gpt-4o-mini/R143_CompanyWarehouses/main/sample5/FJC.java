import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Class representing a supplier with a name and address.
 */
class Supplier {
    private String name;
    private String address;

public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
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
 * Class representing a product with a name, toxicity, volume, and supplier.
 */
class Product {
    private String name;
    private boolean isToxic;
    private double volume; // in cubic meters
    private Supplier supplier;

public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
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

/**
 * Class representing a warehouse with an address, surface area, and stored products.
 */
class Warehouse {
    private String address;
    private double surfaceArea; // in square meters
    private List<Product> products = new ArrayList<>();

public Warehouse() {
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names or an empty list if none are found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers' names or an empty list if none are found.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> supplierNames = new HashSet<>();
        for (Product product : products) {
            supplierNames.add(product.getSupplier().getName());
        }
        return new ArrayList<>(supplierNames);
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within this warehouse.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the specified supplier, or 0 if none are found.
     */
    public double countVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify if this warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @return True if the product is in the warehouse, false if not or if the warehouse does not exist.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Verify if a product exists in any warehouse and return its locations.
     * @param productName The name of the product to search for.
     * @param warehouses A list of warehouses to search in.
     * @return A list of warehouse cities and addresses where the product is found, or an empty list if not found.
     */
    public static List<String> findProductLocations(String productName, List<Warehouse> warehouses) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:12:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
