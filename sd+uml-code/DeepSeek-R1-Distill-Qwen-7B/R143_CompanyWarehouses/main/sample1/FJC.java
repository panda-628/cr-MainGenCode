import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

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

 class ProductOccupation {
    private Product product;
    private Double volume;

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }
}

 class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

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
            Product product = po.getProduct();
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            uniqueSuppliers.add(product.getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<String> getToxicProductNames() {
        List<String> names = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            names.addAll(w.getToxicProductNames());
        }
        return names;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                uniqueSuppliers.add(product.getSupplier());
            }
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    public List<String> countTotalVolumeBySupplier(String supplierName) {
        Map<String, Double> supplierVolumes = new HashMap<>();
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product.getSupplier().getName().equals(supplierName)) {
                    Double volume = po.getVolume();
                    supplierVolumes.put(supplierName, supplierVolumes.getOrDefault(supplierName, 0.0) + volume);
                }
            }
        }
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Double> entry : supplierVolumes.entrySet()) {
            result.add(entry.getValue().toString());
        }
        return result;
    }

    public List<ProductLocation> findProductLocations(String productName) {
        List<ProductLocation> locations = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.containsProduct(productName)) {
                ProductLocation location = new ProductLocation(w.getCity(), w.getAddress());
                locations.add(location);
            }
        }
        return locations;
    }
}

private static class ProductLocation {
    private String city;
    private String address;

    public ProductLocation(String city, String address) {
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
/*=== COMPILE LOG ===
2025-06-29 03:12:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample1\src\FJC.java:208: 错误: 此处不允许使用修饰符private,static
private static class ProductLocation {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample1\src\FJC.java:129: 错误: 找不到符号
        Set<Supplier> uniqueSuppliers = new HashSet<>();
                                            ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample1\src\FJC.java:168: 错误: 找不到符号
        Set<Supplier> uniqueSuppliers = new HashSet<>();
                                            ^
  符号:   类 HashSet
  位置: 类 Company
3 个错误
=== END COMPILE LOG ===*/
