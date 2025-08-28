import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<String> countTotalVolumeBySupplier(String supplierName) {
        List<String> totalVolumeList = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    totalVolumeList.add(warehouse.getCity() + " - " + warehouse.getAddress());
                }
            }
        }
        return totalVolumeList;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> productLocations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                productLocations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return productLocations;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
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

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProductNames.add(occupation.getProduct().getName());
            }
        }
        return toxicProductNames;
    }

    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Supplier supplier = occupation.getProduct().getSupplier();
            if (!uniqueSuppliers.contains(supplier)) {
                uniqueSuppliers.add(supplier);
            }
        }
        return uniqueSuppliers;
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

class ProductOccupation {
    private double volume;
    private Product product;

    public double getVolume() {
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

    public void setToxic(boolean toxic) {
        isToxic = toxic;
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
/*=== COMPILE LOG ===
2025-06-29 04:26:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample1\src\FJC.java:27: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample1\src\FJC.java:28: 错误: 找不到符号
        List<Pair<String, String>> productLocations = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R143_CompanyWarehouses_sample1\src\FJC.java:31: 错误: 找不到符号
                productLocations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                                         ^
  符号:   类 Pair
  位置: 类 Company
3 个错误
=== END COMPILE LOG ===*/
