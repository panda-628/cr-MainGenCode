import java.util.ArrayList;
import java.util.List;

/**
 * A company class representing a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Get the list of warehouses.
     * @return List of warehouses
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Set the list of warehouses.
     * @param warehouses List of warehouses
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName Name of the supplier
     * @return List of warehouse cities with total volume supplied by the supplier
     */
    public List<String> countTotalVolumeBySupplier(String supplierName) {
        List<String> result = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            double totalVolume = 0;
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
            if (totalVolume > 0) {
                result.add(warehouse.getCity() + " - Total Volume: " + totalVolume + " m^3");
            }
        }
        return result;
    }

    /**
     * Find the locations of a specific product within the company.
     * @param productName Name of the product
     * @return List of warehouse cities and addresses where the product is located
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> result = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getName().equals(productName)) {
                    result.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                    break;
                }
            }
        }
        return result;
    }
}

/**
 * A warehouse class representing a warehouse with stored products.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    // Getters and Setters

    /**
     * Get the list of toxic product names in the warehouse.
     * @return List of toxic product names
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProducts.add(occupation.getProduct().getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Get the list of unique suppliers in the warehouse.
     * @return List of unique suppliers
     */
    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Supplier supplier = occupation.getProduct().getSupplier();
            if (!uniqueSuppliers.contains(supplier)) {
                uniqueSuppliers.add(supplier);
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Check if the warehouse contains a specific product by name.
     * @param productName Name of the product
     * @return True if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * A product occupation class representing the occupation of a product in a warehouse.
 */
class ProductOccupation {
    private double volume;
    private Product product;

    // Getters and Setters
}

/**
 * A product class representing a product with its attributes.
 */
class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    // Getters and Setters
}

/**
 * A supplier class representing a supplier with name and address.
 */
class Supplier {
    private String name;
    private String address;

    // Getters and Setters
}
/*=== COMPILE LOG ===
2025-06-29 04:26:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:52: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:35: 错误: 找不到符号
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                                                         ^
  符号:   方法 getOccupations()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:36: 错误: 找不到符号
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                              ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:37: 错误: 找不到符号
                    totalVolume += occupation.getVolume();
                                             ^
  符号:   方法 getVolume()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:41: 错误: 找不到符号
                result.add(warehouse.getCity() + " - Total Volume: " + totalVolume + " m^3");
                                    ^
  符号:   方法 getCity()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:53: 错误: 找不到符号
        List<Pair<String, String>> result = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:55: 错误: 找不到符号
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                                                         ^
  符号:   方法 getOccupations()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:56: 错误: 找不到符号
                if (occupation.getProduct().getName().equals(productName)) {
                              ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:57: 错误: 找不到符号
                    result.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                   ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:57: 错误: 找不到符号
                    result.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                                   ^
  符号:   方法 getCity()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:57: 错误: 找不到符号
                    result.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                                                        ^
  符号:   方法 getAddress()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:84: 错误: 找不到符号
            if (occupation.getProduct().isToxic()) {
                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:85: 错误: 找不到符号
                toxicProducts.add(occupation.getProduct().getName());
                                            ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:98: 错误: 找不到符号
            Supplier supplier = occupation.getProduct().getSupplier();
                                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample9\src\FJC.java:113: 错误: 找不到符号
            if (occupation.getProduct().getName().equals(productName)) {
                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
15 个错误
=== END COMPILE LOG ===*/
