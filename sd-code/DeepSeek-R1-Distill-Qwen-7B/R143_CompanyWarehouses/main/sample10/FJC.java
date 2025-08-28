package com.example.companywarehouses;

import java.util.ArrayList;
import java.util.List;

 class Product {
    private String name;
    private Product supplier;
    private double volume;
    private boolean isToxic;

public Product() {
    }
    public Product(String name, Product supplier, double volume, boolean isToxic) {
        this.name = name;
        this.supplier = supplier;
        this.volume = volume;
        this.isToxic = isToxic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Product getSupplier() {
        return supplier;
    }

    public void setSupplier(Product supplier) {
        this.supplier = supplier;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }
}

 class Warehouse {
    private String surfaceArea;
    private String address;
    private List<Product> products;

public Warehouse() {
    }
    public Warehouse(String surfaceArea, String address, List<Product> products) {
        this.surfaceArea = surfaceArea;
        this.address = address;
        this.products = products;
    }

    public String getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(String surfaceArea) {
        this.surfaceArea = surfaceArea;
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

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public boolean containsProduct(String productName) {
        for (Product p : products) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (Product p : products) {
            if (p.isToxic) {
                toxicProducts.add(p.getName());
            }
        }
        return toxicProducts;
    }

    public List<String> getUniqueProductSuppliers() {
        Set<String> suppliers = new HashSet<>();
        for (Product p : products) {
            suppliers.add(p.getSupplier().getName());
        }
        return new ArrayList<>(suppliers);
    }

    public double getTotalVolumeBySupplier(String supplierName) {
        double total = 0;
        for (Product p : products) {
            if (p.getSupplier().getName().equals(supplierName)) {
                total += p.getVolume();
            }
        }
        return total;
    }

    public boolean isProductPresent(String productName) {
        return containsProduct(productName);
    }
}

 class Company {
    private List<Warehouse> warehouses;

public Company() {
    }
    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        this.warehouses.remove(warehouse);
    }

    public boolean hasWarehouse(String address) {
        for (Warehouse w : warehouses) {
            if (w.getAddress().equals(address)) {
                return true;
            }
        }
        return false;
    }

    public List<Warehouse> getToxicProductWarehouses(String productName) {
        List<Warehouse> toxicWarehouses = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.containsProduct(productName)) {
                toxicWarehouses.add(w);
            }
        }
        return toxicWarehouses;
    }

    public List<Warehouse> getProductByCompanyName(String companyName) {
        for (Warehouse w : warehouses) {
            if (w.getProducts().stream().anyMatch(p -> p.getSupplier().getName().equals(companyName))) {
                return w;
            }
        }
        return null;
    }

    public List<Warehouse> getProductSuppliers(String productName) {
        List<Warehouse> suppliers = new ArrayList<>();
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getName().equals(productName)) {
                    suppliers.add(w);
                    break;
                }
            }
        }
        return suppliers;
    }

    public void updateProductVolume(Warehouse warehouse, Product product, double volume) {
        for (Product p : warehouse.getProducts()) {
            if (p.getName().equals(product.getName())) {
                p.setVolume(volume);
                break;
            }
        }
    }

    public double getTotalVolumeByCompanyName(String companyName) {
        double total = 0;
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().getName().equals(companyName)) {
                    total += p.getVolume();
                }
            }
        }
        return total;
    }

    public List<Warehouse> getProductLocationByCompanyName(String companyName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().getName().equals(companyName)) {
                    locations.add(new Warehouse(w.getSurfaceArea(), w.getAddress(), w.getProducts()));
                    break;
                }
            }
        }
        return locations;
    }

    public void addProduct(Product product, double volume) {
        for (Warehouse w : warehouses) {
            w.setProducts(w.getProducts().stream().filter(p -> p.getName().equals(product.getName())).collect(Collectors.toList()));
        }
        // TODO: Implement adding product to specific warehouse
    }

    public void removeProduct(String productName) {
        for (Warehouse w : warehouses) {
            w.setProducts(w.getProducts().stream().filter(p -> !p.getName().equals(productName)).collect(Collectors.toList()));
        }
        // TODO: Implement removing product from specific warehouse
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:40:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:103: 错误: isToxic 在 Product 中是 private 访问控制
            if (p.isToxic) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:111: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:111: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:174: 错误: 不兼容的类型: Warehouse无法转换为List<Warehouse>
                return w;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:229: 错误: 找不到符号
            w.setProducts(w.getProducts().stream().filter(p -> p.getName().equals(product.getName())).collect(Collectors.toList()));
                                                                                                              ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:236: 错误: 找不到符号
            w.setProducts(w.getProducts().stream().filter(p -> !p.getName().equals(productName)).collect(Collectors.toList()));
                                                                                                         ^
  符号:   变量 Collectors
  位置: 类 Company
6 个错误
=== END COMPILE LOG ===*/
