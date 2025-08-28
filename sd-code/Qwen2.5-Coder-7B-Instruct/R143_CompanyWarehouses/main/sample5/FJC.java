import java.util.*;

/**
 * Represents a product with attributes like name, toxicity, volume, and supplier.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    /**
     * Constructor to initialize the Product.
     * @param name Name of the product.
     * @param isToxic Whether the product is toxic.
     * @param volume Volume of the product in cubic meters.
     * @param supplier Supplier of the product.
     */
public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }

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

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with attributes like name and address.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Constructor to initialize the Supplier.
     * @param name Name of the supplier.
     * @param address Address of the supplier.
     */
public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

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

/**
 * Represents a warehouse with attributes like surface and address, and a list of products and suppliers.
 */
 class Warehouse {
    private double surface;
    private String address;
    private List<Product> products;
    private List<Supplier> suppliers;

    /**
     * Constructor to initialize the Warehouse.
     * @param surface Surface of the warehouse in square meters.
     * @param address Address of the warehouse.
     */
public Warehouse() {
        this.products = new ArrayList<>();
        this.suppliers = new ArrayList<>();
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
        this.products = new ArrayList<>();
        this.suppliers = new ArrayList<>();
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Adds a supplier to the warehouse.
     * @param supplier The supplier to add.
     */
    public void addSupplier(Supplier supplier) {
        suppliers.add(supplier);
    }

    /**
     * Retrieves a list of all toxic product names present in the warehouse.
     * @return List of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in the warehouse.
     * @return List of unique supplier names.
     */
    public List<String> getUniqueSupplierNames() {
        Set<String> supplierNames = new HashSet<>();
        for (Product product : products) {
            supplierNames.add(product.getSupplier().getName());
        }
        return new ArrayList<>(supplierNames);
    }

    // Getters and Setters
    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }
}

/**
 * Represents a company with a list of warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Constructor to initialize the Company.
     */
    public Company() {
        this.warehouses = new ArrayList<>();
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName Name of the supplier.
     * @return Total volume of products supplied by the supplier.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param warehouseName Name of the warehouse.
     * @param productName Name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProductInWarehouse(String warehouseName, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getName().equals(productName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName Name of the product.
     * @return List of warehouse cities and addresses if found, empty list otherwise.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    locations.add(warehouse.getAddress());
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
/*=== COMPILE LOG ===
2025-06-30 00:13:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
