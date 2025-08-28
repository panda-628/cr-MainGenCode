import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Tape {
    private String id;
    private String title;
    private String dueDate;
    
public Tape() {
    }
    public Tape(String id, String title, String dueDate) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public boolean isAvailable() {
        return !isReturned();
    }

    public void setAvailable(boolean available) {
        this.isReturned = available;
    }

    private boolean isReturned;

    public void markAsReturned() {
        this.isReturned = true;
    }

    public void markAsAvailable() {
        this.isReturned = false;
    }
}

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

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean hasRequestedTape() {
        return hastapeRequest; // Placeholder for the actual request logic
    }

    public void setHasRequestedTape(boolean hasRequested) {
        this.hastapeRequest = hasRequested;
    }

    private boolean hastapeRequest;
}

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    /**
     * Gets the total revenue from all rentals.
     * @return Double value representing total revenue rounded to 2 decimal places.
     */
    public double-totalRevenue() {
        double total = 0.0;
        for (Tape tape : getTapes()) {
            total += tape.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds all overdue notifications for tapes.
     * @return List of OverdueNotifications containing customer info and tape info.
     */
    public List<OverdueNotification> findOverdueNotifications() {
        List<OverdueNotification> notifications = new ArrayList<>();
        for (Tape tape : getTapes()) {
            if (!tape.isAvailable()) {
                Customer customer = getCustomerForTape(tape);
                if (customer != null) {
                    notifications.add(new OverdueNotification(customer, tape));
                }
            }
        }
        return notifications;
    }

    /**
     * Gets the number of available tapes.
     * @return Integer count of available tapes.
     */
    public int availableTapes() {
        return getTapes().size();
    }

    /**
     * Gets the average rental price for the store.
     * @return Double average price or 0.0 if no rentals.
     */
    public double averageRentalPrice() {
        int count = getTapes().size();
        if (count == 0) {
            return 0.0;
        }
        double total = 0.0;
        for (Tape tape : getTapes()) {
            total += tape.getPrice();
        }
        return total / count;
    }

    /**
     * Finds the tapes requested by most customers.
     * @return List of tapes with the highest number of requests.
     */
    public List<Tape> mostRequestedTapes() {
        Map<Tape, Integer> requestCounts = new HashMap<>();
        for (Customer customer : getCustomers()) {
            if (customer.hasRequestedTape()) {
                Tape tape = getTapeForCustomer(customer);
                if (tape != null) {
                    requestCounts.put(tape, requestCounts.getOrDefault(tape, 0) + 1);
                }
            }
        }
        if (requestCounts.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = Integer.MAX_VALUE;
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }
        List<Tape> mostPopular = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostPopular.add(entry.getKey());
            }
        }
        return mostPopular;
    }
}

class OverdueNotification {
    private Customer customer;
    private Tape tape;

public OverdueNotification() {
    }
    public OverdueNotification(Customer customer, Tape tape) {
        this.customer = customer;
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample8\src\FJC.java:118: 错误: 需要<标识符>
    public double-totalRevenue() {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample8\src\FJC.java:118: 错误: 方法声明无效; 需要返回类型
    public double-totalRevenue() {
                  ^
2 个错误
=== END COMPILE LOG ===*/
