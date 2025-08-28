import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a product and its details.
 */
class Product {
    private String name;
    private Supplier supplier;
    private boolean isToxic;
    private double volume;

    // Getter and setter methods for all private properties

    /**
     * Check if the product is toxic.
     *
     * @return true if the product is toxic, false otherwise
     */
public Product() {
    }
    public boolean isToxic() {
        return isToxic;
    }

    // Other methods related to product can be added here
}

/**
 * Represents a supplier and its details.
 */
class Supplier {
    private String name;
    private String address;

    // Getter and setter methods for all private properties

    // Other methods related to supplier can be added here
public Supplier() {
    }
}

/**
 * Represents a warehouse and its details.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private Map<Product, Integer> products;

    // Getter and setter methods for all private properties

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     *
     * @return A list of toxic product names
     */
public Warehouse() {
    }
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : products.keySet()) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
     *
     * @return A list of unique supplier names
     */
    public List<String> getUniqueSuppliers() {
        List<String> uniqueSuppliers = new ArrayList<>();
        for (Product product : products.keySet()) {
            Supplier supplier = product.getSupplier();
            if (!uniqueSuppliers.contains(supplier.getName())) {
                uniqueSuppliers.add(supplier.getName());
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within this warehouse.
     *
     * @param supplierName The name of the supplier
     * @return The total volume of products supplied by the specified supplier
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products.keySet()) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume() * products.get(product);
            }
        }
        return totalVolume;
    }

    /**
     * Verify that this warehouse contains a specific product by product name.
     *
     * @param productName The name of the product
     * @return true if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (Product product : products.keySet()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    // Other methods related to warehouse can be added here
}

/**
 * Represents the company and its warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    // Getter and setter methods for all private properties

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     *
     * @param productName The name of the product
     * @return A list of warehouse cities and addresses where the product is found
     */
public Company() {
    }
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getCity() + " - " + warehouse.getAddress());
            }
        }
        return locations;
    }

    // Other methods related to company can be added here
}
/*=== COMPILE LOG ===
2025-06-29 15:09:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:61: 错误: 找不到符号
                toxicProducts.add(product.getName());
                                         ^
  符号:   方法 getName()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:75: 错误: 找不到符号
            Supplier supplier = product.getSupplier();
                                       ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:76: 错误: 找不到符号
            if (!uniqueSuppliers.contains(supplier.getName())) {
                                                  ^
  符号:   方法 getName()
  位置: 类型为Supplier的变量 supplier
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:77: 错误: 找不到符号
                uniqueSuppliers.add(supplier.getName());
                                            ^
  符号:   方法 getName()
  位置: 类型为Supplier的变量 supplier
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:92: 错误: 找不到符号
            if (product.getSupplier().getName().equals(supplierName)) {
                       ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:93: 错误: 找不到符号
                totalVolume += product.getVolume() * products.get(product);
                                      ^
  符号:   方法 getVolume()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:107: 错误: 找不到符号
            if (product.getName().equals(productName)) {
                       ^
  符号:   方法 getName()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:135: 错误: 找不到符号
                locations.add(warehouse.getCity() + " - " + warehouse.getAddress());
                                       ^
  符号:   方法 getCity()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample6\src\FJC.java:135: 错误: 找不到符号
                locations.add(warehouse.getCity() + " - " + warehouse.getAddress());
                                                                     ^
  符号:   方法 getAddress()
  位置: 类型为Warehouse的变量 warehouse
9 个错误
=== END COMPILE LOG ===*/
