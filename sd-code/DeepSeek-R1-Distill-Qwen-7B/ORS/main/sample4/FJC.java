import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util everywhere;

 class TimeHelper {
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    
public TimeHelper() {
    }
    public static Date parseTime(String timeStr) {
        return dateFormat.parse(timeStr);
    }
    
    public static String getTimeString(Date date) {
        return dateFormat.format(date);
    }
}

 class User {
    private String id;
    private String email;
    private String phone;
    private boolean isMember;
    private double points;
    
public User() {
    }
    public User(String id, String email, String phone, boolean isMember, double points) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isMember = isMember;
        this.points = points;
    }
    
    public boolean isMember() {
        return isMember;
    }
    
    public double getPoints() {
        return points;
    }
}

 class Customer {
    private String id;
    private String email;
    private String phone;
    private boolean isMember;
    private double points;
    private List<Booking> bookings;
    
public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone, boolean isMember, double points) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isMember = isMember;
        this.points = points;
        this.bookings = new ArrayList<>();
    }
    
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
}

 class Trip {
    private String id;
    private String createdBy;
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private String departureTime;
    private String arrivalTime;
    private List<Stop> stops;
    private List<Booking> bookings;
    
public Trip() {
    }
    public Trip(String id, String createdBy, String departureStation, String arrivalStation, int seats, String departureTime, String arrivalTime, List<Stop> stops, List<Booking> bookings) {
        this.id = id;
        this.createBy = createdBy;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stops = stops;
        this.bookings = bookings;
    }
    
    public String getId() {
        return id;
    }
    
    public String getDepartureStation() {
        return departureStation;
    }
    
    public String getArrivalStation() {
        return arrivalStation;
    }
    
    public int getSeats() {
        return seats;
    }
    
    public String getDepartureTime() {
        return departureTime;
    }
    
    public String getArrivalTime() {
        return arrivalTime;
    }
    
    public List<Stop> getStops() {
        return stops;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
}

 class Driver {
    private String id;
    private String name;
    private String email;
    private String phone;
    
public Driver() {
    }
    public Driver(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
}

 class ValidateTrip {
public ValidateTrip() {
    }
    public static boolean validateBookingEligibility(Customer c, Trip t) {
        if (t.getSeats() <= 0) {
            return false;
        }
        if (!c.isMember()) {
            return false;
        }
        Date departure = TimeHelper.parseTime(t.getDepartureTime());
        Date allowedTime = departure;
        allowedTime = TimeHelper.parseTime(allowedTime.toString().subtract(2 * 60 * 60 * 1000));
        for (Booking b : c.getBookings()) {
            if (b.getBookingTime() > allowedTime) {
                return false;
            }
        }
        for (Booking b : c.getBookings()) {
            if (b.getTrip() != t) {
                continue;
            }
            Date bTime = TimeHelper.parseTime(b.getBookingTime());
            if (bTime >= departure && bTime <= TimeHelper.parseTime(t.getArrivalTime())) {
                return false;
            }
        }
        Trip newTrip = new Trip(t.getId(), t.getCreator(), t.getDepartureStation(), t.getArrivalStation(), t.getSeats() - 1, t.getDepartureTime(), t.getArrivalTime(), t.getStops(), c.getBookings().stream()
                .filter(b -> b.getTrip() != t)
                .collect(Collectors.toList())
                .add(b));
        newTrip.setBookings(c.getBookings().stream()
                .filter(b -> b.getTrip() != t)
                .collect(Collectors.toList())
                .add(b));
        return true;
    }
    
    public static boolean validateTripPostibility(Driver d, Trip t) {
        if (d.getId() == null || t.getCreator() != d.getId()) {
            return false;
        }
        if (t.getDepartureTime() >= t.getArrivalTime()) {
            return false;
        }
        for (Trip existingTrip : d.getTrips()) {
            if (existingTrip.getId() == t.getId()) {
                Date dep = TimeHelper.parseTime(existingTrip.getDepartureTime());
                Date arr = TimeHelper.parseTime(existingTrip.getArrivalTime());
                Date newDep = TimeHelper.parseTime(t.getDepartureTime());
                Date newArr = TimeHelper.parseTime(t.getArrivalTime());
                if ((newDep < arr && newArr > dep)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static boolean checkStopOverlap(Trip t) {
        if (t.getStops().size() < 2) {
            return false;
        }
        Set<String> stations = new HashSet<>();
        for (Stop stop : t.getStops()) {
            if (stations.contains(stop.getStation())) {
                return true;
            }
            stations.add(stop.getStation());
        }
        return false;
    }
    
    public static double computeMonthlyPoints(Customer c) {
        int total = 0;
        for (Booking b : c.getBookings()) {
            String dateStr = b.getBookingTime().split(" ")[0];
            int year = Integer.parseInt(dateStr.substring(0,4));
            int month = Integer.parseInt(dateStr.substring(5,7));
            Date currentDate = new Date();
            int currentYear = currentDate.getYear();
            int currentMonth = currentDate.getMonth() + 1;
            if (year == currentYear && month == currentMonth) {
                int seatCount = b.getSeatCount();
                total += 5 * seatCount;
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:30:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample4\src\FJC.java:6: 错误: 需要';'
import java.util everywhere;
                ^
1 个错误
=== END COMPILE LOG ===*/
