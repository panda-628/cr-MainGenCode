 class Supplier {
    private String name;
    private String address;

    public Supplier() {}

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

 class Product {
    private String name;
    private Supplier supplier;
    private boolean toxic;
    private double volume;

    public Product() {}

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
}

 class Warehouse {
    private String address;
    private double surface;
    private List<Product> products;

    public Warehouse() {}

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public boolean hasProduct(String productName) {
        for (Product p : products) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

 class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to check.
     * @return A list of toxic product names. Empty list if no toxic products or warehouse doesn't exist.
     */
    public List<String> identifyToxicProductsInWarehouse(String warehouseAddress) {
        for (Warehouse w : warehouses) {
            if (w.getAddress() != null && w.getAddress().equals(warehouseAddress)) {
                List<String> toxicProducts = new ArrayList<>();
                if (w.getProducts() != null) {
                    for (Product p : w.getProducts()) {
                        if (p.isToxic()) {
                            toxicProducts.add(p.getName());
                        }
                    }
                }
                return toxicProducts;
            }
        }
        return new ArrayList<>();
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseAddress The address of the warehouse to check.
     * @return A list of unique Supplier objects. Empty list if warehouse doesn't exist or has no products.
     */
    public List<Supplier> identifyUniqueSuppliersInWarehouse(String warehouseAddress) {
        for (Warehouse w : warehouses) {
            if (w.getAddress() != null && w.getAddress().equals(warehouseAddress)) {
                Set<Supplier> suppliers = new HashSet<>();
                if (w.getProducts() != null) {
                    for (Product p : w.getProducts()) {
                        suppliers.add(p.getSupplier());
                    }
                }
                return new ArrayList<>(suppliers);
            }
        }
        return new ArrayList<>();
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier to check.
     * @return The total volume. Returns 0 if no products are found.
     */
    public double calculateTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse w : warehouses) {
            if (w.getProducts() != null) {
                for (Product p : w.getProducts()) {
                    if (p.getSupplier() != null && p.getSupplier().getName() != null && p.getSupplier().getName().equals(supplierName)) {
                        totalVolume += p.getVolume();
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param warehouseAddress The address of the warehouse to check.
     * @param productName The name of the product to check.
     * @return True if the product is found in the warehouse, false otherwise.
     */
    public boolean checkProductInWarehouse(String warehouseAddress, String productName) {
        for (Warehouse w : warehouses) {
            if (w.getAddress() != null && w.getAddress().equals(warehouseAddress)) {
                return w.hasProduct(productName);
            }
        }
        return false;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product to check.
     * @return A list of warehouse addresses where the product is found. Empty list if product not found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.hasProduct(productName)) {
                locations.add(w.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:32:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample10\src\FJC.java:106: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample10\src\FJC.java:107: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample10\src\FJC.java:108: 错误: 需要 class、interface、enum 或 record
import java.util.Set;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample10\src\FJC.java:109: 错误: 需要 class、interface、enum 或 record
import java.util.HashSet;
^
4 个错误
=== END COMPILE LOG ===*/
