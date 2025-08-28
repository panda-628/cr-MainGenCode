import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouse The warehouse to retrieve suppliers from.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers(Warehouse warehouse) {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (ProductOccupation occupation : warehouse.getOccupations()) {
            Supplier supplier = occupation.getProduct().getSupplier();
            if (!uniqueSuppliers.contains(supplier)) {
                uniqueSuppliers.add(supplier);
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product to search for.
     * @return A list of warehouse cities and addresses where the product is located.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> productLocations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                productLocations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return productLocations;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier to count the total volume for.
     * @return The total volume of products supplied by the specified supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    // Getter and setter methods
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }
}

/**
 * Represents a warehouse with stored merchandise.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Retrieve a list of all toxic product names present in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProductNames.add(occupation.getProduct().getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param productName The name of the product to verify.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    // Getter and setter methods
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

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }
}

/**
 * Represents the occupation of a product in a warehouse.
 */
class ProductOccupation {
    private double volume;
    private Product product;

    // Getter and setter methods
    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with its supplier information.
 */
class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    // Getter and setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

/**
 * Represents a supplier of products.
 */
class Supplier {
    private String name;
    private String address;

    // Getter and setter methods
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
/*=== COMPILE LOG ===
2025-06-29 04:26:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample3\src\FJC.java:31: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample3\src\FJC.java:32: 错误: 找不到符号
        List<Pair<String, String>> productLocations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample3\src\FJC.java:35: 错误: 找不到符号
                productLocations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                         ^
  符号:   类 Pair
  位置: 类 Company
3 个错误
=== END COMPILE LOG ===*/
