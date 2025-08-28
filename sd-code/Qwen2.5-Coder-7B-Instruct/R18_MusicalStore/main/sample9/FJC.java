/**
 * Represents a musical tape.
 */
 class Tape {
    private int id;
    private String title;
    private String artist;
    private double rentalPrice;
    private String status;
    private String dueDate;

    // Getters and Setters
public Tape() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private int id;
    private String name;
    private String address;
    private List<Tape> rentals;

    // Getters and Setters
public Customer() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public List<Tape> getRentals() {
        return rentals;
    }

    public void setRentals(List<Tape> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Tape tape) {
        if (rentals == null) {
            rentals = new ArrayList<>();
        }
        rentals.add(tape);
    }
}

/**
 * Manages tapes and customers.
 */
 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;

    // Getters and Setters
public Store() {
    }
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Calculate total revenue from all rentals for a store.
     * @return Total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Customer customer : customers) {
            for (Tape tape : customer.getRentals()) {
                if ("rented".equals(tape.getStatus())) {
                    totalRevenue += tape.getRentalPrice();
                }
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    // Other methods for finding overdue rentals, determining available tapes, etc.
}
/*=== COMPILE LOG ===
2025-06-30 01:02:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:69: 错误: 找不到符号
    private List<Tape> rentals;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:96: 错误: 找不到符号
    public List<Tape> getRentals() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:100: 错误: 找不到符号
    public void setRentals(List<Tape> rentals) {
                           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:116: 错误: 找不到符号
    private List<Tape> tapes;
            ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:117: 错误: 找不到符号
    private List<Customer> customers;
            ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:120: 错误: 找不到符号
    public List<Tape> getTapes() {
           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:124: 错误: 找不到符号
    public void setTapes(List<Tape> tapes) {
                         ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:128: 错误: 找不到符号
    public List<Customer> getCustomers() {
           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:132: 错误: 找不到符号
    public void setCustomers(List<Customer> customers) {
                             ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample9\src\FJC.java:106: 错误: 找不到符号
            rentals = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Customer
10 个错误
=== END COMPILE LOG ===*/
