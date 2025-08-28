import java.util.*;

 class Product {
    private String name;
    private double volume;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Constructs a new Product with the given name, volume, toxicity, and supplier.
     * @param name The name of the product.
     * @param volume The volume of the product in m^3.
     * @param isToxic Indicates if the product is toxic.
     * @param supplier The supplier of the product.
     */
public Product() {
    }
    public Product(String name, double volume, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.volume = volume;
        this.isToxic = isToxic;
        this.supplier = supplier;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setToxic(boolean toxic) {
        isToxic = toxic;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

 class Supplier {
    private String name;
    private String address;

    /**
     * Constructs a new Supplier with the given name and address.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getters and Setters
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

 class Warehouse {
    private double surface;
    private String address;
    private List<Product> products = new ArrayList<>();

    /**
     * Constructs a new Warehouse with the given surface and address.
     * @param surface The surface of the warehouse in m².
     * @param address The address of the warehouse.
     */
public Warehouse() {
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
    }

    // Getters and Setters
    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
        product.setSupplier(this);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
        product.setSupplier(null);
    }

    /**
     * Checks if the warehouse contains a product by name.
     * @param productName The name of the product to check.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return products.stream().anyMatch(p -> p.getName().equals(productName));
    }

    /**
     * Returns the locations (cities and addresses) of a product.
     * @param productName The name of the product to check.
     * @return A list of warehouse cities and addresses if found, empty list if not found.
     */
    public List<String> getProductLocations(String productName) {
        return products.stream()
                .filter(p -> p.getName().equals(productName))
                .map(p -> p.getSupplier().getName() + " - " + p.getSupplier().getAddress())
                .collect(Collectors.toList());
    }
}

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    /**
     * Constructs a new Company.
     */
    public Company() {
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return Collections.unmodifiableList(warehouses);
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove.
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Checks if the company contains a product by name.
     * @param productName The name of the product to check.
     * @return true if the product is in the company, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return warehouses.stream()
                .anyMatch(w -> w.containsProduct(productName));
    }

    /**
     * Returns the locations (cities and addresses) of a product.
     * @param productName The name of the product to check.
     * @return A list of warehouse cities and addresses if found, empty list if not found.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            locations.addAll(warehouse.getProductLocations(productName));
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:53:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:131: 错误: 不兼容的类型: Warehouse无法转换为Supplier
        product.setSupplier(this);
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:161: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Warehouse
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
