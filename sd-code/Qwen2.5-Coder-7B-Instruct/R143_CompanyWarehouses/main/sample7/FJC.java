import java.util.*;
import java.util.stream.Collectors;

class Product {
    private String productName;
    private boolean toxic;
    private double volume;
    private Supplier supplier;

public Product() {
    }
    public Product(String productName, boolean toxic, double volume, Supplier supplier) {
        this.productName = productName;
        this.toxic = toxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    public String getProductName() {
        return productName;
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
}

class Supplier {
    private String supplierName;
    private String supplierAddress;

public Supplier() {
    }
    public Supplier(String supplierName, String supplierAddress) {
        this.supplierName = supplierName;
        this.supplierAddress = supplierAddress;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }
}

class Warehouse {
    private String warehouseCity;
    private String warehouseAddress;
    private double warehouseSurface;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String warehouseCity, String warehouseAddress, double warehouseSurface) {
        this.warehouseCity = warehouseCity;
        this.warehouseAddress = warehouseAddress;
        this.warehouseSurface = warehouseSurface;
        this.products = new ArrayList<>();
    }

    public String getWarehouseCity() {
        return warehouseCity;
    }

    public String getWarehouseAddress() {
        return warehouseAddress;
    }

    public double getWarehouseSurface() {
        return warehouseSurface;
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

    public boolean containsProduct(String productName) {
        return products.stream().anyMatch(product -> product.getProductName().equals(productName));
    }

    public List<String> getProductLocations(String productName) {
        return products.stream()
                .filter(product -> product.getProductName().equals(productName))
                .map(product -> warehouseCity + " " + warehouseAddress)
                .collect(Collectors.toList());
    }
}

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

    public List<String> getToxicProductsInWarehouse(String warehouseCity) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getWarehouseCity().equals(warehouseCity))
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(Product::isToxic)
                .map(Product::getProductName)
                .collect(Collectors.toList());
    }

    public List<String> getUniqueSuppliersInWarehouse(String warehouseCity) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getWarehouseCity().equals(warehouseCity))
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .map(Product::getSupplier)
                .map(Supplier::getSupplierName)
                .distinct()
                .collect(Collectors.toList());
    }

    public double getTotalVolumeOfSupplierProducts(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(product -> product.getSupplier().getSupplierName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    public boolean containsProductInCompany(String productName) {
        return warehouses.stream()
                .anyMatch(warehouse -> warehouse.containsProduct(productName));
    }

    public List<String> getProductLocationsInCompany(String productName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getProductLocations(productName).stream())
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:09:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
