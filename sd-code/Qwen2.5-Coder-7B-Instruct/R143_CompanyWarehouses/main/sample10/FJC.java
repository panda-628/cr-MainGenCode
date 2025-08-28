import java.util.*;
import java.util.stream.Collectors;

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

    public String getAddress() {
        return address;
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
    private boolean toxic;
    private double volume;
    private Supplier supplier;

public Product() {
    }
    public Product(String name, boolean toxic, double volume, Supplier supplier) {
        this.name = name;
        this.toxic = toxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public boolean isToxic() {
        return toxic;
    }

    public double getVolume() {
        return volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return toxic == product.toxic && Double.compare(product.volume, volume) == 0 && Objects.equals(name, product.name) && Objects.equals(supplier, product.supplier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, toxic, volume, supplier);
    }
}

/**
 * Represents a warehouse with products.
 */
class Warehouse {
    private String address;
    private double surface;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public List<String> getToxicProducts() {
        return products.stream()
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public List<Supplier> getUniqueSuppliers() {
        return products.stream()
                .map(Product::getSupplier)
                .distinct()
                .collect(Collectors.toList());
    }

    public double getVolumeOfSupplier(String supplierName) {
        return products.stream()
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    public boolean containsProduct(String productName) {
        return products.stream().anyMatch(product -> product.getName().equals(productName));
    }

    public List<String> getProductLocations(String productName) {
        return products.stream()
                .filter(product -> product.getName().equals(productName))
                .map(product -> address)
                .distinct()
                .collect(Collectors.toList());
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

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}

/**
 * Represents a company with multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    public boolean containsProduct(String productName) {
        return warehouses.stream().anyMatch(warehouse -> warehouse.containsProduct(productName));
    }

    public List<String> getProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.containsProduct(productName))
                .map(warehouse -> warehouse.getAddress())
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:11:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
