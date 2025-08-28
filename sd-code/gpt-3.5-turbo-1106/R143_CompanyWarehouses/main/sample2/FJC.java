/**
 * Class representing a Product.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and setter methods for all private fields

    /**
     * Check if the product is toxic.
     * @return true if the product is toxic, false otherwise.
     */
public Product() {
    }
    public boolean isToxic() {
        return isToxic;
    }
}

/**
 * Class representing a Supplier.
 */
 class Supplier {
    private String name;
    private String address;

    // Getter and setter methods for all private fields
public Supplier() {
    }
}

/**
 * Class representing a Warehouse.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and setter methods for all private fields

    /**
     * Retrieve a list of all toxic product names present in the warehouse.
     * @return A list of toxic product names.
     */
public Warehouse() {
    }
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for(Product product : products) {
            if(product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique supplier names.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for(Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the warehouse.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for(Product product : products) {
            if(product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify if the warehouse contains a specific product by product name.
     * @param productName The name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for(Product product : products) {
            if(product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Class representing the Company.
 */
 class Company {
    private List<Warehouse> warehouses;

    // Getter and setter methods for all private fields

    /**
     * Verify if the company contains a specific product by product name and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is found.
     */
public Company() {
    }
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for(Warehouse warehouse : warehouses) {
            if(warehouse.containsProduct(productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:09:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:38: 错误: 找不到符号
    private List<Product> products;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:46: 错误: 找不到符号
    public List<String> getToxicProductNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:60: 错误: 找不到符号
    public List<String> getUniqueSuppliers() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:102: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:111: 错误: 找不到符号
    public List<String> findProductLocations(String productName) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:47: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:47: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:50: 错误: 找不到符号
                toxicProducts.add(product.getName());
                                         ^
  符号:   方法 getName()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:61: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:61: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
                                          ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:63: 错误: 找不到符号
            uniqueSuppliers.add(product.getSupplier().getName());
                                       ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:65: 错误: 找不到符号
        return new ArrayList<>(uniqueSuppliers);
                   ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:76: 错误: 找不到符号
            if(product.getSupplier().getName().equals(supplierName)) {
                      ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:77: 错误: 找不到符号
                totalVolume += product.getVolume();
                                      ^
  符号:   方法 getVolume()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:90: 错误: 找不到符号
            if(product.getName().equals(productName)) {
                      ^
  符号:   方法 getName()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:112: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:112: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:115: 错误: 找不到符号
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
                                       ^
  符号:   方法 getCity()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample2\src\FJC.java:115: 错误: 找不到符号
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
                                                                    ^
  符号:   方法 getAddress()
  位置: 类型为Warehouse的变量 warehouse
19 个错误
=== END COMPILE LOG ===*/
