import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents a supplier with a name and address.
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

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a product with a name, supplier, toxicity status, and volume.
 */
class Product {
    private String name;
    private Supplier supplier;
    private boolean isToxic;
    private double volume; // in cubic meters

public Product() {
    }
    public Product(String name, Supplier supplier, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

/**
 * Represents a warehouse that stores products.
 */
class Warehouse {
    private String address;
    private double surface; // in square meters
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public double getSurface() {
        return surface;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to be added.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to be removed.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves a list of all toxic product names present in the warehouse.
     * @return A list of toxic product names, or an empty list if none are found.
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
     * Retrieves a list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers, or an empty list if none are found.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Verifies that the warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a company that manages multiple warehouses.
 */
class Company {
    private String name;
    private List<Warehouse> warehouses;

public Company() {
        this.warehouses = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.warehouses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if none are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verifies that the company contains a specific product by product name and returns its locations.
     * @param productName The name of the product to find.
     * @return A list of warehouse addresses where the product is found, or an empty list if not found.
     */
    public List<String> locateProduct(String productName) {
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
2025-06-30 10:05:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
