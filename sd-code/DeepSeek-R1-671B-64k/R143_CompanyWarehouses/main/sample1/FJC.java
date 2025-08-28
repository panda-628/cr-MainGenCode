import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    public static class Warehouse {
        private int id;
        private double surface;
        private String city;
        private String streetAddress;
        private List<StockItem> stockItems = new ArrayList<>();

public Company() {
        }
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public double getSurface() {
            return surface;
        }

        public void setSurface(double surface) {
            this.surface = surface;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getStreetAddress() {
            return streetAddress;
        }

        public void setStreetAddress(String streetAddress) {
            this.streetAddress = streetAddress;
        }

        public List<StockItem> getStockItems() {
            return stockItems;
        }

        public void setStockItems(List<StockItem> stockItems) {
            this.stockItems = stockItems;
        }
    }

    public static class ProductType {
        private Supplier supplier;
        private String name;
        private boolean isToxic;
        private double volumePerItem;

        public Supplier getSupplier() {
            return supplier;
        }

        public void setSupplier(Supplier supplier) {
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

        public void setToxic(boolean toxic) {
            isToxic = toxic;
        }

        public double getVolumePerItem() {
            return volumePerItem;
        }

        public void setVolumePerItem(double volumePerItem) {
            this.volumePerItem = volumePerItem;
        }
    }

    public static class Supplier {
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

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Supplier supplier = (Supplier) o;
            return name.equals(supplier.name) && address.equals(supplier.address);
        }

        @Override
        public int hashCode() {
            int result = name.hashCode();
            result = 31 * result + address.hashCode();
            return result;
        }
    }

    public static class StockItem {
        private ProductType productType;
        private int quantity;

        public ProductType getProductType() {
            return productType;
        }

        public void setProductType(ProductType productType) {
            this.productType = productType;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Retrieves distinct toxic product names in a specific warehouse.
     * @param warehouseId The ID of the warehouse to check.
     * @return List of distinct toxic product names. Returns an empty list if the warehouse does not exist or has no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(int warehouseId) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
            return new ArrayList<>();
        }

        Set<String> toxicNames = new HashSet<>();
        for (StockItem item : warehouse.getStockItems()) {
            ProductType productType = item.getProductType();
            if (productType.isToxic()) {
                toxicNames.add(productType.getName());
            }
        }
        return new ArrayList<>(toxicNames);
    }

    /**
     * Retrieves unique suppliers for products in a specific warehouse.
     * @param warehouseId The ID of the warehouse to check.
     * @return List of unique suppliers. Returns an empty list if the warehouse does not exist or has no products.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(int warehouseId) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
            return new ArrayList<>();
        }

        Set<Supplier> suppliers = new HashSet<>();
        for (StockItem item : warehouse.getStockItems()) {
            suppliers.add(item.getProductType().getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Calculates the total volume of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return Total volume of products. Returns 0.0 if no products are found.
     */
    public double getTotalVolumeBySupplierName(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (StockItem item : warehouse.getStockItems()) {
                ProductType productType = item.getProductType();
                if (productType.getSupplier().getName().equals(supplierName)) {
                    totalVolume += item.getQuantity() * productType.getVolumePerItem();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Checks if a specific product exists in a warehouse.
     * @param warehouseId The ID of the warehouse to check.
     * @param productName The name of the product to search for.
     * @return true if the product exists in the warehouse; false if the warehouse or product does not exist.
     */
    public boolean hasProductInWarehouse(int warehouseId, String productName) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
            return false;
        }
        for (StockItem item : warehouse.getStockItems()) {
            if (item.getProductType().getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finds warehouses containing a specific product and returns their locations.
     * @param productName The name of the product to search for.
     * @return List of locations in "city: streetAddress" format. Returns an empty list if the product is not found.
     */
    public List<String> findWarehouseLocationsByProductName(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (StockItem item : warehouse.getStockItems()) {
                if (item.getProductType().getName().equals(productName)) {
                    locations.add(warehouse.getCity() + ": " + warehouse.getStreetAddress());
                    break;
                }
            }
        }
        return locations;
    }

    private Warehouse findWarehouseById(int warehouseId) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getId() == warehouseId) {
                return warehouse;
            }
        }
        return null;
    }
}f (warehouse.getId() == warehouseId) {
                return warehouse;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:17:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
