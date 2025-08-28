class Supplier {
    private String name;
    private String address;

    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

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

class ProductOccupation {
    private double volume;
    private Product product;

    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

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

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = new java.util.ArrayList<>();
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

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public java.util.List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(java.util.List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves a list of names of toxic products in this warehouse.
     * @return A list of product names that are toxic. Empty list if none or warehouse is empty.
     */
    public java.util.List<String> getToxicProductNames() {
        java.util.List<String> toxicProducts = new java.util.ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in this warehouse.
     * @return A list of unique Supplier objects. Empty list if no products or warehouse is empty.
     */
    public java.util.List<Supplier> getUniqueSuppliers() {
        java.util.Set<Supplier> uniqueSuppliers = new java.util.HashSet<>();
        for (ProductOccupation occupation : occupations) {
            uniqueSuppliers.add(occupation.getProduct().getSupplier());
        }
        return new java.util.ArrayList<>(uniqueSuppliers);
    }

    /**
     * Checks if this warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product is found in the warehouse, false otherwise.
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

class Company {
    private java.util.List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new java.util.ArrayList<>();
    }

    public java.util.List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(java.util.List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier within this company.
     * @param supplierName The name of the supplier to check.
     * @return The total volume in cubic meters. Returns 0.0 if no products are found.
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
     * Finds all warehouse locations where a specific product is stored.
     * @param productName The name of the product to locate.
     * @return A list of pairs containing the city and address of each warehouse storing the product.
     *         Empty list if the product is not found.
     */
    public java.util.List<LocationPair> findProductLocations(String productName) {
        java.util.List<LocationPair> locations = new java.util.ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new LocationPair(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }

    public static class LocationPair {
        private String city;
        private String address;

        public LocationPair(String city, String address) {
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
/*=== COMPILE LOG ===
2025-06-28 16:41:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R143_CompanyWarehouses_sample6\src\FJC.java:93: 错误: 找不到符号
    private List<ProductOccupation> occupations;
            ^
  符号:   类 List
  位置: 类 Warehouse
1 个错误
=== END COMPILE LOG ===*/
