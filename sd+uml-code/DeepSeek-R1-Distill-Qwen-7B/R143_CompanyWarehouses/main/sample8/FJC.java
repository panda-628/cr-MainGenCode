import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

 class Product {
    private String name;
    private boolean isToxic;
    private Supplier<?> supplier;

    public Product(String name, boolean isToxic, Supplier<?> supplier) {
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

    public Supplier<?> getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier<?> supplier) {
        this.supplier = supplier;
    }
}

 class Supplier {
    private String name;
    private String address;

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
    private Double volume;
    private Product product;

    public ProductOccupation(Double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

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

 class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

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

    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            if (po.getProduct().getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            if (po.getProduct().getName().equalsIgnoreCase(productName)) {
                locations.add(new Pair<>(getCity(), getAddress()));
            }
        }
        return locations;
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product != null && product.getSupplier() != null) {
                    String supplierNameMatch = product.getSupplier().getName().equalsIgnoreCase(supplierName);
                    if (supplierNameMatch) {
                        totalVolume += po.getVolume();
                    }
                }
            }
        }
        return supplierName == null ? Collections.emptyList() : 
               (totalVolume == 0) ? Collections.emptyList() : 
               Collections.singletonList(Double.toString(totalVolume));
    }

    public Set<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation po : w.getOccupations()) {
                Product product = po.getProduct();
                if (product != null && product.getSupplier() != null) {
                    String supplierName = product.getSupplier().getName();
                    uniqueSuppliers.add(supplierName);
                }
            }
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    public boolean containsProduct(String productName) {
        for (Warehouse w : getWarehouses()) {
            if (w.containsProduct(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.findProductLocations(productName) != null && !w.findProductLocations(productName).isEmpty()) {
                locations.addAll(w.findProductLocations(productName));
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:12:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:10: 错误: 类型Supplier不带有参数
    private Supplier<?> supplier;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:12: 错误: 类型Supplier不带有参数
    public Product(String name, boolean isToxic, Supplier<?> supplier) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:34: 错误: 类型Supplier不带有参数
    public Supplier<?> getSupplier() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:38: 错误: 类型Supplier不带有参数
    public void setSupplier(Supplier<?> supplier) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:149: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:216: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:150: 错误: 找不到符号
        List<Pair<String, String>> locations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:153: 错误: 找不到符号
                locations.add(new Pair<>(getCity(), getAddress()));
                                  ^
  符号:   类 Pair
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:182: 错误: 不兼容的类型: String无法转换为boolean
                    if (supplierNameMatch) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:188: 错误: 找不到符号
        return supplierName == null ? Collections.emptyList() : 
                                      ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:189: 错误: 找不到符号
               (totalVolume == 0) ? Collections.emptyList() : 
                                    ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:190: 错误: 找不到符号
               Collections.singletonList(Double.toString(totalVolume));
               ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:194: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
                                          ^
  符号:   类 HashSet
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:204: 错误: 不兼容的类型: 无法推断ArrayList<>的类型参数
        return new ArrayList<>(uniqueSuppliers);
                            ^
    原因: 不存在类型变量E的实例, 以使ArrayList<E>与Set<String>一致
  其中, E是类型变量:
    E扩展已在类 ArrayList中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample8\src\FJC.java:217: 错误: 找不到符号
        List<Pair<String, String>> locations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
15 个错误
=== END COMPILE LOG ===*/
