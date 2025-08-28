import java.util.*;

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
    private Supplier supplier;
    private boolean isToxic;
    private double volume;

    // Constructor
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
    private double surfaceArea;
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
 * Represents the company managing multiple warehouses.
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
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to search.
     * @return A list of toxic product names, or an empty list if none are found or the warehouse does not exist.
     */
    public List<String> getToxicProductNames(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .filter(Product::isToxic)
                .map(Product::getName)
                .toList();
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to search.
     * @return A set of unique suppliers, or an empty set if no products are found or the warehouse does not exist.
     */
    public Set<Supplier> getUniqueSuppliers(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .map(Product::getSupplier)
                .collect(Collectors.toSet());
    }

    /**
     * Counts the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if no products are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getProducts().stream())
                .filter(p -> p.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verifies that a warehouse contains a specific product by product name.
     * @param warehouseAddress The address of the warehouse to search.
     * @param productName The name of the product to check.
     * @return True if the product is found in the warehouse, false otherwise.
     */
    public boolean containsProduct(String warehouseAddress, String productName) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .anyMatch(p -> p.getName().equals(productName));
    }

    /**
     * Finds the locations of a specific product across all warehouses.
     * @param productName The name of the product to search for.
     * @return A list of warehouse cities and addresses where the product is found, or an empty list if not found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.getProducts().stream().anyMatch(p -> p.getName().equals(productName)))
                .map(w -> "City: " + w.getAddress().split(",")[0] + ", Address: " + w.getAddress())
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:38:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R143_CompanyWarehouses_sample6\src\FJC.java:207: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
