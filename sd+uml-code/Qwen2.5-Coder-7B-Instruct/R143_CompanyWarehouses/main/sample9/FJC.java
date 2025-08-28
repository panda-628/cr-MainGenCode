import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Gets the list of warehouses.
     * @return List of warehouses
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses.
     * @param warehouses List of warehouses
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier.
     * @param supplierName Name of the supplier
     * @return Total volume of products supplied by the supplier
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(occupation -> occupation.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Finds the locations of a product by product name.
     * @param productName Name of the product
     * @return List of warehouse cities and addresses where the product is located
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(occupation -> occupation.getProduct().getName().equals(productName))
                .map(occupation -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                .collect(Collectors.toList());
    }
}

/**
 * Represents a warehouse.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Gets the city of the warehouse.
     * @return City of the warehouse
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city of the warehouse.
     * @param city City of the warehouse
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the address of the warehouse.
     * @return Address of the warehouse
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address Address of the warehouse
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the surface of the warehouse.
     * @return Surface of the warehouse
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface of the warehouse.
     * @param surface Surface of the warehouse
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Gets the list of product occupations.
     * @return List of product occupations
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations.
     * @param occupations List of product occupations
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves toxic product names in the warehouse.
     * @return List of toxic product names
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(occupation -> occupation.getProduct().isToxic())
                .map(occupation -> occupation.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves unique suppliers in the warehouse.
     * @return List of unique suppliers
     */
    public Set<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(occupation -> occupation.getProduct().getSupplier())
                .collect(Collectors.toSet());
    }

    /**
     * Checks if the warehouse contains a specific product.
     * @param productName Name of the product
     * @return True if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents a product occupation.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Gets the volume of the product occupation.
     * @return Volume of the product occupation
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume Volume of the product occupation
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Gets the product.
     * @return Product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product.
     * @param product Product
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Gets the name of the product.
     * @return Name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name Name of the product
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the product is toxic.
     * @return True if the product is toxic, false otherwise
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets the toxicity of the product.
     * @param isToxic True if the product is toxic, false otherwise
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Gets the supplier of the product.
     * @return Supplier of the product
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier Supplier of the product
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Gets the name of the supplier.
     * @return Name of the supplier
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name Name of the supplier
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the address of the supplier.
     * @return Address of the supplier
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address Address of the supplier
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a pair of elements.
 */
 class Pair<K, V> {
    private K key;
    private V value;

    /**
     * Creates a pair with the specified key and value.
     * @param key Key
     * @param value Value
     */
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Gets the key.
     * @return Key
     */
    public K getKey() {
        return key;
    }

    /**
     * Gets the value.
     * @return Value
     */
    public V getValue() {
        return value;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:39:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:48: 错误: 找不到符号
                .map(occupation -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                                              ^
  符号:   变量 warehouse
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:48: 错误: 找不到符号
                .map(occupation -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                                                                   ^
  符号:   变量 warehouse
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:49: 错误: 不兼容的类型: 推论变量 T 具有不兼容的上限
                .collect(Collectors.toList());
                        ^
    等式约束条件：Pair<String,String>
    下限：Object
  其中, T是类型变量:
    T扩展已在方法 <T>toList()中声明的Object
3 个错误
=== END COMPILE LOG ===*/
