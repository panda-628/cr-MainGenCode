import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieve the list of warehouses.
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
     * @return List of products supplied by the supplier
     */
    public List<String> countTotalVolumeBySupplier(String supplierName) {
        List<String> products = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    products.add(occupation.getProduct().getName());
                }
            }
        }
        return products;
    }

    /**
     * Find the locations of a specific product within the company's warehouses.
     * @param productName Name of the product
     * @return List of warehouse cities and addresses where the product is located
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse with stored products.
 */
class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

    // Getters and setters for city, address, surface, and occupations

    /**
     * Retrieve the list of toxic product names present in the warehouse.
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
     * Retrieve the list of unique suppliers whose products are stored in the warehouse.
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
     * Check if the warehouse contains a specific product by product name.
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
 * Represents the occupation of a product in a warehouse.
 */
class ProductOccupation {
    private Double volume;
    private Product product;

    // Getters and setters for volume and product
}

/**
 * Represents a product with supplier information.
 */
class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    // Getters and setters for name, isToxic, and supplier
}

/**
 * Represents a supplier with name and address.
 */
class Supplier {
    private String name;
    private String address;

    // Getters and setters for name and address
}
/*=== COMPILE LOG ===
2025-06-29 04:26:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:48: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:34: 错误: 找不到符号
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                                                         ^
  符号:   方法 getOccupations()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:35: 错误: 找不到符号
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                              ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:36: 错误: 找不到符号
                    products.add(occupation.getProduct().getName());
                                           ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:49: 错误: 找不到符号
        List<Pair<String, String>> locations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:52: 错误: 找不到符号
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                  ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:52: 错误: 找不到符号
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                                  ^
  符号:   方法 getCity()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:52: 错误: 找不到符号
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                                                       ^
  符号:   方法 getAddress()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:77: 错误: 找不到符号
            if (occupation.getProduct().isToxic()) {
                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:78: 错误: 找不到符号
                toxicProducts.add(occupation.getProduct().getName());
                                            ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:91: 错误: 找不到符号
            Supplier supplier = occupation.getProduct().getSupplier();
                                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample5\src\FJC.java:106: 错误: 找不到符号
            if (occupation.getProduct().getName().equals(productName)) {
                          ^
  符号:   方法 getProduct()
  位置: 类型为ProductOccupation的变量 occupation
12 个错误
=== END COMPILE LOG ===*/
