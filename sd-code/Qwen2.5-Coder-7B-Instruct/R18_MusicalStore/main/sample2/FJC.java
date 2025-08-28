/**
 * Represents a Tape in the musical store.
 */
 class Tape {
    private String title;
    private String artist;
    private double rentalPrice;
    private boolean isRented;
    private Date dueDate;

    /**
     * Constructor to initialize a Tape object.
     * @param title The title of the tape.
     * @param artist The artist of the tape.
     * @param rentalPrice The rental price of the tape.
     */
    public Tape(String title, String artist, double rentalPrice) {
        this.title = title;
        this.artist = artist;
        this.rentalPrice = rentalPrice;
        this.isRented = false;
    }

    /**
     * Getter for title.
     * @return The title of the tape.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Setter for title.
     * @param title The title of the tape.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for artist.
     * @return The artist of the tape.
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Setter for artist.
     * @param artist The artist of the tape.
     */
    public void setArtist(String artist) {
        this.artist = artist;
    }

    /**
     * Getter for rentalPrice.
     * @return The rental price of the tape.
     */
    public double getRentalPrice() {
        return rentalPrice;
    }

    /**
     * Setter for rentalPrice.
     * @param rentalPrice The rental price of the tape.
     */
    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    /**
     * Getter for isRented.
     * @return The rental status of the tape.
     */
    public boolean isRented() {
        return isRented;
    }

    /**
     * Setter for isRented.
     * @param isRented The rental status of the tape.
     */
    public void setRented(boolean isRented) {
        this.isRented = isRented;
    }

    /**
     * Getter for dueDate.
     * @return The due date of the rental.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Setter for dueDate.
     * @param dueDate The due date of the rental.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Method to rent the tape.
     * @param dueDate The due date for renting the tape.
     */
    public void rent(Date dueDate) {
        this.isRented = true;
        this.dueDate = dueDate;
    }

    /**
     * Method to return the tape.
     */
    public void returnTape() {
        this.isRented = false;
        this.dueDate = null;
    }
}

/**
 * Represents a Customer in the musical store.
 */
 class Customer {
    private String name;
    private String address;
    private List<Tape> rentedTapes;

    /**
     * Constructor to initialize a Customer object.
     * @param name The name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentedTapes = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentedTapes = new ArrayList<>();
    }

    /**
     * Getter for name.
     * @return The name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The name of the customer.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for address.
     * @return The address of the customer.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Setter for address.
     * @param address The address of the customer.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Getter for rentedTapes.
     * @return The list of rented tapes.
     */
    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }

    /**
     * Method to rent a tape.
     * @param tape The tape to rent.
     * @param dueDate The due date for renting the tape.
     */
    public void rentTape(Tape tape, Date dueDate) {
        this.rentedTapes.add(tape);
        tape.rent(dueDate);
    }

    /**
     * Method to return a tape.
     * @param tape The tape to return.
     */
    public void returnTape(Tape tape) {
        this.rentedTapes.remove(tape);
        tape.returnTape();
    }
}

/**
 * Represents the RentalStore in the musical store.
 */
 class RentalStore {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Tape> rentedTapes;

    /**
     * Constructor to initialize a RentalStore object.
     */
    public RentalStore() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentedTapes = new ArrayList<>();
    }

    /**
     * Getter for tapes.
     * @return The list of tapes.
     */
    public List<Tape> getTapes() {
        return tapes;
    }

    /**
     * Setter for tapes.
     * @param tapes The list of tapes.
     */
    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    /**
     * Getter for customers.
     * @return The list of customers.
     */
    public List<Customer> getCustomers() {
        return customers;
    }

    /**
     * Setter for customers.
     * @param customers The list of customers.
     */
    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Getter for rentedTapes.
     * @return The list of rented tapes.
     */
    public List<Tape> getRentedTapes() {
        return rentedTapes;
    }

    /**
     * Setter for rentedTapes.
     * @param rentedTapes The list of rented tapes.
     */
    public void setRentedTapes(List<Tape> rentedTapes) {
        this.rentedTapes = rentedTapes;
    }

    /**
     * Method to calculate total revenue from all rentals.
     * @return The total revenue from all rentals rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Tape tape : rentedTapes) {
            totalRevenue += tape.getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Method to find customers with overdue tapes and create an overdue notification for each.
     * @return A list of overdue notifications.
     */
    public List<String> findOverdueCustomers() {
        List<String> overdueNotifications = new ArrayList<>();
        for (Customer customer : customers) {
            for (Tape tape : customer.getRentedTapes()) {
                if (tape.getDueDate() != null && tape.getDueDate().before(new Date())) {
                    overdueNotifications.add("Overdue notification for " + customer.getName() + " for tape: " + tape.getTitle());
                }
            }
        }
        return overdueNotifications;
    }

    /**
     * Method to determine the number of available tapes.
     * @return The number of available tapes.
     */
    public int getAvailableTapes() {
        return tapes.size() - rentedTapes.size();
    }

    /**
     * Method to calculate the average rental price for the store.
     * @return The average rental price.
     */
    public double calculateAverageRentalPrice() {
        if (rentedTapes.isEmpty()) {
            return 0.0;
        }
        double totalRentalPrice = 0.0;
        for (Tape tape : rentedTapes) {
            totalRentalPrice += tape.getRentalPrice();
        }
        return totalRentalPrice / rentedTapes.size();
    }

    /**
     * Method to find tapes requested by most customers.
     * @return A list of tapes requested by most customers.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        for (Customer customer : customers) {
            for (Tape tape : customer.getRentedTapes()) {
                tapeRequestCount.put(tape, tapeRequestCount.getOrDefault(tape, 0) + 1);
            }
        }
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequestCount = 0;
        for (Map.Entry<Tape, Integer> entry : tapeRequestCount.entrySet()) {
            if (entry.getValue() > maxRequestCount) {
                maxRequestCount = entry.getValue();
                mostRequestedTapes.clear();
                mostRequestedTapes.add(entry.getKey());
            } else if (entry.getValue() == maxRequestCount) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:9: 错误: 找不到符号
    private Date dueDate;
            ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:92: 错误: 找不到符号
    public Date getDueDate() {
           ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:100: 错误: 找不到符号
    public void setDueDate(Date dueDate) {
                           ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:108: 错误: 找不到符号
    public void rent(Date dueDate) {
                     ^
  符号:   类 Date
  位置: 类 Tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:128: 错误: 找不到符号
    private List<Tape> rentedTapes;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:177: 错误: 找不到符号
    public List<Tape> getRentedTapes() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:186: 错误: 找不到符号
    public void rentTape(Tape tape, Date dueDate) {
                                    ^
  符号:   类 Date
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:205: 错误: 找不到符号
    private List<Tape> tapes;
            ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:206: 错误: 找不到符号
    private List<Customer> customers;
            ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:207: 错误: 找不到符号
    private List<Tape> rentedTapes;
            ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:222: 错误: 找不到符号
    public List<Tape> getTapes() {
           ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:230: 错误: 找不到符号
    public void setTapes(List<Tape> tapes) {
                         ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:238: 错误: 找不到符号
    public List<Customer> getCustomers() {
           ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:246: 错误: 找不到符号
    public void setCustomers(List<Customer> customers) {
                             ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:254: 错误: 找不到符号
    public List<Tape> getRentedTapes() {
           ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:262: 错误: 找不到符号
    public void setRentedTapes(List<Tape> rentedTapes) {
                               ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:282: 错误: 找不到符号
    public List<String> findOverdueCustomers() {
           ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:321: 错误: 找不到符号
    public List<Tape> findMostRequestedTapes() {
           ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:138: 错误: 找不到符号
        this.rentedTapes = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:213: 错误: 找不到符号
        this.tapes = new ArrayList<>();
                         ^
  符号:   类 ArrayList
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:214: 错误: 找不到符号
        this.customers = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:215: 错误: 找不到符号
        this.rentedTapes = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:283: 错误: 找不到符号
        List<String> overdueNotifications = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:283: 错误: 找不到符号
        List<String> overdueNotifications = new ArrayList<>();
                                                ^
  符号:   类 ArrayList
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:286: 错误: 找不到符号
                if (tape.getDueDate() != null && tape.getDueDate().before(new Date())) {
                                                                              ^
  符号:   类 Date
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:322: 错误: 找不到符号
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:322: 错误: 找不到符号
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
                                                  ^
  符号:   类 HashMap
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:328: 错误: 找不到符号
        List<Tape> mostRequestedTapes = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:328: 错误: 找不到符号
        List<Tape> mostRequestedTapes = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 RentalStore
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R18_MusicalStore_sample2\src\FJC.java:330: 错误: 程序包Map不存在
        for (Map.Entry<Tape, Integer> entry : tapeRequestCount.entrySet()) {
                ^
30 个错误
=== END COMPILE LOG ===*/
