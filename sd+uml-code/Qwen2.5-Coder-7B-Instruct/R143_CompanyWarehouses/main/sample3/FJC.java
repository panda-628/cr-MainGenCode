import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Get the list of warehouses.
     * @return List of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Set the list of warehouses.
     * @param warehouses List of warehouses.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the company.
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
     * Find the locations of a specific product.
     * @param productName Name of the product.
     * @return List of cities and addresses where the product is stored.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation productOccupation : warehouse.getOccupations()) {
                if (productOccupation.getProduct().getName().equals(productName)) {
                    locations.add(String.format("%s, %s", warehouse.getCity(), warehouse.getAddress()));
                }
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse with multiple product occupations.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Get the city of the warehouse.
     * @return City of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Set the city of the warehouse.
     * @param city City of the warehouse.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Get the address of the warehouse.
     * @return Address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the warehouse.
     * @param address Address of the warehouse.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the surface of the warehouse.
     * @return Surface of the warehouse.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Set the surface of the warehouse.
     * @param surface Surface of the warehouse.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Get the list of product occupations in the warehouse.
     * @return List of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Set the list of product occupations in the warehouse.
     * @param occupations List of product occupations.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieve names of toxic products in the warehouse.
     * @return List of toxic product names.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve unique suppliers of products in the warehouse.
     * @return List of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (ProductOccupation productOccupation : occupations) {
            suppliers.add(productOccupation.getProduct().getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Check if the warehouse contains a specific product.
     * @param productName Name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation productOccupation : occupations) {
            if (productOccupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a product with a supplier, name, and toxicity.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Get the name of the product.
     * @return Name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the product.
     * @param name Name of the product.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Check if the product is toxic.
     * @return true if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Set the toxicity of the product.
     * @param isToxic true if the product is toxic, false otherwise.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Get the supplier of the product.
     * @return Supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Set the supplier of the product.
     * @param supplier Supplier of the product.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with a name and address.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Get the name of the supplier.
     * @return Name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the supplier.
     * @param name Name of the supplier.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the address of the supplier.
     * @return Address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the supplier.
     * @param address Address of the supplier.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a product occupation with a volume and product.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Get the volume of the product occupation.
     * @return Volume of the product occupation.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Set the volume of the product occupation.
     * @param volume Volume of the product occupation.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Get the product of the product occupation.
     * @return Product of the product occupation.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Set the product of the product occupation.
     * @param product Product of the product occupation.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:59:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
