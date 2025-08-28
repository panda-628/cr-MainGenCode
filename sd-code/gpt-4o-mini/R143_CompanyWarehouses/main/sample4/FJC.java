import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a Supplier with a name and address.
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
 * Represents a Product with a name, toxicity status, volume, and its supplier.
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
 * Represents a Warehouse containing products.
 */
class Warehouse {
    private String address;
    private double surfaceArea; // in square meters
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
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
     * @return A list of toxic product names, or an empty list if no toxic products are found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers, or an empty list if no products are found.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Count the total volume of products supplied by a specific supplier name.
     * @param supplierName The name of the supplier.
     * @return The total volume supplied by that supplier, or 0 if no products are found.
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
     * Verify that this warehouse contains a specific product by product name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a Company that manages multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public Company() {
        warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Verify that the company contains a specific product and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if found; an empty list if not found.
     */
    public List<String> getWarehouseLocationsByProduct(String productName) {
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
2025-06-30 10:06:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
