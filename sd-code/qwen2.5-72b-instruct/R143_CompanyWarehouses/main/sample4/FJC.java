import java.util.*;

/**
 * Represents a supplier of products.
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

    // Getters and Setters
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return Objects.equals(name, supplier.name) && Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

/**
 * Represents a product stored in a warehouse.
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

    // Getters and Setters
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
 * Represents a warehouse where products are stored.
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

    // Getters and Setters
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

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves all toxic products in the warehouse.
     * @return A list of names of toxic products.
     */
    public List<String> getToxicProducts() {
        return products.stream()
                .filter(Product::isToxic)
                .map(Product::getName)
                .toList();
    }

    /**
     * Retrieves all unique suppliers of products in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return products.stream()
                .map(Product::getSupplier)
                .distinct()
                .toList();
    }

    /**
     * Checks if the warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return products.stream().anyMatch(p -> p.getName().equals(productName));
    }
}

/**
 * Represents a company managing multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove.
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getProducts().stream())
                .filter(p -> p.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Finds all warehouse locations containing a specific product.
     * @param productName The name of the product to search for.
     * @return A list of warehouse cities and addresses where the product is found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.containsProduct(productName))
                .map(w -> "City: " + w.getAddress().split(",")[0] + ", Address: " + w.getAddress())
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:58:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
