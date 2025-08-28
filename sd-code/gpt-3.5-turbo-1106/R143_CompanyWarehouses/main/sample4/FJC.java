import java.util.ArrayList;
import java.util.List;

class Supplier {
    private String name;
    private String address;

    // Getter and setter methods

    /**
     * Constructor for Supplier class
     * @param name The name of the supplier
     * @param address The address of the supplier
     */
public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and setter methods

    /**
     * Constructor for Product class
     * @param name The name of the product
     * @param isToxic Boolean indicating whether the product is toxic
     * @param volume The volume of the product
     * @param supplier The supplier of the product
     */
public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and setter methods

    /**
     * Constructor for Warehouse class
     * @param city The city where the warehouse is located
     * @param address The address of the warehouse
     * @param surface The surface area of the warehouse
     */
public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    /**
     * Retrieve a list of all toxic product names present in the warehouse
     * @return A list of toxic product names
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic) {
                toxicProductNames.add(product.name);
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in the warehouse
     * @return A list of unique suppliers
     */
    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (Product product : products) {
            if (!uniqueSuppliers.contains(product.supplier)) {
                uniqueSuppliers.add(product.supplier);
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name
     * @param supplierName The name of the supplier
     * @return The total volume of products supplied by the supplier
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products) {
            if (product.supplier.name.equals(supplierName)) {
                totalVolume += product.volume;
            }
        }
        return totalVolume;
    }

    /**
     * Verify if the warehouse contains a specific product by product name
     * @param productName The name of the product
     * @return True if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.name.equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verify if the company contains a specific product by product name and return its locations
     * @param productName The name of the product
     * @return A list of warehouse cities and addresses where the product is found
     */
    public List<String> getProductLocations(String productName) {
        List<String> productLocations = new ArrayList<>();
        for (Product product : products) {
            if (product.name.equals(productName)) {
                productLocations.add(this.city + ", " + this.address);
            }
        }
        return productLocations;
    }
}

 class Company {
    private List<Warehouse> warehouses;

    // Getter and setter methods

    /**
     * Constructor for Company class
     */
    public Company() {
        this.warehouses = new ArrayList<>();
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:09:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:72: 错误: isToxic 在 Product 中是 private 访问控制
            if (product.isToxic) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:73: 错误: name 在 Product 中是 private 访问控制
                toxicProductNames.add(product.name);
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:86: 错误: supplier 在 Product 中是 private 访问控制
            if (!uniqueSuppliers.contains(product.supplier)) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:87: 错误: supplier 在 Product 中是 private 访问控制
                uniqueSuppliers.add(product.supplier);
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:101: 错误: supplier 在 Product 中是 private 访问控制
            if (product.supplier.name.equals(supplierName)) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:101: 错误: name 在 Supplier 中是 private 访问控制
            if (product.supplier.name.equals(supplierName)) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:102: 错误: volume 在 Product 中是 private 访问控制
                totalVolume += product.volume;
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:115: 错误: name 在 Product 中是 private 访问控制
            if (product.name.equals(productName)) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample4\src\FJC.java:130: 错误: name 在 Product 中是 private 访问控制
            if (product.name.equals(productName)) {
                       ^
9 个错误
=== END COMPILE LOG ===*/
