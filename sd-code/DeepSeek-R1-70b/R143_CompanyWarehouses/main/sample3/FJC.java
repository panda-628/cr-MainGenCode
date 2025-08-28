/**
 * Represents a supplier with a name and address.
 */
class Supplier {
    private String name;
    private String address;

    /**
     * Constructs a Supplier with the given name and address.
     * @param name Supplier's name.
     * @param address Supplier's address.
     */
public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

/**
 * Represents a product with name, toxicity, volume, supplier, and the warehouses it's stored in.
 */
class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;
    private List<Warehouse> warehouses;

    /**
     * Constructs a Product with the given parameters.
     * @param name Product's name.
     * @param isToxic Whether the product is toxic.
     * @param volume Volume of the product in m³.
     * @param supplier The product's supplier.
     */
public Product() {
        this.warehouses = new ArrayList<>();
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
        this.warehouses = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isToxic() { return isToxic; }
    public void setToxic(boolean toxic) { isToxic = toxic; }
    public double getVolume() { return volume; }
    public void setVolume(double volume) { this.volume = volume; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public List<Warehouse> getWarehouses() { return warehouses; }
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }
    public void addWarehouse(Warehouse warehouse) { this.warehouses.add(warehouse); }
}

/**
 * Represents a warehouse with an address, surface area, and list of products.
 */
class Warehouse {
    private String address;
    private double surface;
    private List<Product> products;

    /**
     * Constructs a Warehouse with the given address and surface area.
     * @param address Warehouse's address.
     * @param surface Warehouse's surface area in m².
     */
public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    // Getters and setters
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getSurface() { return surface; }
    public void setSurface(double surface) { this.surface = surface; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
    public void addProduct(Product product) {
        this.products.add(product);
        product.addWarehouse(this);
    }
    public void removeProduct(Product product) {
        this.products.remove(product);
        product.getWarehouses().remove(this);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Warehouse that = (Warehouse) obj;
        return Objects.equals(getAddress(), that.getAddress());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getAddress());
    }
}

/**
 * Represents a company with warehouses and products, providing methods to compute required data.
 */
class Company {
    private List<Warehouse> warehouses;
    private Map<String, Product> products;

    /**
     * Constructs a Company with empty lists for warehouses and products.
     */
    public Company() {
        this.warehouses = new ArrayList<>();
        this.products = new HashMap<>();
    }

    // Getters and setters
    public List<Warehouse> getWarehouses() { return warehouses; }
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }
    public Map<String, Product> getProducts() { return products; }
    public void setProducts(Map<String, Product> products) { this.products = products; }
    public void addWarehouse(Warehouse warehouse) { 
        if (!this.warehouses.contains(warehouse)) {
            this.warehouses.add(warehouse);
        }
    }
    public void addProduct(String name, boolean isToxic, double volume, Supplier supplier) {
        if (!this.products.containsKey(name)) {
            Product product = new Product(name, isToxic, volume, supplier);
            this.products.put(name, product);
        }
    }
    public void addProductToWarehouse(String productName, Warehouse warehouse) {
        if (!this.warehouses.contains(warehouse)) {
            return;
        }
        Product product = this.products.get(productName);
        if (product != null) {
            warehouse.addProduct(product);
        }
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * @param warehouse The warehouse to check for toxic products.
     * @return A list of toxic product names. Empty list if no toxic products or warehouse not found.
     */
    public List<String> retrieveToxicProductsInWarehouse(Warehouse warehouse) {
        List<String> toxicProducts = new ArrayList<>();
        if (!this.warehouses.contains(warehouse)) {
            return toxicProducts;
        }
        for (Product product : warehouse.getProducts()) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouse The warehouse to check for suppliers.
     * @return A list of unique supplier names. Empty list if no products or warehouse not found.
     */
    public List<String> retrieveUniqueSuppliersInWarehouse(Warehouse warehouse) {
        Set<String> supplierNames = new HashSet<>();
        if (!this.warehouses.contains(warehouse)) {
            return new ArrayList<>();
        }
        for (Product product : warehouse.getProducts()) {
            Supplier supplier = product.getSupplier();
            if (supplier != null) {
                supplierNames.add(supplier.getName());
            }
        }
        return new ArrayList<>(supplierNames);
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier to check.
     * @return The total volume of products from the supplier. Returns 0 if no products found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Product product : this.products.values()) {
            Supplier supplier = product.getSupplier();
            if (supplier != null && supplier.getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @param warehouse The warehouse to check.
     * @return True if the warehouse contains the product, false otherwise.
     */
    public boolean verifyProductInWarehouse(String productName, Warehouse warehouse) {
        if (!this.warehouses.contains(warehouse)) {
            return false;
        }
        Product product = this.products.get(productName);
        if (product == null) {
            return false;
        }
        return product.getWarehouses().contains(warehouse);
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product to check.
     * @return A list of warehouse addresses where the product is stored. Empty list if product not found.
     */
    public List<String> verifyProductInCompany(String productName) {
        Product product = this.products.get(productName);
        if (product == null) {
            return new ArrayList<>();
        }
        List<String> warehouseAddresses = new ArrayList<>();
        for (Warehouse warehouse : product.getWarehouses()) {
            warehouseAddresses.add(warehouse.getAddress());
        }
        return warehouseAddresses;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:34:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:33: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:59: 错误: 找不到符号
    public List<Warehouse> getWarehouses() { return warehouses; }
           ^
  符号:   类 List
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:60: 错误: 找不到符号
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }
                              ^
  符号:   类 List
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:70: 错误: 找不到符号
    private List<Product> products;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:88: 错误: 找不到符号
    public List<Product> getProducts() { return products; }
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:89: 错误: 找不到符号
    public void setProducts(List<Product> products) { this.products = products; }
                            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:117: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:118: 错误: 找不到符号
    private Map<String, Product> products;
            ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:129: 错误: 找不到符号
    public List<Warehouse> getWarehouses() { return warehouses; }
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:130: 错误: 找不到符号
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }
                              ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:131: 错误: 找不到符号
    public Map<String, Product> getProducts() { return products; }
           ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:132: 错误: 找不到符号
    public void setProducts(Map<String, Product> products) { this.products = products; }
                            ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:159: 错误: 找不到符号
    public List<String> retrieveToxicProductsInWarehouse(Warehouse warehouse) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:177: 错误: 找不到符号
    public List<String> retrieveUniqueSuppliersInWarehouse(Warehouse warehouse) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:229: 错误: 找不到符号
    public List<String> verifyProductInCompany(String productName) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:47: 错误: 找不到符号
        this.warehouses = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:80: 错误: 找不到符号
        this.products = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:104: 错误: 找不到符号
        return Objects.equals(getAddress(), that.getAddress());
               ^
  符号:   变量 Objects
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:109: 错误: 找不到符号
        return Objects.hash(getAddress());
               ^
  符号:   变量 Objects
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:124: 错误: 找不到符号
        this.warehouses = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:125: 错误: 找不到符号
        this.products = new HashMap<>();
                            ^
  符号:   类 HashMap
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:160: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:160: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:178: 错误: 找不到符号
        Set<String> supplierNames = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:178: 错误: 找不到符号
        Set<String> supplierNames = new HashSet<>();
                                        ^
  符号:   类 HashSet
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:180: 错误: 找不到符号
            return new ArrayList<>();
                       ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:188: 错误: 找不到符号
        return new ArrayList<>(supplierNames);
                   ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:232: 错误: 找不到符号
            return new ArrayList<>();
                       ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:234: 错误: 找不到符号
        List<String> warehouseAddresses = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample3\src\FJC.java:234: 错误: 找不到符号
        List<String> warehouseAddresses = new ArrayList<>();
                                              ^
  符号:   类 ArrayList
  位置: 类 Company
30 个错误
=== END COMPILE LOG ===*/
