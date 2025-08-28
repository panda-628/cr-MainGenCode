import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    public Product(String name, Supplier supplier, boolean isToxic) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isToxic() { return isToxic; }
    public void setIsToxic(boolean isToxic) { this.isToxic = isToxic; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
}

 class ProductOccupation {
    private String volume;
    private Product product;

    public ProductOccupation(String volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}

 class Supplier {
    private String name;
    private String address;

    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

 class Warehouse {
    private List<ProductOccupation> occupations;
    private String city;
    private String address;
    private double surfaceArea;

    public Warehouse(String city, String address, double surfaceArea) {
        this.city = city;
        this.address = address;
        this.surfaceArea = surfaceArea;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getSurfaceArea() { return surfaceArea; }
    public void setSurfaceArea(double surfaceArea) { this.surfaceArea = surfaceArea; }
    public List<ProductOccupation> getOccupations() { return occupations; }
    public void setOccupations(List<ProductOccupation> occupations) { this.occupations = occupations; }
}

 class Company {
    private List<Warehouse> warehouses;
    private Set<ProductOccupation> productOccupationsSet;

    public Company() {
        this.warehouses = new ArrayList<>();
        this.productOccupationsSet = new HashSet<>();
    }

    public List<Warehouse> getWarehouses() { return warehouses; }
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }

    public void countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product p = po.getProduct();
                if (p.getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    totalVolume += Double.parseDouble(po.getVolume());
                }
            }
        }
        return totalVolume;
    }

    public List<String> getProductLocations(String productName) {
        List<String[]> locations = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.getContainsProduct(productName)) {
                String city = w.getCity();
                String address = w.getAddress();
                locations.add(new String[]{city, address});
            }
        }
        return locations;
    }

    public List<String> getUniqueSuppliers() {
        List<String> uniqueSuppliers = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            Product p = po.getProduct();
            uniqueSuppliers.add(p.getSupplier().getName());
        }
        return uniqueSuppliers;
    }

    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            Product p = po.getProduct();
            if (p.isToxic()) {
                toxicNames.add(p.getName());
            }
        }
        return toxicNames;
    }

    public void setProductOccupations(List<ProductOccupation> productOccupations) {
        this.productOccupationsSet = new HashSet<>(productOccupations);
    }
}

 class SetHelper {
    private static <T> T[] toArray(T[] collection) {
        return collection;
    }

    private static <T> T[] toArray(List<T> list) {
        T[] result = new T[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }

    private static <T> void addToSet(Set<T> set, T element) {
        set.add(element);
    }

    private static <T> void removeFromSet(Set<T> set, T element) {
        set.remove(element);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:12:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
        return totalVolume;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:105: 错误: 找不到符号
            if (w.getContainsProduct(productName)) {
                 ^
  符号:   方法 getContainsProduct(String)
  位置: 类型为Warehouse的变量 w
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:111: 错误: 不兼容的类型: List<String[]>无法转换为List<String>
        return locations;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:116: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:125: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:145: 错误: 创建泛型数组
        T[] result = new T[list.size()];
                     ^
6 个错误
=== END COMPILE LOG ===*/
