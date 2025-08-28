import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a Supplier with a name and address.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Constructs a Supplier with the given name and address.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Gets the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name The new name of the supplier.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the address of the supplier.
     * @return The address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address The new address of the supplier.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return Objects.equals(name, supplier.name) && Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

/**
 * Represents a Product with a name, toxicity status, volume, and supplier.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    /**
     * Constructs a Product with the given name, toxicity status, volume, and supplier.
     * @param name The name of the product.
     * @param isToxic Whether the product is toxic.
     * @param volume The volume of the product in cubic meters.
     * @param supplier The supplier of the product.
     */
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    /**
     * Gets the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name The new name of the product.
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
     * Sets the toxicity status of the product.
     * @param isToxic The new toxicity status of the product.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Gets the volume of the product.
     * @return The volume of the product in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product.
     * @param volume The new volume of the product in cubic meters.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Gets the supplier of the product.
     * @return The supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier The new supplier of the product.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return isToxic == product.isToxic && Double.compare(product.volume, volume) == 0 && Objects.equals(name, product.name) && Objects.equals(supplier, product.supplier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, isToxic, volume, supplier);
    }
}

/**
 * Represents a ProductOccupation with a volume and product.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Constructs a ProductOccupation with the given volume and product.
     * @param volume The volume of the product occupation in cubic meters.
     * @param product The product in the occupation.
     */
    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    /**
     * Gets the volume of the product occupation.
     * @return The volume of the product occupation in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume The new volume of the product occupation in cubic meters.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Gets the product in the occupation.
     * @return The product in the occupation.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product in the occupation.
     * @param product The new product in the occupation.
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductOccupation that = (ProductOccupation) o;
        return Double.compare(that.volume, volume) == 0 && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volume, product);
    }
}

/**
 * Represents a Warehouse with a city, address, surface, and product occupations.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

    /**
     * Constructs a Warehouse with the given city, address, and surface.
     * @param city The city where the warehouse is located.
     * @param address The address of the warehouse.
     * @param surface The surface of the warehouse in square meters.
     */
    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
    }

    /**
     * Gets the city where the warehouse is located.
     * @return The city where the warehouse is located.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city where the warehouse is located.
     * @param city The new city where the warehouse is located.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address The new address of the warehouse.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the surface of the warehouse.
     * @return The surface of the warehouse in square meters.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface of the warehouse.
     * @param surface The new surface of the warehouse in square meters.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Gets the list of product occupations in the warehouse.
     * @return The list of product occupations in the warehouse.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations in the warehouse.
     * @param occupations The new list of product occupations in the warehouse.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves a list of names of toxic products in the warehouse.
     * @return A list of names of toxic products in the warehouse.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(po -> po.getProduct().isToxic())
                .map(po -> po.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers whose products are stored in the warehouse.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(po -> po.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name.
     * @param supplierName The name of the supplier to count volumes for.
     * @return The total volume of products supplied by the specified supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return occupations.stream()
                .filter(po -> po.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(po -> po.getVolume())
                .sum();
    }

    /**
     * Verifies if the warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(po -> po.getProduct().getName().equals(productName));
    }
}

/**
 * Represents a Company with a list of warehouses.
 */
 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    /**
     * Constructs a Company with the given list of warehouses.
     * @param warehouses The list of warehouses in the company.
     */
    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Gets the list of warehouses in the company.
     * @return The list of warehouses in the company.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses in the company.
     * @param warehouses The new list of warehouses in the company.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier to count volumes for.
     * @return The total volume of products supplied by the specified supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .mapToDouble(w -> w.countTotalVolumeBySupplier(supplierName))
                .sum();
    }

    /**
     * Finds the locations of a specific product by name.
     * @param productName The name of the product to find.
     * @return A list of warehouse cities and addresses if found, empty list otherwise.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.containsProduct(productName))
                .map(w -> new Pair<>(w.getCity(), w.getAddress()))
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:39:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample1\src\FJC.java:407: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample1\src\FJC.java:410: 错误: 找不到符号
                .map(w -> new Pair<>(w.getCity(), w.getAddress()))
                              ^
  符号:   类 Pair
  位置: 类 Company
2 个错误
=== END COMPILE LOG ===*/
