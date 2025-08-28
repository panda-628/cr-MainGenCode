import java.util.*;

 class Supplier {
    private String name;
    private String address;

public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

 class Product {
    private String name;
    private Supplier supplier;
    private boolean isToxic;
    private double volume;

public Product() {
    }
    public Product(String name, Supplier supplier, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

 class Warehouse {
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public void removeProduct(Product product) {
        this.products.remove(product);
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        this.warehouses.remove(warehouse);
    }

    /**
     * Retrieve a list of all toxic product names present in a specific warehouse.
     * 
     * @param warehouseAddress The address of the warehouse to check.
     * @return A list of toxic product names; empty list if none or warehouse not found.
     */
    public List<String> retrieveToxicProductsInWarehouse(String warehouseAddress) {
        List<String> toxicProducts = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseAddress)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.isToxic()) {
                        toxicProducts.add(product.getName());
                    }
                }
                break;
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in a specific warehouse.
     * 
     * @param warehouseAddress The address of the warehouse to check.
     * @return A list of unique supplier names; empty list if none or warehouse not found.
     */
    public List<String> retrieveSuppliersInWarehouse(String warehouseAddress) {
        List<String> suppliers = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseAddress)) {
                Set<String> uniqueSuppliers = new HashSet<>();
                for (Product product : warehouse.getProducts()) {
                    uniqueSuppliers.add(product.getSupplier().getName());
                }
                suppliers.addAll(uniqueSuppliers);
                break;
            }
        }
        return suppliers;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within the company.
     * 
     * @param supplierName The name of the supplier.
     * @return The total volume; 0 if no products found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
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
     * 
     * @param warehouseAddress The address of the warehouse to check.
     * @param productName The name of the product to find.
     * @return true if the product is in the warehouse; false otherwise.
     */
    public boolean verifyProductInWarehouse(String warehouseAddress, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseAddress)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getName().equals(productName)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /**
     * Verify that the company contains a specific product and return its locations.
     * 
     * @param productName The name of the product to find.
     * @return A list of warehouse addresses where the product is found; empty list if not found.
     */
    public List<String> verifyProductInCompany(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    locations.add(warehouse.getAddress());
                    break;
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:48:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
