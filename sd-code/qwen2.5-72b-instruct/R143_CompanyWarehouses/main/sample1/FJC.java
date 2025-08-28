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
}

/**
 * Represents a company managing multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param warehouse The warehouse to search in.
     * @return A list of toxic product names. Returns an empty list if no toxic products are found or if the warehouse does not exist.
     */
    public List<String> getToxicProductNames(Warehouse warehouse) {
        if (!warehouses.contains(warehouse)) {
            return Collections.emptyList();
        }
        return warehouse.getProducts().stream()
                .filter(Product::isToxic)
                .map(Product::getName)
                .toList();
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouse The warehouse to search in.
     * @return A set of unique suppliers. Returns an empty set if the warehouse contains no products or does not exist.
     */
    public Set<Supplier> getUniqueSuppliers(Warehouse warehouse) {
        if (!warehouses.contains(warehouse)) {
            return Collections.emptySet();
        }
        return warehouse.getProducts().stream()
                .map(Product::getSupplier)
                .collect(Collectors.toSet());
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier. Returns 0 if no products are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param warehouse The warehouse to search in.
     * @param productName The name of the product.
     * @return True if the product is found in the warehouse; false otherwise.
     */
    public boolean containsProduct(Warehouse warehouse, String productName) {
        if (!warehouses.contains(warehouse)) {
            return false;
        }
        return warehouse.getProducts().stream()
                .anyMatch(product -> product.getName().equals(productName));
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is found. Returns an empty list if the product is not found.
     */
    public List<String> getProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getProducts().stream()
                        .anyMatch(product -> product.getName().equals(productName)))
                .map(warehouse -> "City: " + warehouse.getAddress().split(",")[0] + ", Address: " + warehouse.getAddress())
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:37:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R143_CompanyWarehouses_sample1\src\FJC.java:185: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
