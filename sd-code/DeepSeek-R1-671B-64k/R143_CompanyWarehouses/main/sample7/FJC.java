import java.util.*;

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

 class Product {
    private Supplier supplier;
    private String name;
    private boolean toxic;
    private double volume;
    private Set<Warehouse> warehouses = new HashSet<>();

public Product() {
    }
    public Product(Supplier supplier, String name, boolean toxic, double volume) {
        this.supplier = supplier;
        this.name = name;
        this.toxic = toxic;
        this.volume = volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isToxic() {
        return toxic;
    }

    public void setToxic(boolean toxic) {
        this.toxic = toxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Set<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(supplier, product.supplier) && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(supplier, name);
    }
}

 class Warehouse {
    private String id;
    private double surface;
    private String city;
    private String address;
    private Map<Product, Integer> productQuantities = new HashMap<>();

public Warehouse() {
    }
    public Warehouse(String id, double surface, String city, String address) {
        this.id = id;
        this.surface = surface;
        this.city = city;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setQuantity(Product product, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        if (quantity == 0) {
            if (productQuantities.containsKey(product)) {
                productQuantities.remove(product);
                product.removeWarehouse(this);
            }
        } else {
            boolean wasPresent = productQuantities.containsKey(product);
            productQuantities.put(product, quantity);
            if (!wasPresent) {
                product.addWarehouse(this);
            }
        }
    }

    public int getQuantity(Product product) {
        return productQuantities.getOrDefault(product, 0);
    }

    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (Product p : productQuantities.keySet()) {
            if (p.isToxic()) {
                toxicNames.add(p.getName());
            }
        }
        return toxicNames;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (Product p : productQuantities.keySet()) {
            suppliers.add(p.getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    public boolean containsProduct(String productName) {
        for (Product p : productQuantities.keySet()) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

import java.util.*;

 class Company {
    private Map<String, Warehouse> warehouses = new HashMap<>();

public Company() {
    }
    public void addWarehouse(Warehouse warehouse) {
        warehouses.put(warehouse.getId(), warehouse);
    }

    public void removeWarehouse(String warehouseId) {
        Warehouse warehouse = warehouses.remove(warehouseId);
        if (warehouse != null) {
            for (Product product : new ArrayList<>(warehouse.getProductQuantities().keySet())) {
                warehouse.setQuantity(product, 0);
            }
        }
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param warehouseId ID of the warehouse to check.
     * @return List of toxic product names (distinct). Empty list if warehouse not found or no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(String warehouseId) {
        if (!warehouses.containsKey(warehouseId)) {
            return new ArrayList<>();
        }
        return warehouses.get(warehouseId).getToxicProductNames();
    }

    /**
     * Retrieve unique suppliers for products in a warehouse.
     * @param warehouseId ID of the warehouse to check.
     * @return List of unique suppliers. Empty list if warehouse not found or no products.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String warehouseId) {
        if (!warehouses.containsKey(warehouseId)) {
            return new ArrayList<>();
        }
        return warehouses.get(warehouseId).getUniqueSuppliers();
    }

    /**
     * Calculate total volume of products from a supplier across all warehouses.
     * @param supplierName Name of the supplier.
     * @return Total volume (m³). 0 if no products found.
     */
    public double getTotalVolumeBySupplierName(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses.values()) {
            for (Map.Entry<Product, Integer> entry : warehouse.getProductQuantities().entrySet()) {
                Product p = entry.getKey();
                if (p.getSupplier().getName().equals(supplierName)) {
                    totalVolume += entry.getValue() * p.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Check if a warehouse contains a product by name.
     * @param warehouseId ID of the warehouse.
     * @param productName Name of the product to find.
     * @return true if product exists in warehouse, false otherwise (including if warehouse doesn't exist).
     */
    public boolean warehouseContainsProduct(String warehouseId, String productName) {
        if (!warehouses.containsKey(warehouseId)) {
            return false;
        }
        return warehouses.get(warehouseId).containsProduct(productName);
    }

    public record WarehouseLocation(String city, String address) {}

    /**
     * Find all warehouse locations storing a product by name.
     * @param productName Name of the product to locate.
     * @return List of WarehouseLocation objects (city and address). Empty list if product not found.
     */
    public List<WarehouseLocation> getWarehouseLocationsForProduct(String productName) {
        List<WarehouseLocation> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses.values()) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new WarehouseLocation(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:55:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample7\src\FJC.java:210: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
1 个错误
=== END COMPILE LOG ===*/
