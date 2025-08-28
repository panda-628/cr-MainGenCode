import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a supplier of products.
 */
class Supplier {
    private String name;
    private String address;

    // Constructor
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
    private boolean isToxic;
    private double volume; // in cubic meters
    private Supplier supplier;

    // Constructor
public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    // Getters and Setters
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
 * Represents a warehouse storing products.
 */
class Warehouse {
    private String address;
    private double surfaceArea; // in square meters
    private List<Product> products;

    // Constructor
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

    public void setProducts(List<Product> products) {
        this.products = products;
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
}

/**
 * Represents a company managing multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    // Constructor
    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Retrieves a list of all toxic product names in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of toxic product names, or an empty list if none are found or the warehouse does not exist.
     */
    public List<String> getToxicProductNames(String warehouseAddress) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getAddress().equals(warehouseAddress))
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a list of unique suppliers for products in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of unique suppliers, or an empty list if no products are found or the warehouse does not exist.
     */
    public List<Supplier> getUniqueSuppliers(String warehouseAddress) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getAddress().equals(warehouseAddress))
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .map(Product::getSupplier)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Counts the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if none are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verifies if a specific product exists in a given warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @param productName The name of the product.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean verifyProductInWarehouse(String warehouseAddress, String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getAddress().equals(warehouseAddress))
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .anyMatch(product -> product.getName().equals(productName));
    }

    /**
     * Finds the locations of a specific product across all warehouses.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is found, or an empty list if not found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getProducts().stream()
                        .anyMatch(product -> product.getName().equals(productName)))
                .map(warehouse -> "City: " + warehouse.getAddress())
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:56:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
