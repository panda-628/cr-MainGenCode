import java.util.*;

 class Customer {
    private String name;
    private String[] address;
    
public Customer() {
    }
    public Customer(String name, String[] address) {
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
        return Arrays.toString(address);
    }

    public void setAddress(String[] address) {
        this.address = address;
    }
}

 class Tape {
    private String id;
    private String title;
    private String releaseDate;
    
public Tape() {
    }
    public Tape(String id, String title, String releaseDate) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private String dueDate;
    
public Rental() {
    }
    public Rental(Customer customer, Tape tape, String dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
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

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;
    private List<Customer> customers;
    
    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Double representing total revenue rounded to 2 decimal places.
     */
    public double getTotalRevenue() {
        double sum = 0.0;
        for (Rental rental : rentals) {
            sum += Double.parseDouble(rental.getTape().getTitle());
        }
        return Math.round(sum * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates notifications.
     * @return List of overdue customers or null if none.
     */
    public List<Customer> getOverdueCustomers() {
        List<Customer> result = new ArrayList<>();
        for (Rental rental : rentals) {
            if (isOverdue(rental.getDueDate(), rental.getCustomer().getAddress()[0])) {
                result.add(rental.getCustomer());
            }
        }
        return result;
    }

    private boolean isOverdue(String dueDate, String[] address) {
        Date due = new Date(dueDate);
        Date returnDate = new Date(address[0] + " " + address[1] + " " + address[2] + " " + address[3]);
        return due.before(returnDate);
    }

    /**
     * Determines number of available tapes.
     * @return Integer count of available tapes.
     */
    public int getAvailableTapes() {
        return tapes.stream().filter(t -> !getRental(t)).count();
    }

    private boolean getRental(Tape tape) {
        return tapeIdExists(tape.getId());
    }

    private boolean tapeIdExists(String id) {
        return tapes.stream().anyMatch(t -> t.getId().equals(id));
    }

    /**
     * Calculates average rental price.
     * @return Double average price or 0.0 if no rentals.
     */
    public double getAveragePrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Rental rental : rentals) {
            sum += Double.parseDouble(rental.getTape().getTitle());
        }
        return sum / rentals.size();
    }

    /**
     * Finds tapes requested by most customers.
     * @return List of tapes with highest request count or empty list if none.
     */
    public List<Tape> getMost-requestedTapes() {
        Map<Tape, Integer> count = new HashMap<>();
        for (Customer customer : customers) {
            for (Rental rental : getRentalByCustomer(customer)) {
                count.put(rental.getTape(), count.getOrDefault(rental.getTape(), 0) + 1);
            }
        }
        List<Tape> result = new ArrayList<>();
        if (count.isEmpty()) {
            return result;
        }
        int maxCount = Collections.max(count.values());
        for (Map.Entry<Tape, Integer> entry : count.entrySet()) {
            if (entry.getValue() == maxCount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    private List<Rental> getRentalByCustomer(Customer customer) {
        return Rentals.stream().filter(r -> r.getCustomer().equals(customer));
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample4\src\FJC.java:191: 错误: 需要';'
    public List<Tape> getMost-requestedTapes() {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample4\src\FJC.java:191: 错误: 方法声明无效; 需要返回类型
    public List<Tape> getMost-requestedTapes() {
                              ^
2 个错误
=== END COMPILE LOG ===*/
