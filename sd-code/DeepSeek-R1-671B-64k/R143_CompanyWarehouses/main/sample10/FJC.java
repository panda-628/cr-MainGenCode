import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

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
        return Objects.equals(name, supplier.name) && 
               Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Warehouse {
    private String city;
    private double surface;
    private String address;
    private List<Product> products = new ArrayList<>();

public Warehouse() {
    }
    public Warehouse(String city, double surface, String address) {
        this.city = city;
        this.surface = surface;
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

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

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public boolean containsProductByName(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return toxicNames;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }
}

import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

public Company() {
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    private Warehouse findWarehouse(String city, String address) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return warehouse;
            }
        }
        return null;
    }

    /**
     * Retrieves the names of all toxic products in a specific warehouse.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @return List of toxic product names; empty list if warehouse not found or no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        return warehouse.getToxicProductNames();
    }

    /**
     * Retrieves unique suppliers of products in a specific warehouse.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @return List of unique suppliers; empty list if warehouse not found or no products.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        return warehouse.getUniqueSuppliers();
    }

    /**
     * Calculates the total volume of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return Total volume; 0 if no products found.
     */
    public double getTotalVolumeBySupplierName(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Checks if a specific warehouse contains a product by name.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @param productName The name of the product to check.
     * @return true if product exists in warehouse, false otherwise.
     */
    public boolean doesWarehouseContainProduct(String city, String address, String productName) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return false;
        }
        return warehouse.containsProductByName(productName);
    }

    /**
     * Finds all warehouse locations (city and address) containing a specific product.
     * @param productName The name of the product to locate.
     * @return List of locations in "city, address" format; empty list if product not found.
     */
    public List<String> getWarehouseLocationsOfProduct(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProductByName(productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:52:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:93: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:94: 错误: 需要 class、interface、enum 或 record
import java.util.HashSet;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:95: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:96: 错误: 需要 class、interface、enum 或 record
import java.util.Set;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:178: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R143_CompanyWarehouses_sample10\src\FJC.java:179: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
6 个错误
=== END COMPILE LOG ===*/
