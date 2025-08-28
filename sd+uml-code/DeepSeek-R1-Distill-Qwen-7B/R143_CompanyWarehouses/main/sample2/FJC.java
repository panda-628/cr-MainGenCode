import java.util.ArrayList;
import java.util.List;

/**
 * Represents a warehouse containing products and their suppliers.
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
     * Retrieves the total volume of products supplied by a specific supplier.
     * @param supplierName the name of the supplier
     * @return the total volume as a string
     */
    public String countTotalVolumeBySupplier(String supplierName) {
        String totalVolume = "0.0";
        for (Warehouse w : warehouses) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product.getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    try {
                        double volume = Double.parseDouble(po.getVolume());
                        totalVolume += String.valueOf(volume);
                    } catch (NumberFormatException e) {
                        // Ignore invalid volume strings
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verifies that a warehouse contains a specific product.
     * @param productName the product name to verify
     * @return true if the product is found, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            if (po.getProduct().getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifies that the company contains a specific product by product name and returns its locations.
     * @param productName the product name to verify
     * @return a list of product locations as ProductLocation objects
     */
    public List<ProductLocation> findProductLocations(String productName) {
        List<ProductLocation> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product.getName().equalsIgnoreCase(productName)) {
                    ProductLocation location = new ProductLocation(w.getCity(), w.getAddress());
                    locations.add(location);
                }
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse containing products and their suppliers.
 */
 class Warehouse {
    private String city;
    private String address;
    private Surface surface;
    private List<ProductOccupation> occupations;

    public Warehouse(String city, String address, String surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = new ArrayList<>();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSurface() {
        return surface;
    }

    public void setSurface(String surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Returns a list of all toxic product names stored in the warehouse.
     * @param warehouse the warehouse to get the products from
     * @return a list of toxic product names
     */
    public List<String> getToxicProductNames() {
        List<String> toxic = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product.isToxic()) {
                toxic.add(product.getName());
            }
        }
        return toxic;
    }

    /**
     * Returns a list of all unique suppliers whose products are stored in the warehouse.
     * @param warehouse the warehouse to get the products from
     * @return a list of unique supplier names
     */
    public List<String> getUniqueSuppliers() {
        Set<String> unique = new HashSet<>();
        for (ProductOccupation po : getOccupations()) {
            unique.add(po.getSupplier().getName());
        }
        return new ArrayList<>(unique);
    }

    /**
     * Verifies if the warehouse contains a specific product.
     * @param productName the product name to verify
     * @return true if the product is found, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            if (po.getProduct().getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a product with a name, is toxic status, and a supplier.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    public Product(String name, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String getVolume() {
        return null; // TODO: Implement volume retrieval
    }

    public void setVolume(String volume) {
        // TODO: Implement volume setting
    }
}

/**
 * Represents a product occupation, linking a product to a warehouse.
 */
 class ProductOccupation {
    private Product product;
    private Supplier supplier;
    private String volume;

    public ProductOccupation(Product product, Supplier supplier, String volume) {
        this.product = product;
        this.supplier = supplier;
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }
}

/**
 * Represents a pair of strings, typically a city and an address.
 */
private static class ProductLocation {
    private String city;
    private String address;

    public ProductLocation(String city, String address) {
        this.city = city;
        this.address = address;
    }

    @Override
    public String toString() {
        return city + ", " + address;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:12:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:260: 错误: 此处不允许使用修饰符private,static
private static class ProductLocation {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:85: 错误: 找不到符号
    private Surface surface;
            ^
  符号:   类 Surface
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:223: 错误: 找不到符号
    private Supplier supplier;
            ^
  符号:   类 Supplier
  位置: 类 ProductOccupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:226: 错误: 找不到符号
    public ProductOccupation(Product product, Supplier supplier, String volume) {
                                              ^
  符号:   类 Supplier
  位置: 类 ProductOccupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:236: 错误: 找不到符号
    public Supplier getSupplier() {
           ^
  符号:   类 Supplier
  位置: 类 ProductOccupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:244: 错误: 找不到符号
    public void setSupplier(Supplier supplier) {
                            ^
  符号:   类 Supplier
  位置: 类 ProductOccupation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:177: 错误: 找不到符号
    private Supplier supplier;
            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:179: 错误: 找不到符号
    public Product(String name, boolean isToxic, Supplier supplier) {
                                                 ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:201: 错误: 找不到符号
    public Supplier getSupplier() {
           ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:205: 错误: 找不到符号
    public void setSupplier(Supplier supplier) {
                            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:51: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:149: 错误: 找不到符号
        Set<String> unique = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:149: 错误: 找不到符号
        Set<String> unique = new HashSet<>();
                                 ^
  符号:   类 HashSet
  位置: 类 Warehouse
13 个错误
=== END COMPILE LOG ===*/
