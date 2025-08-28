// Modeling Relationships
package com.example.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Core Domain Types
 class Product {
    String name;
    boolean isToxic;
    Supplier supplier;

    public Product(String name, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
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

    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

 class Supplier {
    String name;
    String address;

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

 class ProductOccupation {
    Double volume;
    Product product;

    public ProductOccupation(Double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    // Getters and Setters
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

 class Company {
    List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getProductOccupations() {
        return warehouses.stream()
                .map(w -> w.getOccupations())
                .flatMap(w -> w.getOccupations() != null ? w.getOccupations() : new ArrayList<>())
                .collect(Collectors.toList());
    }

    public void setProductOccupations(List<ProductOccupation> productOccupations) {
        for (ProductOccupation po : productOccupations) {
            setProductOccupation(po);
        }
    }

    public void setProductOccupation/ProductOccupation) {
        // Implementation for setting product occupation
    }

    public List<String> countTotalVolumeBySupplier(String supplierName) {
        Map<String, Double> volumes = new HashMap<>();
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product != null && product.getSupplier() != null) {
                    String supplier = product.getSupplier().getName();
                    Double vol = po.getVolume();
                    volumes.put(supplier, volumes.getOrDefault(supplier, 0.0) + vol);
                }
            }
        }
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Double> entry : volumes.entrySet()) {
            result.add(entry.getKey() + ": " + entry.getValue());
        }
        return result;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.containsProduct(productName)) {
                String city = w.getCity();
                String address = w.getAddress();
                locations.add(new Pair<>(city, address));
            }
        }
        return locations;
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getProductOccupations()) {
            Product product = po.getProduct();
            if (product != null && product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
}

// Helper Classes
 class Pair<T1, T2> {
    T1 first;
    T2 second;

    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    public T1 getFirst() {
        return first;
    }

    public T2 getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample3\src\FJC.java:130: 错误: 需要'('
    public void setProductOccupation/ProductOccupation) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample3\src\FJC.java:130: 错误: 需要<标识符>
    public void setProductOccupation/ProductOccupation) {
                                                      ^
2 个错误
=== END COMPILE LOG ===*/
