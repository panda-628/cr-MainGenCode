 class Customer {
    private int id;
    private String name;
    private String address;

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
}

 class Tape {
    private int id;
    private String title;
    private double rentalPrice;
    private boolean available;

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

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

 class Rental {
    private int id;
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    // Getters and Setters
public Rental() {
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}

 class Store {
    private int id;
    private String name;
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<Customer> customers;

    // Constructor
public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }
    public Store(int id, String name) {
        this.id = id;
        this.name = name;
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:76: 错误: 找不到符号
    private LocalDate rentalDate;
            ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:77: 错误: 找不到符号
    private LocalDate dueDate;
            ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:78: 错误: 找不到符号
    private LocalDate returnDate;
            ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:105: 错误: 找不到符号
    public LocalDate getRentalDate() {
           ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:109: 错误: 找不到符号
    public void setRentalDate(LocalDate rentalDate) {
                              ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:113: 错误: 找不到符号
    public LocalDate getDueDate() {
           ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:117: 错误: 找不到符号
    public void setDueDate(LocalDate dueDate) {
                           ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:121: 错误: 找不到符号
    public LocalDate getReturnDate() {
           ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:125: 错误: 找不到符号
    public void setReturnDate(LocalDate returnDate) {
                              ^
  符号:   类 LocalDate
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:133: 错误: 找不到符号
    private List<Tape> tapes;
            ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:134: 错误: 找不到符号
    private List<Rental> rentals;
            ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:135: 错误: 找不到符号
    private List<Customer> customers;
            ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:163: 错误: 找不到符号
    public List<Tape> getTapes() {
           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:167: 错误: 找不到符号
    public void setTapes(List<Tape> tapes) {
                         ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:171: 错误: 找不到符号
    public List<Rental> getRentals() {
           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:175: 错误: 找不到符号
    public void setRentals(List<Rental> rentals) {
                           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:179: 错误: 找不到符号
    public List<Customer> getCustomers() {
           ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:183: 错误: 找不到符号
    public void setCustomers(List<Customer> customers) {
                             ^
  符号:   类 List
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:141: 错误: 找不到符号
        this.tapes = new ArrayList<>();
                         ^
  符号:   类 ArrayList
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:142: 错误: 找不到符号
        this.rentals = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample7\src\FJC.java:143: 错误: 找不到符号
        this.customers = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Store
21 个错误
=== END COMPILE LOG ===*/
