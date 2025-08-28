import java.util.*;
import java.util.stream.Collectors;

class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieves all warehouses.
     * @return the list of warehouses
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses.
     * @param warehouses the list of warehouses to set
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier.
     * @param supplierName the name of the supplier
     * @return the total volume of products supplied by the supplier
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(occupation -> occupation.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Finds the locations of a specific product.
     * @param productName the name of the product
     * @return a list of locations where the product is stored
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(occupation -> occupation.getProduct().getName().equals(productName))
                .map(occupation -> warehouse.getCity() + ", " + warehouse.getAddress())
                .collect(Collectors.toList());
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Retrieves the city of the warehouse.
     * @return the city of the warehouse
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city of the warehouse.
     * @param city the city of the warehouse
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retrieves the address of the warehouse.
     * @return the address of the warehouse
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address the address of the warehouse
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieves the surface of the warehouse.
     * @return the surface of the warehouse
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface of the warehouse.
     * @param surface the surface of the warehouse
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Retrieves the list of product occupations.
     * @return the list of product occupations
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations.
     * @param occupations the list of product occupations
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves the names of toxic products in the warehouse.
     * @return the list of toxic product names
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(occupation -> occupation.getProduct().isToxic())
                .map(occupation -> occupation.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the unique suppliers for the warehouse.
     * @return the list of unique suppliers
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(occupation -> occupation.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Checks if the warehouse contains a specific product.
     * @param productName the name of the product
     * @return true if the product is in the warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Retrieves the volume of the product occupation.
     * @return the volume of the product occupation
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume the volume of the product occupation
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Retrieves the product.
     * @return the product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product.
     * @param product the product
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Retrieves the name of the product.
     * @return the name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name the name of the product
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the product is toxic.
     * @return true if the product is toxic, false otherwise
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets whether the product is toxic.
     * @param isToxic whether the product is toxic
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Retrieves the supplier of the product.
     * @return the supplier of the product
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier the supplier of the product
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

class Supplier {
    private String name;
    private String address;

    /**
     * Retrieves the name of the supplier.
     * @return the name of the supplier
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name the name of the supplier
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the address of the supplier.
     * @return the address of the supplier
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address the address of the supplier
     */
    public void setAddress(String address) {
        this.address = address;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:39:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample6\src\FJC.java:45: 错误: 找不到符号
                .map(occupation -> warehouse.getCity() + ", " + warehouse.getAddress())
                                   ^
  符号:   变量 warehouse
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample6\src\FJC.java:45: 错误: 找不到符号
                .map(occupation -> warehouse.getCity() + ", " + warehouse.getAddress())
                                                                ^
  符号:   变量 warehouse
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample6\src\FJC.java:46: 错误: 不兼容的类型: 推论变量 T 具有不兼容的上限
                .collect(Collectors.toList());
                        ^
    等式约束条件：String
    下限：Object
  其中, T是类型变量:
    T扩展已在方法 <T>toList()中声明的Object
3 个错误
=== END COMPILE LOG ===*/
