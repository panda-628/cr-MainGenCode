import java.util.*;
import java.util.stream.Collectors;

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
 * Represents a Product with a name, toxicity flag, volume, and supplier.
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
 * Represents a Warehouse with a surface area, address, and a list of products.
 */
class Warehouse {
    private double surface; // in square meters
    private String address;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
        this.products = new ArrayList<>();
    }

    // Getters and Setters
    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
}

/**
 * Represents a Company with multiple warehouses.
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
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to search.
     * @return A list of toxic product names, or an empty list if none are found.
     */
    public List<String> retrieveToxicProducts(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to search.
     * @return A list of unique suppliers, or an empty list if none are found.
     */
    public List<Supplier> retrieveUniqueSuppliers(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .map(Product::getSupplier)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier to search for.
     * @return The total volume of products supplied by the supplier, or 0 if none are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getProducts().stream())
                .filter(p -> p.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verifies that a warehouse contains a specific product by product name.
     * @param warehouseAddress The address of the warehouse to search.
     * @param productName The name of the product to find.
     * @return True if the product is found, false otherwise.
     */
    public boolean verifyProductInWarehouse(String warehouseAddress, String productName) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .anyMatch(p -> p.getName().equals(productName));
    }

    /**
     * Finds the locations of a specific product by product name across all warehouses.
     * @param productName The name of the product to find.
     * @return A list of warehouse cities and addresses where the product is found, or an empty list if not found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.getProducts().stream().anyMatch(p -> p.getName().equals(productName)))
                .map(w -> "City: " + w.getAddress() + ", Address: " + w.getAddress())
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:55:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
