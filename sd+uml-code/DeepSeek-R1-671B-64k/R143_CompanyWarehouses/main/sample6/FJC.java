import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier to filter by.
     * @return The total volume occupied by products from the supplier. Returns 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product != null) {
                    Supplier supplier = product.getSupplier();
                    if (supplier != null && supplier.getName().equals(supplierName)) {
                        totalVolume += occupation.getVolume();
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Find all warehouse locations where a specific product is stored.
     * @param productName The name of the product to search for.
     * @return A list of pairs containing city and address of warehouses where the product is found. Returns an empty list if the product is not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }

    public static class Pair<A, B> {
        private final A first;
        private final B second;

        public Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        public A getFirst() {
            return first;
        }

        public B getSecond() {
            return second;
        }
    }
}

class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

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
        if (this.occupations != null) {
            for (ProductOccupation occupation : this.occupations) {
                occupation.setWarehouse(null);
            }
        }
        this.occupations = occupations;
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                occupation.setWarehouse(this);
            }
        }
    }

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names. Returns an empty list if no toxic products are found.
     */
    public List<String> getToxicProductNames() {
        Set<String> toxicNames = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return new ArrayList<>(toxicNames);
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers. Returns an empty list if no suppliers are found.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null) {
                Supplier supplier = product.getSupplier();
                if (supplier != null) {
                    suppliers.add(supplier);
                }
            }
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Verify if this warehouse contains a product with the specified name.
     * @param productName The name of the product to check.
     * @return true if the product is present, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

class ProductOccupation {
    private Double volume;
    private Product product;
    private Warehouse warehouse;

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
        if (this.product == product) {
            return;
        }
        Product oldProduct = this.product;
        this.product = product;
        if (oldProduct != null) {
            oldProduct.getProductOccupations().remove(this);
        }
        if (product != null) {
            product.getProductOccupations().add(this);
        }
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        if (this.warehouse == warehouse) {
            return;
        }
        Warehouse oldWarehouse = this.warehouse;
        this.warehouse = warehouse;
        if (oldWarehouse != null) {
            oldWarehouse.getOccupations().remove(this);
        }
        if (warehouse != null && !warehouse.getOccupations().contains(this)) {
            warehouse.getOccupations().add(this);
        }
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;
    private List<ProductOccupation> productOccupations = new ArrayList<>();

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

    public List<ProductOccupation> getProductOccupations() {
        return productOccupations;
    }

    public void setProductOccupations(List<ProductOccupation> productOccupations) {
        this.productOccupations = productOccupations;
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
2025-06-27 13:12:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
