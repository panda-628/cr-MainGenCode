/**
 * Represents a Supplier with a name and address.
 */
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
}

/**
 * Represents a Product with its properties and supplier.
 */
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

/**
 * Represents a Warehouse with products and location details.
 */
class Warehouse {
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    /**
     * Adds a product to the warehouse.
     * @param product the product to add
     */
    public void addProduct(Product product) {
        this.products.add(product);
    }

    /**
     * Retrieves a list of all toxic product names in this warehouse.
     * @return list of toxic product names
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a list of unique supplier names whose products are in this warehouse.
     * @return list of unique supplier names
     */
    public List<String> getUniqueSuppliers() {
        Set<String> suppliers = new HashSet<>();
        for (Product product : products) {
            if (product.getSupplier() != null) {
                suppliers.add(product.getSupplier().getName());
            }
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Checks if this warehouse contains a specific product by name.
     * @param productName the name of the product to check
     * @return true if the product exists in the warehouse, false otherwise
     */
    public boolean hasProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents the Company with multiple warehouses.
 */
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
     * Adds a warehouse to the company.
     * @param warehouse the warehouse to add
     */
    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    /**
     * Calculates the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName the name of the supplier
     * @return total volume of products from the supplier
     */
    public double calculateTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier() != null && product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouse locations where a specific product is stored.
     * @param productName the name of the product to search for
     * @return list of warehouse addresses where the product is found
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.hasProduct(productName)) {
                locations.add(warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:29:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:85: 错误: 找不到符号
    private List<Product> products;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:109: 错误: 找不到符号
    public List<Product> getProducts() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:113: 错误: 找不到符号
    public void setProducts(List<Product> products) {
                            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:129: 错误: 找不到符号
    public List<String> getToxicProductNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:143: 错误: 找不到符号
    public List<String> getUniqueSuppliers() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:172: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:178: 错误: 找不到符号
    public List<Warehouse> getWarehouses() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:182: 错误: 找不到符号
    public void setWarehouses(List<Warehouse> warehouses) {
                              ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:216: 错误: 找不到符号
    public List<String> getProductLocations(String productName) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:90: 错误: 找不到符号
        this.products = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:130: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:130: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:144: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:144: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:150: 错误: 找不到符号
        return new ArrayList<>(suppliers);
                   ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:175: 错误: 找不到符号
        this.warehouses = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:217: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample7\src\FJC.java:217: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Company
18 个错误
=== END COMPILE LOG ===*/
