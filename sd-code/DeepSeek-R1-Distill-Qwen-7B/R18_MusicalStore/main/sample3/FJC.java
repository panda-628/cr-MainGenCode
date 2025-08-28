import java.util.*;

 class Customer {
    private String id;
    private String name;
    private String email;

public Customer() {
    }
    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}

 class Tape {
    private String id;
    private String title;
    private String description;
    private double price;
    private Date expiryDate;

public Tape() {
    }
    public Tape(String id, String title, String description, double price, Date expiryDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.expiryDate = expiryDate;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public Date getExpireDate() { return expiryDate; }
}

 class Rental {
    private Customer customer;
    private Tape tape;
    private Date dueDate;
    private String status;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, Date dueDate, String status) {
        this.customer = customer;
        this.tape = tape;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getCustomer() { return customer.toString(); }
    public String getTape() { return tape.toString(); }
    public String getDueDate() { return dueDate.toString(); }
    public String getStatus() { return status; }
}

 class Store {
    private Set<Tape> tapes = new HashSet<>();
    private Set<Customer> customers = new HashSet<>();
    private Set<Rental> activeRental = new HashSet<>();
    private Map<Tape, Integer> tapeRequestCount = new HashMap<>();
    private Map<Customer, Set<Tape>> customerTapeRequests = new HashMap<>();

    public Store() {
        // Initialize necessary data structures
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public void addRequest(Customer customer, Tape tape) {
        if (!customerTapeRequests.containsKey(customer)) {
            customerTapeRequests.put(customer, new HashSet<>());
        }
        customerTapeRequests.get(customer).add(tape);
        tapeRequestCount.put(tape, tapeRequestCount.getOrDefault(tape, 0) + 1);
    }

    public void processCustomerRequests() {
        for (Customer customer : customers) {
            for (Tape tape : new HashSet<>(customerTapeRequests.get(customer))) {
                tapeRequestCount.put(tape, tapeRequestCount.getOrDefault(tape, 0) + 1);
            }
        }
    }

    public double calculateRevenue() {
        double sum = 0.0;
        for (Rental rental : activeRental) {
            sum += rental.getPrice();
        }
        return sum;
    }

    public double averageRentalPrice() {
        if (activeRental.isEmpty()) {
            return 0.0;
        }
        return calculateRevenue() / activeRental.size();
    }

    public List<Tape> mostRequestedTapes() {
        if (tapeRequestCount.isEmpty()) {
            return Collections.emptyList();
        }
        int maxCount = Collections.max(tapeRequestCount.values());
        List<Tape> result = new ArrayList<>();
        for (Tape tape : tapeRequestCount.keySet()) {
            if (tapeRequestCount.get(tape) == maxCount) {
                result.add(tape);
            }
        }
        return result;
    }

    public void generateOverdueNotifications() {
        List<DueNotice> notices = new ArrayList<>();
        for (Rental rental : activeRental) {
            if (rental.getDueDate().compareTo(Date.now()) < 0) {
                notices.add(new DueNotice(rental.getDueDate().toString(), rental.getTape().getId(), rental.getDueDate().toString()));
            }
        }
        // TODO: add these notices to the system
    }

    public int countAvailableTapes() {
        return tapes.size() - activeRental.size();
    }

    private static class DueNotice {
        private String customer;
        private String tape;
        private String dueDate;

public DueNotice() {
        }
        public DueNotice(String customer, String tape, String dueDate) {
            this.customer = customer;
            this.tape = tape;
            this.dueDate = dueDate;
        }

        public String getMessage() {
            return String.format("Overdue notice for tape %s from %s. %s", tape, customer, dueDate);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:01:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample3\src\FJC.java:104: 错误: 找不到符号
            sum += rental.getPrice();
                         ^
  符号:   方法 getPrice()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample3\src\FJC.java:133: 错误: 找不到符号
            if (rental.getDueDate().compareTo(Date.now()) < 0) {
                                                  ^
  符号:   方法 now()
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample3\src\FJC.java:134: 错误: 找不到符号
                notices.add(new DueNotice(rental.getDueDate().toString(), rental.getTape().getId(), rental.getDueDate().toString()));
                                                                                          ^
  符号:   方法 getId()
  位置: 类 String
3 个错误
=== END COMPILE LOG ===*/
