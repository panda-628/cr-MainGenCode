package com.example.company management;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    /**
     * Retrieves all toxic products from a specific supplier.
     * @param supplierName The name of the supplier.
     * @return A list of product names that are toxic and supplied by the given name.
     */
    public List<String> getToxicProducts(String supplierName) {
        List<String> toxicProducts = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.isToxic() && product.getSupplier().getName().equals(supplierName)) {
                    toxicProducts.add(product.getName());
                }
            }
        }
        return toxicProducts;
    }

    /**
     * Checks if a product exists in the company.
     * @param productName The name of the product.
     * @return True if the product exists, false otherwise.
     */
    public boolean hasProduct(String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.hasProduct(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a product exists in a specific warehouse.
     * @param warehouse The warehouse to check.
     * @param productName The name of the product.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    private boolean hasProductInWarehouse(Warehouse warehouse, String productName) {
        for (Product product : warehouse.getProducts()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove.
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Gets the list of warehouse cities and addresses where a product exists.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if found; otherwise, an empty list.
     */
    public List<Warehouse> getProductLocations(String productName) {
        List<Warehouse> locations = new ArrayList<>();
        if (hasProduct(productName)) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.hasProduct(productName)) {
                    locations.add(warehouse.getCities().get(0) + ", " + warehouse.getAddress());
                }
            }
        }
        return locations;
    }

    /**
     * Gets the list of suppliers for a specific company.
     * @param supplierName The name of the supplier.
     * @return A list of supplier names if found; otherwise, an empty list.
     */
    public List<String> getSupplierNames(String supplierName) {
        List<String> suppliers = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    suppliers.add(product.getSupplier().getName());
                }
            }
        }
        return suppliers;
    }

    /**
     * Gets the list of toxic products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return A list of toxic product names if found; otherwise, an empty list.
     */
    public List<String> getToxicProductNames(String supplierName) {
        List<String> toxicProducts = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.isToxic() && product.getSupplier().getName().equals(supplierName)) {
                    toxicProducts.add(product.getName());
                }
            }
        }
        return toxicProducts;
    }

    /**
     * Gets the list of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return A list of product names if found; otherwise, an empty list.
     */
    public List<String> getSupplierProductNames(String supplierName) {
        List<String> products = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    products.add(product.getName());
                }
            }
        }
        return products;
    }

    /**
     * Gets the list of products by volume supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return A list of product names with their volume if found; otherwise, an empty list.
     */
    public List<Product> getSupplierVolumes(String supplierName) {
        List<Product> volumes = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    volumes.add(product);
                }
            }
        }
        return volumes;
    }
}

/**
 * Represents a warehouse with its address and surface area.
 */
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

    /**
     * Retrieves the list of products in the warehouse.
     * @param productName The name of the product to find.
     * @return True if the product exists, false otherwise.
     */
    public boolean hasProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a product exists in the warehouse.
     * @param product The product to check.
     * @param productName The name of the product.
     */
    public boolean hasProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a specific product exists in the warehouse.
     * @param product The product to check.
     * @param productName The name of the product.
     */
    private boolean hasProductInWarehouse(Warehouse warehouse, String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Gets the list of products in the warehouse.
     * @param productName The name of the product.
     * @return The product if found, null otherwise.
     */
    public Product getProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return product;
            }
        }
        return null;
    }

    /**
     * Gets the list of products in the warehouse.
     * @param productName The name of the product.
     * @return The product if found, null otherwise.
     */
    public Product getProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return product;
            }
        }
        return null;
    }

    /**
     * Gets the surface area of the warehouse.
     * @return The surface area.
     */
    public double getSurfaceArea() {
        return surfaceArea;
    }

    /**
     * Gets the address of the warehouse.
     * @return The address.
     */
    public String getAddress() {
        return address;
    }
}

/**
 * Represents a product with its name, supplier, toxicity, and volume.
 */
 class Product {
    private String name;
    private String supplier;
    private boolean isToxic;
    private double volume;

public Product() {
    }
    public Product(String name, String supplier, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    /**
     * Checks if a specific product exists in the warehouse.
     * @param product The product to check.
     */
    public boolean hasProduct(String productName) {
        for (Product p : productsInWarehouse) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a specific product exists in the warehouse.
     * @param product The product to check.
     */
    private boolean hasProductInWarehouse(Warehouse warehouse, String productName) {
        for (Product p : productsInWarehouse) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addToWarehouse(Warehouse warehouse) {
        warehouse.productsInWarehouse.add(this);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeFromWarehouse(Warehouse warehouse) {
        warehouse.productsInWarehouse.remove(this);
    }

    /**
     * Gets the list of products in the warehouse.
     * @param warehouse The warehouse to check.
     * @return The products in the warehouse.
     */
    public List<Product> getProductsInWarehouse(Warehouse warehouse) {
        return warehouse.productsInWarehouse;
    }

    /**
     * Gets the list of products in the warehouse.
     * @param warehouse The warehouse to check.
     * @return The products in the warehouse.
     */
    public List<Product> getProductsInWarehouse(Warehouse warehouse) {
        return warehouse.productsInWarehouse;
    }

    /**
     * Gets the name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the supplier of the product.
     */
    public String getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     */
    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    /**
     * Gets whether the product is toxic.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets whether the product is toxic.
     */
    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Gets the volume of the product.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:40:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample7\src\FJC.java:1: 错误: 需要';'
package com.example.company management;
                           ^
1 个错误
=== END COMPILE LOG ===*/
