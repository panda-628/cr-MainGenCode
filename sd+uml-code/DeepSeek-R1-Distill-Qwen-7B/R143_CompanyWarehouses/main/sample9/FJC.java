package com.example.domain;

import java.util.*;

 class Product {
    private final String name;
    private final boolean isToxic;
    private final Supplier supplier;

    public Product(String name, Supplier supplier, boolean isToxic) {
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
    private final String name;
    private final String address;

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

 class ProductOccupation {
    private final Double volume;
    private final Product product;

    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    public Double getVolume() {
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
    private final String city;
    private final String address;
    private final Double surface;
    private final List<ProductOccupation> occupations;

    public Warehouse(String city, String address, Double surface, List<ProductOccupation> occupations) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = occupations;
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

    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            if (po.getProduct().isToxic()) {
                toxicProducts.add(po.getProduct().getName());
            }
        }
        return toxicProducts;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation po : getOccupations()) {
            uniqueSuppliers.add(po.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }
}

 class Company {
    private final List<Warehouse> warehouses;

    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<String> countTotalVolumeBySupplier(String supplierName) {
        Map<String, Double> volumeMap = new HashMap<>();
        for (Warehouse warehouse : getWarehouses()) {
            for (ProductOccupation po : warehouse.getOccupations()) {
                if (po.getProduct().getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    volumeMap.putIfAbsent(po.getProduct().getSupplier().getName(), 
                                          volumeMap.getOrDefault(po.getProduct().getSupplier().getName(), 0.0) + po.getVolume());
                }
            }
        }
        List<Map.Entry<String, Double>> sortedEntries = new ArrayList<>(volumeMap.entrySet());
        sortedEntries.sort(Comparator.comparingDouble(Map.Entry::getValue));
        List<String> supplierNames = new ArrayList<>();
        for (Map.Entry<String, Double> entry : sortedEntries) {
            supplierNames.add(entry.getKey());
        }
        return supplierNames;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : getWarehouses()) {
            for (ProductOccupation po : warehouse.getOccupations()) {
                if (po.getProduct().getName().equalsIgnoreCase(productName)) {
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress));
                    break;
                }
            }
        }
        return locations;
    }

    public void verifyProductExists(String productName, String companyName) {
        for (Warehouse warehouse : getWarehouses()) {
            for (ProductOccupation po : warehouse.getOccupations()) {
                Product product = po.getProduct();
                if (product.getName().equalsIgnoreCase(productName) && product.getSupplier().getName().equalsIgnoreCase(companyName)) {
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Product not found in company");
    }

    public List<Warehouse> findProductLocationsByCompanyName(String companyName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse warehouse : getWarehouses()) {
            for (ProductOccupation po : warehouse.getOccupations()) {
                Product product = po.getProduct();
                if (product.getSupplier().getName().equalsIgnoreCase(companyName)) {
                    locations.add(warehouse);
                    break;
                }
            }
        }
        return locations;
    }
}

class Pair {
    public final String first;
    public final String second;

    public Pair(String first, String second) {
        this.first = first;
        this.second = second;
    }

    public String getFirst() {
        return first;
    }

    public String getSecond() {
        return second;
    }

    public String toString() {
        return "(" + first + "," + second + ")";
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:191: 错误: 类型Pair不带有参数
    public List<Pair<String, String>> findProductLocations(String productName) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:21: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:29: 错误: 无法为 final 变量 isToxic 分配值
        this.isToxic = isToxic;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:37: 错误: 无法为 final 变量 supplier 分配值
        this.supplier = supplier;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:55: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:63: 错误: 无法为 final 变量 address 分配值
        this.address = address;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:81: 错误: 无法为 final 变量 volume 分配值
        this.volume = volume;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:89: 错误: 无法为 final 变量 product 分配值
        this.product = product;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:111: 错误: 无法为 final 变量 city 分配值
        this.city = city;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:119: 错误: 无法为 final 变量 address 分配值
        this.address = address;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:127: 错误: 无法为 final 变量 surface 分配值
        this.surface = surface;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:135: 错误: 无法为 final 变量 occupations 分配值
        this.occupations = occupations;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:169: 错误: 无法为 final 变量 warehouses 分配值
        this.warehouses = warehouses;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:192: 错误: 类型Pair不带有参数
        List<Pair<String, String>> locations = new ArrayList<>();
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:196: 错误: 无法推断Pair的类型参数
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress));
                                          ^
  原因: 无法将 '<>' 与非泛型类Pair一起使用
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:196: 错误: 找不到符号
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress));
                                                                           ^
  符号:   变量 getAddress
  位置: 类型为Warehouse的变量 warehouse
16 个错误
=== END COMPILE LOG ===*/
