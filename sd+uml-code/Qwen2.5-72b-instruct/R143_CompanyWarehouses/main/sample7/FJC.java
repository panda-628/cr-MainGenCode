import java.util.*;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    /**
     * Retrieve all warehouses of the company.
     * @return A list of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Set the warehouses of the company.
     * @param warehouses The list of warehouses to set.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Find the locations of a specific product across all warehouses.
     * @param productName The name of the product.
     * @return A list of pairs containing the city and address of warehouses where the product is found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product.getName().equals(productName)) {
                    locations.add(Pair.of(warehouse.getCity(), warehouse.getAddress()));
                }
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse located in a specific city.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

    /**
     * Get the city of the warehouse.
     * @return The city of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Set the city of the warehouse.
     * @param city The city to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Get the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the warehouse.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the surface area of the warehouse.
     * @return The surface area in square meters.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Set the surface area of the warehouse.
     * @param surface The surface area in square meters.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Get the list of product occupations in the warehouse.
     * @return The list of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Set the list of product occupations in the warehouse.
     * @param occupations The list of product occupations to set.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieve the names of all toxic products in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the unique suppliers of products in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            uniqueSuppliers.add(occupation.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Check if the warehouse contains a specific product.
     * @param productName The name of the product to check.
     * @return True if the product is found, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents the relationship between a product and its occupation in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Get the volume occupied by the product.
     * @return The volume in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Set the volume occupied by the product.
     * @param volume The volume in cubic meters.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Get the product associated with this occupation.
     * @return The product.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Set the product associated with this occupation.
     * @param product The product to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with its properties.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Get the name of the product.
     * @return The product name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the product.
     * @param name The product name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Check if the product is toxic.
     * @return True if toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Set whether the product is toxic.
     * @param isToxic True if toxic, false otherwise.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Get the supplier of the product.
     * @return The supplier.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Set the supplier of the product.
     * @param supplier The supplier to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with its properties.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Get the name of the supplier.
     * @return The supplier name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the supplier.
     * @param name The supplier name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the address of the supplier.
     * @return The supplier address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the supplier.
     * @param address The supplier address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:36:10
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R143_CompanyWarehouses_sample12\src\FJC.java:2: 错误: 程序包org.apache.commons.lang3.tuple不存在
import org.apache.commons.lang3.tuple.Pair;
                                     ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R143_CompanyWarehouses_sample12\src\FJC.java:49: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R143_CompanyWarehouses_sample12\src\FJC.java:50: 错误: 找不到符号
        List<Pair<String, String>> locations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R143_CompanyWarehouses_sample12\src\FJC.java:55: 错误: 找不到符号
                    locations.add(Pair.of(warehouse.getCity(), warehouse.getAddress()));
                                  ^
  符号:   变量 Pair
  位置: 类 Company
4 个错误
=== END COMPILE LOG ===*/
