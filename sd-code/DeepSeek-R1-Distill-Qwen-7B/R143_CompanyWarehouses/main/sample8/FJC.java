package com.company.example;

import java.util.ArrayList;
import java.util.List;

 class Product {
    private String name;
    private double volume;
    private boolean isToxic;
    private String supplierName;
    private String supplierAddress;

public Product() {
    }
    public Product(String name, double volume, boolean isToxic, String supplierName, String supplierAddress) {
        this.name = name;
        this.volume = volume;
        this.isToxic = isToxic;
        this.supplierName = supplierName;
        this.supplierAddress = supplierAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVolume() {
        return String.valueOf(volume);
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

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }

    public void setSupplierAddress(String supplierAddress) {
        this.supplierAddress = supplierAddress;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product other = (Product) obj;
        return name.equals(other.name) &&
               volume.equals(other.volume) &&
               isToxic.equals(other.isToxic) &&
               supplierName.equals(other.supplierName) &&
               supplierAddress.equals(other.supplierAddress);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + name.hashCode();
        result = result * 31 + volume.hashCode();
        result = result * 31 + isToxic.hashCode();
        result = result * 31 + supplierName.hashCode();
        result = result * 31 + supplierAddress.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return String.format("Product(name: %s, volume: %s m³, isToxic: %b, supplier: %s, address: %s)",
                name, String.valueOf(volume), isToxic, supplierName, supplierAddress);
    }
}

 class Warehouse {
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
    }
    public Warehouse(String address, double surfaceArea, List<Product> products) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = products;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public boolean containsProduct(Product product) {
        for (Product p : products) {
            if (p == null || p.equals(product)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Warehouse(address: %s, surface area: %s m², products: %d)",
                address, String.valueOf(surfaceArea), products.size());
    }
}

 class Company {
    private List<Warehouse> warehouses;
    private List<Product> products;

public Company() {
    }
    public Company(List<Warehouse> warehouses, List<Product> products) {
        this.warehouses = warehouses;
        this.products = products;
    }

    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public List<Warehouse> getWarehouses() {
        return new ArrayList<>(warehouses);
    }

    public boolean containsProduct(Product product) {
        for (Product p : products) {
            if (p == null || p.equals(product)) {
                return true;
            }
        }
        return false;
    }

    public List<Warehouse> getProductLocations(Product product) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.containsProduct(product)) {
                locations.add(w.getAddress());
            }
        }
        return locations;
    }

    public int countVolumeBySupplier(String supplier) {
        int total = 0;
        for (Product p : getProducts()) {
            if (p.getSupplierName().equals(supplier)) {
                total += (int) p.getVolume();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Company(warehouses: %d, products: %d)",
                getWarehouses().size(), getProducts().size());
    }
}

// Example usage:
// Company company = new Company(w1, w2, p1, p2);
// List<String> locations = company.getProductLocations(p1);
// System.out.println(locations.toString());
/*=== COMPILE LOG ===
2025-06-29 17:40:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:67: 错误: 无法取消引用double
               volume.equals(other.volume) &&
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:68: 错误: 无法取消引用boolean
               isToxic.equals(other.isToxic) &&
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:77: 错误: 无法取消引用double
        result = result * 31 + volume.hashCode();
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:78: 错误: 无法取消引用boolean
        result = result * 31 + isToxic.hashCode();
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:176: 错误: 不兼容的类型: String无法转换为Warehouse
                locations.add(w.getAddress());
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:184: 错误: 找不到符号
        for (Product p : getProducts()) {
                         ^
  符号:   方法 getProducts()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:186: 错误: 不兼容的类型: String无法转换为int
                total += (int) p.getVolume();
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:195: 错误: 找不到符号
                getWarehouses().size(), getProducts().size());
                                        ^
  符号:   方法 getProducts()
  位置: 类 Company
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
8 个错误
=== END COMPILE LOG ===*/
