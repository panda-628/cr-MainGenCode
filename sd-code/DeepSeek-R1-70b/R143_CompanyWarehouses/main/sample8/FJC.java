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

 class Warehouse {
    private String address;
    private double surface;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    /**
     * Retrieves a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names; empty list if none or warehouse doesn't exist.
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
     * Retrieves a list of unique supplier names whose products are stored in this warehouse.
     * @return A list of unique supplier names; empty list if no products.
     */
    public List<String> getSupplierNames() {
        Set<String> supplierNames = new HashSet<>();
        for (Product product : products) {
            supplierNames.add(product.getSupplier().getName());
        }
        return new ArrayList<>(supplierNames);
    }

    /**
     * Checks if this warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product is present, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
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

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    /**
     * Counts the total volume of products supplied by a specific supplier in the company.
     * @param supplierName The name of the supplier.
     * @return The total volume; 0 if no products found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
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
     * Finds all warehouse locations where a specific product is stored.
     * @param productName The name of the product.
     * @return A list of warehouse addresses; empty list if product not found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getAddress());
            }
        }
        return locations;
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
}
/*=== COMPILE LOG ===
2025-06-29 20:32:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:76: 错误: 找不到符号
    private List<Product> products;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:88: 错误: 找不到符号
    public List<String> getToxicProductNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:102: 错误: 找不到符号
    public List<String> getSupplierNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:140: 错误: 找不到符号
    public List<Product> getProducts() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:144: 错误: 找不到符号
    public void setProducts(List<Product> products) {
                            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:158: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:186: 错误: 找不到符号
    public List<String> findProductLocations(String productName) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:196: 错误: 找不到符号
    public List<Warehouse> getWarehouses() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:200: 错误: 找不到符号
    public void setWarehouses(List<Warehouse> warehouses) {
                              ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:81: 错误: 找不到符号
        this.products = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:89: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:89: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:103: 错误: 找不到符号
        Set<String> supplierNames = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:103: 错误: 找不到符号
        Set<String> supplierNames = new HashSet<>();
                                        ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:107: 错误: 找不到符号
        return new ArrayList<>(supplierNames);
                   ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:161: 错误: 找不到符号
        this.warehouses = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:187: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample8\src\FJC.java:187: 错误: 找不到符号
        List<String> locations = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Company
18 个错误
=== END COMPILE LOG ===*/
