import java.util.*;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieves all warehouses in the company.
     * @return List of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses for the company.
     * @param warehouses List of warehouses to set.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName Name of the supplier.
     * @return Total volume of products supplied by the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(productOccupation -> productOccupation.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Finds the locations of a specific product by product name.
     * @param productName Name of the product.
     * @return List of warehouse cities and addresses where the product is found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.containsProduct(productName))
                .map(warehouse -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                .collect(Collectors.toList());
    }
}

/**
 * Represents a warehouse in a company.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Retrieves the city where the warehouse is located.
     * @return City of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city where the warehouse is located.
     * @param city City of the warehouse to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retrieves the address of the warehouse.
     * @return Address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address Address of the warehouse to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieves the surface area of the warehouse.
     * @return Surface area of the warehouse.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface area of the warehouse.
     * @param surface Surface area of the warehouse to set.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Retrieves all product occupations in the warehouse.
     * @return List of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations for the warehouse.
     * @param occupations List of product occupations to set.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves the list of toxic product names in the warehouse.
     * @return List of toxic product names.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(productOccupation -> productOccupation.getProduct().isToxic())
                .map(productOccupation -> productOccupation.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the list of unique suppliers in the warehouse.
     * @return List of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(productOccupation -> productOccupation.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Checks if the warehouse contains a specific product by product name.
     * @param productName Name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(productOccupation -> productOccupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents the occupation of a product in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Retrieves the volume of the product occupation.
     * @return Volume of the product occupation.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume Volume of the product occupation to set.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Retrieves the product in the occupation.
     * @return Product in the occupation.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product in the occupation.
     * @param product Product in the occupation to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with a supplier.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Retrieves the name of the product.
     * @return Name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name Name of the product to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the product is toxic.
     * @return true if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets whether the product is toxic.
     * @param isToxic Whether the product is toxic to set.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Retrieves the supplier of the product.
     * @return Supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier Supplier of the product to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier of products.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Retrieves the name of the supplier.
     * @return Name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name Name of the supplier to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the address of the supplier.
     * @return Address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address Address of the supplier to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:39:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:43: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:46: 错误: 找不到符号
                .map(warehouse -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                                      ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:47: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:132: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample8\src\FJC.java:143: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Warehouse
5 个错误
=== END COMPILE LOG ===*/
