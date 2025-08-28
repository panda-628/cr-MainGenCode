import java.util.ArrayList;
import java.util.List;

class Supplier {
    private String name;
    private String address;

    // Getter and setter methods

public Supplier() {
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
}

class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and setter methods

public Product() {
    }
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

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and setter methods

public Warehouse() {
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

    // Method to retrieve a list of all toxic product names present in a specific warehouse
    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param warehouseName The name of the warehouse
     * @return A list of toxic product names
     */
    public List<String> getToxicProductNames(String warehouseName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                List<String> toxicProductNames = new ArrayList<>();
                for (Product product : warehouse.getProducts()) {
                    if (product.isToxic()) {
                        toxicProductNames.add(product.getName());
                    }
                }
                return toxicProductNames;
            }
        }
        return new ArrayList<>();
    }

    // Method to retrieve the list of all unique suppliers whose products are stored in a specific warehouse
    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseName The name of the warehouse
     * @return A list of unique supplier names
     */
    public List<String> getUniqueSuppliers(String warehouseName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                List<String> uniqueSuppliers = new ArrayList<>();
                for (Product product : warehouse.getProducts()) {
                    String supplierName = product.getSupplier().getName();
                    if (!uniqueSuppliers.contains(supplierName)) {
                        uniqueSuppliers.add(supplierName);
                    }
                }
                return uniqueSuppliers;
            }
        }
        return new ArrayList<>();
    }

    // Method to count the total volume of products supplied by a specific supplier name within a specific company
    /**
     * Count the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier
     * @return The total volume of products supplied by the supplier
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    // Method to verify that a warehouse contains a specific product by product name
    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param warehouseName The name of the warehouse
     * @param productName The name of the product
     * @return true if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String warehouseName, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getName().equals(productName)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    // Method to verify that the company contains a specific product by product name and return its locations
    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product
     * @return A list of warehouse cities and addresses where the product is found
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    locations.add(warehouse.getCity() + " - " + warehouse.getAddress());
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:09:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:115: 错误: 找不到符号
        for (Warehouse warehouse : warehouses) {
                                   ^
  符号:   变量 warehouses
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:136: 错误: 找不到符号
        for (Warehouse warehouse : warehouses) {
                                   ^
  符号:   变量 warehouses
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:159: 错误: 找不到符号
        for (Warehouse warehouse : warehouses) {
                                   ^
  符号:   变量 warehouses
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:177: 错误: 找不到符号
        for (Warehouse warehouse : warehouses) {
                                   ^
  符号:   变量 warehouses
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:198: 错误: 找不到符号
        for (Warehouse warehouse : warehouses) {
                                   ^
  符号:   变量 warehouses
  位置: 类 Warehouse
5 个错误
=== END COMPILE LOG ===*/
