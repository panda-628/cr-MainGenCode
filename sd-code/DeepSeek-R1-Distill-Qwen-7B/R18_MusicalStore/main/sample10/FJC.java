// Store class
 class Store {
    // List of tapes in the store
    private List<Tape> tapes = new ArrayList<>();
    // List of customers in the store
    private List<Customer> customers = new ArrayList<>();
    
    // Getters and setters for tapes
public Store() {
    }
    public Tape[] getTapes() {
        return tapes.toArray(new Tape[0]);
    }
    
    public void setTapes(Tape[] tapes) {
        this.tapes = tapes;
    }
    
    // Getters and setters for customers
    public Customer[] getCustomers() {
        return customers.toArray(new Customer[0]);
    }
    
    public void setCustomers(Customer[] customers) {
        this.customers = customers;
    }

    // Method to calculate total revenue
    public double getTotalRevenue() {
        double total = 0.0;
        for (Rental rental : getActiveRentals()) {
            total += rental.getPrice();
        }
        return Math.round(total * 100) / 100.0;
    }

    // Method to find customers with overdue tapes
    public List<Customer> findOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Customer customer : getCustomers()) {
            for (Tape tape : customer.getRequestedTapes()) {
                for (Rental rental : getTapesRentedByCustomer(customer)) {
                    if (isRentalOverdue(rental)) {
                        overdue.add(customer);
                        break;
                    }
                }
            }
        }
        return overdue;
    }

    // Method to determine number of available tapes
    public int getAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (!isTapeRented(tape)) {
                count++;
            }
        }
        return count;
    }

    // Method to calculate average rental price
    public double getAveragePrice() {
        if (getActiveRentals().isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        int count = 0;
        for (Rental rental : getActiveRentals()) {
            total += rental.getPrice();
            count++;
        }
        return total / count;
    }

    // Method to find most requested tapes
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Customer customer : getCustomers()) {
            for (Tape tape : customer.getRequestedTapes()) {
                requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
            }
        }
        if (requestCounts.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = Integer.MIN_VALUE;
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }
        List<Tape> result = new ArrayList<>();
        for (Tape tape : tapes) {
            if (requestCounts.containsKey(tape) && requestCounts.get(tape) == maxCount) {
                result.add(tape);
            }
        }
        return result;
    }

    // Helper method to check if a tape is rented
    private boolean isTapeRented(Tape tape) {
        for (Rental rental : getTapesRentedByCustomer(tape.getCustomer())) {
            if (tape.equals(rental.getTape())) {
                return true;
            }
        }
        return false;
    }

    // Helper method to check if a rental is overdue
    private boolean isRentalOverdue(Rental rental) {
        return rental.getRentalDate().compareTo(rental.getDueDate()) < 0;
    }
}

// Tape class
 class Tape {
    private String id;
    private String title;
    private int releaseYear;
    private double price;

public Tape() {
    }
    public Tape(String id, String title, int releaseYear, double price) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.price = price;
    }

    // Getters and setters for id
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    // Getters and setters for title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    // Getters and setters for release year
    public int getReleaseYear() {
        return releaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    // Getters and setters for price
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}

// Rental class
 class Rental {
    private String id;
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;

public Rental() {
    }
    public Rental(String id, Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    // Getters and setters for id
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    // Getters and setters for customer
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    // Getters and setters for tape
    public Tape getTape() {
        return tape;
    }
    public void setTape(Tape tape) {
        this.tape = tape;
    }

    // Getters and setters for rental date
    public Date getRentalDate() {
        return rentalDate;
    }
    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    // Getters and setters for due date
    public Date getDueDate() {
        return dueDate;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

// Customer class
 class Customer {
    private String id;
    private String name;
    private String email;
    private List<Tape> requestedTapes = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters and setters for id
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    // Getters and setters for name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getters and setters for email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // Getters and setters for requested tapes
    public void setRequestedTapes(List<Tape> tapes) {
        this.requestedTapes = tapes;
    }
}

// Helper method to get active rentals for a customer
private static List<Rental> getTapesRentedByCustomer(Customer customer) {
    List<Rental> activeRental = new ArrayList<>();
    for (Rental rental : getStoreRentedRental(customer)) {
        if (isRentalOverdue(rental)) {
            activeRental.add(rental);
        }
    }
    return activeRental;
}

// Helper method to get all active rentals from the store
private static List<Rental> getStoreRentedRental(Customer customer) {
    List<Rental> activeRental = new ArrayList<>();
    for (Rental rental : getAllRental()) {
        if (rental.getCustomer().equals(customer)) {
            activeRental.add(rental);
        }
    }
    return activeRental;
}
/*=== COMPILE LOG ===
2025-06-29 17:59:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample10\src\FJC.java:266: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static List<Rental> getTapesRentedByCustomer(Customer customer) {
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
