class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier across all warehouses in the company.
     * @param supplierName The name of the supplier to search for.
     * @return The total volume in cubic meters. Returns 0.0 if no products are found.
     * @throws IllegalArgumentException If the supplierName is null or empty.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        if (supplierName == null || supplierName.isEmpty()) {
            throw new IllegalArgumentException("Supplier name must not be null or empty.");
        }
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouse locations where a specific product is stored.
     * @param productName The name of the product to search for.
     * @return A list of Pair objects containing the city and address of each warehouse storing the product.
     *         Returns an empty list if the product is not found.
     * @throws IllegalArgumentException If the productName is null or empty.
     */
    public List<Pair> findProductLocations(String productName) {
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name must not be null or empty.");
        }
        List<Pair> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }

    public static class Pair {
        private String city;
        private String address;

        public Pair(String city, String address) {
            this.city = city;
            this.address = address;
        }

        public String getCity() {
            return city;
        }

        public String getAddress() {
            return address;
        }
    }
}

class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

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

    public Double getSurface() {
        return surface;
    }

    public void setSurface(Double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves a list of names of toxic products stored in this warehouse.
     * @return A list of product names. Returns an empty list if no toxic products are found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProducts.add(occupation.getProduct().getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in this warehouse.
     * @return A list of Supplier objects. Returns an empty list if no products are found.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            uniqueSuppliers.add(occupation.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Checks if this warehouse contains a specific product by name.
     * @param productName The name of the product to check for.
     * @return True if the product is found in the warehouse, false otherwise.
     * @throws IllegalArgumentException If the productName is null or empty.
     */
    public boolean containsProduct(String productName) {
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name must not be null or empty.");
        }
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

class ProductOccupation {
    private Double volume;
    private Product product;

    public Double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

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

class Supplier {
    private String name;
    private String address;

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
2025-06-28 16:40:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:2: 错误: 找不到符号
    private List<Warehouse> warehouses;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:4: 错误: 找不到符号
    public List<Warehouse> getWarehouses() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:8: 错误: 找不到符号
    public void setWarehouses(List<Warehouse> warehouses) {
                              ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:40: 错误: 找不到符号
    public List<Pair> findProductLocations(String productName) {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:76: 错误: 找不到符号
    private List<ProductOccupation> occupations;
            ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:102: 错误: 找不到符号
    public List<ProductOccupation> getOccupations() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:106: 错误: 找不到符号
    public void setOccupations(List<ProductOccupation> occupations) {
                               ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:114: 错误: 找不到符号
    public List<String> getToxicProductNames() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:128: 错误: 找不到符号
    public List<Supplier> getUniqueSuppliers() {
           ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:44: 错误: 找不到符号
        List<Pair> locations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:44: 错误: 找不到符号
        List<Pair> locations = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:115: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:115: 错误: 找不到符号
        List<String> toxicProducts = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:129: 错误: 找不到符号
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:129: 错误: 找不到符号
        Set<Supplier> uniqueSuppliers = new HashSet<>();
                                            ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample2\src\FJC.java:133: 错误: 找不到符号
        return new ArrayList<>(uniqueSuppliers);
                   ^
  符号:   类 ArrayList
  位置: 类 Warehouse
16 个错误
=== END COMPILE LOG ===*/
