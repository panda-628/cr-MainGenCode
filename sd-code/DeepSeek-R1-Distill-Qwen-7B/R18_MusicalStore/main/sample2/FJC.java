import java.util.*;

 class Store {
    private final List<Tape> tapes;
    private final Date currentDate;
    private final List<Customer> customers;
    private final Map<Tape, Integer> tapeRequests;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.currentDate = new Date();
        this.tapeRequests = new HashMap<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public void addRequest(Tape tape) {
        tapeRequests.put(tape, tapeRequests.getOrDefault(tape, 0) + 1);
    }

    public void removeRequest(Tape tape) {
        tapeRequests.remove(tape);
    }

    public List<Tape> getAvailableTapes() {
        return new ArrayList<>(tapes.stream().filter(t -> !t.isRented()).collect(Collectors.toList()));
    }

    public double getTotalRevenue() {
        double total = 0;
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isRented()) {
                total += tape.getRentalPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round(total * 100.0) / 100.0;
    }

    public List<Tape> findOverdueNotifications() {
        List<Tape> overdueTapes = new ArrayList<>();
        for (Tape tape : tapes) {
            if (tape.isRented()) {
                if (tape.getRentedDate() != null && 
                    tape.getRentedDate() < currentDate) {
                    overdueTapes.add(tape);
                }
            }
        }
        return overdueTapes;
    }

    public int countAvailableTapes() {
        return getAvailableTapes().size();
    }

    public double getAveragePrice() {
        double total = 0;
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isRented()) {
                total += tape.getRentalPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round(total * 100.0) / 100.0;
    }

    public List<Tape> mostRequestedTapes() {
        List<Tape> result = new ArrayList<>();
        if (tapeRequests.isEmpty()) {
            return result;
        }
        int maxRequests = Collections.max(tapeRequests.values());
        result.addAll(tapeRequests.entrySet()
                .stream()
                .filter(k -> k.getValue() == maxRequests)
                .collect(Collectors.toList()));
        return result;
    }

    // Helper methods
    public void setCurrentDate(Date date) {
        this.currentDate = date;
    }

    public Date getCurrentDate() {
        return currentDate;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Tape> getTapes() {
        return tapes;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setTapeRequests(Map<Tape, Integer> requests) {
        this.tapeRequests = requests;
    }

    public Map<Tape, Integer> getTapeRequests() {
        return tapeRequests;
    }
}

 class Tape {
    private final String id;
    private final String title;
    private final double price;
    private final boolean available;
    private final Date rentedBy;
    private final int requestCount;

public Tape() {
    }
    public Tape(String id, String title, double price, boolean available, Date rentedBy, int requestCount) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.available = available;
        this.rentedBy = rentedBy;
        this.requestCount = requestCount;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean isRented() {
        return rentedBy != null;
    }

    public Date getRentedDate() {
        return rentedBy;
    }

    public void setRentedBy(Date rentedBy) {
        this.rentedBy = rentedBy;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void incrementRequestCount() {
        requestCount++;
    }

    public void decrementRequestCount() {
        if (requestCount == 0) {
            requestCount = 0;
        } else {
            requestCount--;
        }
    }

    public int getRequestCount() {
        return requestCount;
    }
}

 class Customer {
    private final String id;
    private final String name;
    private final String email;
    private final List<Tape> overdueTapes;

public Customer() {
        this.overdueTapes = new ArrayList<>();
    }
    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.overdueTapes = new ArrayList<>();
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

    public void addOverdueTape(Tape tape) {
        if (tape.getRentedDate() != null && 
            tape.getRentedDate() < new Date()) {
            overdueTapes.add(tape);
        }
    }

    public void removeOverdueTape(Tape tape) {
        overdueTapes.remove(tape);
    }

    public List<Tape> getOverdueTapes() {
        return overdueTapes;
    }

    public void setOverdueTapes(List<Tape> overdueTapes) {
        this.overdueTapes = overdueTapes;
    }
}

// Example Javadoc for the countAvailableTapes method
/**
 * Returns the number of available tapes in the store.
 * @return 0 when no tapes are available.
 */
public int countAvailableTapes() {
    return getAvailableTapes().size();
}
/*=== COMPILE LOG ===
2025-06-29 17:59:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample2\src\FJC.java:240: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public int countAvailableTapes() {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
