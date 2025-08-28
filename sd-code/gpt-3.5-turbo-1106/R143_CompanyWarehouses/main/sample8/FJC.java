/**
 * Class to represent a product.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and setter methods for all private properties

    /**
     * Retrieve the name of the product.
     * @return The name of the product.
     */
public Product() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the product.
     * @param name The name of the product.
     */
    public void setName(String name) {
        this.name = name;
    }

    // More getter and setter methods for other properties
}

/**
 * Class to represent a supplier.
 */
 class Supplier {
    private String name;
    private String address;

    // Getter and setter methods for all private properties

    /**
     * Retrieve the name of the supplier.
     * @return The name of the supplier.
     */
public Supplier() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the supplier.
     * @param name The name of the supplier.
     */
    public void setName(String name) {
        this.name = name;
    }

    // More getter and setter methods for other properties
}

/**
 * Class to represent a warehouse.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and setter methods for all private properties

    /**
     * Retrieve the list of all toxic product names present in the warehouse.
     * @return A list of toxic product names.
     */
public Warehouse() {
    }
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique supplier names.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Count the total volume of products supplied by a specific supplier name.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the specified supplier.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify if the warehouse contains a specific product by name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verify if the company contains a specific product by name and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is found.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                locations.add(this.city + ", " + this.address);
            }
        }
        return locations;
    }

    // More methods for adding/removing products, etc.
}
/*=== COMPILE LOG ===
2025-06-29 15:09:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:66: 错误: 找不到符号
    private List<Product> products;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:74: 错误: 找不到符号
    public List<String> getToxicProductNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:88: 错误: 找不到符号
    public List<String> getUniqueSuppliers() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:130: 错误: 找不到符号
    public List<String> getProductLocations(String productName) {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:75: 错误: 找不到符号
        List<String> toxicProductNames = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:75: 错误: 找不到符号
        List<String> toxicProductNames = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:77: 错误: 找不到符号
            if (product.isToxic()) {
                       ^
  符号:   方法 isToxic()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:89: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:89: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
                                          ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:91: 错误: 找不到符号
            uniqueSuppliers.add(product.getSupplier().getName());
                                       ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:93: 错误: 找不到符号
        return new ArrayList<>(uniqueSuppliers);
                   ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:104: 错误: 找不到符号
            if (product.getSupplier().getName().equals(supplierName)) {
                       ^
  符号:   方法 getSupplier()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:105: 错误: 找不到符号
                totalVolume += product.getVolume();
                                      ^
  符号:   方法 getVolume()
  位置: 类型为Product的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:131: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample8\src\FJC.java:131: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Warehouse
15 个错误
=== END COMPILE LOG ===*/
