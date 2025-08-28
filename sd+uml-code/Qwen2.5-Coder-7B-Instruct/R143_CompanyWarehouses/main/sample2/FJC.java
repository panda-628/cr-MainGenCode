import java.util.*;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseName The name of the warehouse to check.
     * @return A list of toxic product names, or an empty list if no toxic products are found or the warehouse does not exist.
     */
    public List<String> getToxicProductNames(String warehouseName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                return warehouse.getToxicProductNames();
            }
        }
        return new ArrayList<>();
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseName The name of the warehouse to check.
     * @return A list of unique suppliers, or an empty list if the warehouse contains no products or does not exist.
     */
    public List<Supplier> getUniqueSuppliers(String warehouseName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                return warehouse.getUniqueSuppliers();
            }
        }
        return new ArrayList<>();
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation productOccupation : warehouse.getOccupations()) {
                Product product = productOccupation.getProduct();
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += productOccupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verifies that a warehouse contains a specific product by product name.
     * @param warehouseName The name of the warehouse.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String warehouseName, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(warehouseName)) {
                for (ProductOccupation productOccupation : warehouse.getOccupations()) {
                    Product product = productOccupation.getProduct();
                    if (product.getName().equals(productName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Verifies that the company contains a specific product by product name and returns its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if the product is found, or an empty list if not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation productOccupation : warehouse.getOccupations()) {
                Product product = productOccupation.getProduct();
                if (product.getName().equals(productName)) {
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                }
            }
        }
        return locations;
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }
}

/**
 * Represents a warehouse with products and their respective occupations.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    // Getters and Setters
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

    /**
     * Retrieves a list of all toxic product names in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (ProductOccupation productOccupation : occupations) {
            Product product = productOccupation.getProduct();
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation productOccupation : occupations) {
            uniqueSuppliers.add(productOccupation.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Verifies if a warehouse contains a specific product by product name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation productOccupation : occupations) {
            Product product = productOccupation.getProduct();
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents the occupation of a product in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    // Getters and Setters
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
 * Represents a product with its details.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    // Getters and Setters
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
 * Represents a supplier with its details.
 */
 class Supplier {
    private String name;
    private String address;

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
/*=== COMPILE LOG ===
2025-06-28 21:39:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample2\src\FJC.java:80: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample2\src\FJC.java:81: 错误: 找不到符号
        List<Pair<String, String>> locations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample2\src\FJC.java:86: 错误: 找不到符号
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                      ^
  符号:   类 Pair
  位置: 类 Company
3 个错误
=== END COMPILE LOG ===*/
