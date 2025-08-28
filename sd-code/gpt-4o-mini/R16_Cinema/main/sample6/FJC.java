import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a user booking tickets for a movie.
 */
class User {
    private String name;
    private String email;
    private boolean emailReminder;

public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEmailReminder() {
        return emailReminder;
    }

    public void setEmailReminder(boolean emailReminder) {
        this.emailReminder = emailReminder;
    }
}

/**
 * Represents a movie with associated showtimes.
 */
class Movie {
    private String title;
    private List<MovieShow> shows;

public Movie() {
        this.shows = new ArrayList<>();
    }
    public Movie(String title) {
        this.title = title;
        this.shows = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public List<MovieShow> getShows() {
        return shows;
    }

    public boolean addShow(MovieShow show) {
        for (MovieShow existingShow : shows) {
            if (existingShow.getStartTime().equals(show.getStartTime())) {
                return false; // Conflict
            }
        }
        shows.add(show);
        return true;
    }
}

/**
 * Represents a specific showtime for a movie.
 */
class MovieShow {
    private String startTime; // "yyyy-MM-dd HH:mm:ss"
    private int totalTickets;
    private int orderedTickets;

public MovieShow() {
        this.orderedTickets = 0;
    }
    public MovieShow(String startTime, int totalTickets) {
        this.startTime = startTime;
        this.totalTickets = totalTickets;
        this.orderedTickets = 0;
    }

    public String getStartTime() {
        return startTime;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getOrderedTickets() {
        return orderedTickets;
    }

    /**
     * Checks if the order can be fulfilled based on ticket quantity and time.
     * 
     * @param requestedTickets The number of tickets requested.
     * @return true if the order can be fulfilled, false otherwise.
     */
    public boolean checkOrderFeasibility(int requestedTickets) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date now = new Date();
            Date showTime = sdf.parse(startTime);
            long timeDifference = showTime.getTime() - now.getTime();
            return requestedTickets > 0 && requestedTickets <= (totalTickets - orderedTickets) &&
                    timeDifference > 15 * 60 * 1000; // More than 15 minutes
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Books the tickets for this show.
     * 
     * @param numberOfTickets The number of tickets to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookTickets(int numberOfTickets) {
        if (checkOrderFeasibility(numberOfTickets)) {
            orderedTickets += numberOfTickets;
            return true;
        }
        return false;
    }

    /**
     * Calculates the attendance rate for this show.
     * 
     * @param currentTime The current time for attendance calculation.
     * @return The attendance rate as a double.
     */
    public double calculateAttendanceRate(String currentTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date now = sdf.parse(currentTime);
            Date showTime = sdf.parse(startTime);
            if (showTime.before(now)) {
                return (double) orderedTickets / totalTickets;
            }
        } catch (ParseException e) {
            return 0;
        }
        return 0;
    }
}

/**
 * Represents a ticket order for a movie show.
 */
class TicketOrder {
    private User user;
    private MovieShow movieShow;
    private int numberOfTickets;

public TicketOrder() {
    }
    public TicketOrder(User user, MovieShow movieShow, int numberOfTickets) {
        this.user = user;
        this.movieShow = movieShow;
        this.numberOfTickets = numberOfTickets;
    }

    /**
     * Processes the ticket order for a user.
     * 
     * @return true if the order is successfully processed, false otherwise.
     */
    public boolean processOrder() {
        if (isValidOrder() && movieShow.bookTickets(numberOfTickets)) {
            createConfirmation();
            return true;
        }
        return false;
    }

    /**
     * Validates the order information.
     * 
     * @return true if the order information is valid, false otherwise.
     */
    private boolean isValidOrder() {
        return user.getName() != null && !user.getName().isEmpty() &&
                user.getEmail() != null && !user.getEmail().isEmpty() &&
                numberOfTickets > 0;
    }

    /**
     * Creates a confirmation message for the order.
     */
    private void createConfirmation() {
        // Here we would create a confirmation message based on user and show details.
        String confirmation = String.format("Order confirmed for %s: %d tickets for '%s' at %s. Email reminder: %s.",
                user.getName(), numberOfTickets, movieShow.getStartTime(), user.isEmailReminder() ? "Yes" : "No");
        // In a real application, we would save this confirmation or send an email.
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 11:00:52
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
