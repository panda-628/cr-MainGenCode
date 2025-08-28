import java.util.ArrayList;
import java.util.List;

 class IPOSystem {

    // Enum for Application Status
 enum ApplicationStatus {
        PENDING, APPROVAL, REJECTED
    }

    // Customer Class
    public static class Customer {
        private String name;
        private String surname;
        private String email;
        private String telephone;
        private boolean canApplyForIPO = true;
        private List<Application> applications = new ArrayList<>();

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getSurname() { return surname; }
        public void setSurname(String surname) { this.surname = surname; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getTelephone() { return telephone; }
        public void setTelephone(String telephone) { this.telephone = telephone; }

        public boolean isEligibleForIPO() { return canApplyForIPO; }
        public void setEligibility(boolean eligible) { this.canApplyForIPO = eligible; }

        public List<Application> getApplications() { return applications; }

        /**
         * Creates an IPO application if the customer is eligible and has no approved application for the same company.
         * @param company The target company for the IPO application.
         * @param shares The number of shares (>0).
         * @param amount The amount of money (>0).
         * @param doc The legal allowance document (non-null).
         * @return True if the application is created successfully, false otherwise.
         */
        public boolean createApplication(Company company, int shares, double amount, Document doc) {
            if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
                return false;
            }
            for (Application app : applications) {
                if (app.getCompany().equals(company) && app.getStatus() == ApplicationStatus.APPROVAL) {
                    return false; // Duplicate approved application
                }
            }
            Application application = new Application(this, company, shares, amount, doc);
            applications.add(application);
            return true;
        }

        /**
         * Retrieves the total number of approved or rejected IPO applications.
         * @return The count of reviewed applications.
         */
        public int getApplicationCount() {
            int count = 0;
            for (Application app : applications) {
                if (app.getStatus() != ApplicationStatus.PENDING) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Retrieves the total amount of money from approved IPO applications.
         * @return The sum of all approved application amounts.
         */
        public double getApprovedTotalAmount() {
            double total = 0;
            for (Application app : applications) {
                if (app.getStatus() == ApplicationStatus.APPROVAL) {
                    total += app.getAmountOfMoney();
                }
            }
            return total;
        }

        /**
         * Cancels a pending IPO application for a specific company.
         * @param companyName The name of the company associated with the application.
         * @return True if the cancellation succeeds, false otherwise.
         */
        public boolean cancelApplication(String companyName) {
            for (Application app : new ArrayList<>(applications)) {
                if (app.getCompany().getName().equals(companyName) && app.getStatus() == ApplicationStatus.PENDING) {
                    app.cancel();
                    applications.remove(app);
                    return true;
                }
            }
            return false;
        }
    }

    // Company Class
    public static class Company {
        private String name;
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    // Document Class
    public static class Document {
        // Placeholder for document details
    }

    // Email Class
    public static class Email {
        private String receiver;
        private String content;

        public String getReceiver() { return receiver; }
        public void setReceiver(String receiver) { this.receiver = receiver; }

        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }

    // Application Class
    public static class Application {
        private int share;
        private double amountOfMoney;
        private ApplicationStatus status = ApplicationStatus.PENDING;
        private Customer customer;
        private Company company;
        private Document allowance;
        private List<Email> emails = new ArrayList<>();

        public Application(Customer customer, Company company, int share, double amountOfMoney, Document allowance) {
            this.customer = customer;
            this.company = company;
            this.share = share;
            this.amountOfMoney = amountOfMoney;
            this.allowance = allowance;
        }

        public int getShare() { return share; }
        public void setShare(int share) { this.share = share; }

        public double getAmountOfMoney() { return amountOfMoney; }
        public void setAmountOfMoney(double amountOfMoney) { this.amountOfMoney = amountOfMoney; }

        public ApplicationStatus getStatus() { return status; }
        public void setStatus(ApplicationStatus status) { this.status = status; }

        public Customer getCustomer() { return customer; }
        public Company getCompany() { return company; }

        /**
         * Approves the IPO application and sends emails to the customer and company.
         * @return True if the approval succeeds, false otherwise.
         */
        public boolean approve() {
            if (status != ApplicationStatus.PENDING) {
                return false;
            }
            status = ApplicationStatus.APPROVAL;
            sendEmailsToCustomerAndCompany();
            return true;
        }

        /**
         * Rejects the IPO application and sends a rejection email to the customer.
         * @return True if the rejection succeeds, false otherwise.
         */
        public boolean reject() {
            if (status != ApplicationStatus.PENDING) {
                return false;
            }
            status = ApplicationStatus.REJECTED;
            sendRejectionEmail();
            return true;
        }

        /**
         * Cancels the pending IPO application.
         * @return True if the cancellation succeeds, false otherwise.
         */
        public boolean cancel() {
            if (status != ApplicationStatus.PENDING) {
                return false;
            }
            status = ApplicationStatus.REJECTED; // Treat cancellation as rejection
            return true;
        }

        /**
         * Sends emails to the customer and company upon approval.
         */
        public void sendEmailsToCustomerAndCompany() {
            Email customerEmail = new Email();
            customerEmail.setReceiver(customer.getEmail());
            customerEmail.setContent("Dear " + customer.getName() + ", your IPO application for " + company.getName() +
                    " has been approved. Shares: " + share + ", Amount: " + amountOfMoney);
            emails.add(customerEmail);

            Email companyEmail = new Email();
            companyEmail.setReceiver(company.getEmail());
            companyEmail.setContent("New IPO application approved for " + customer.getName() + " " + customer.getSurname() +
                    ". Shares: " + share + ", Amount: " + amountOfMoney);
            emails.add(companyEmail);
        }

        /**
         * Sends a rejection email to the customer.
         */
        public void sendRejectionEmail() {
            Email rejectionEmail = new Email();
            rejectionEmail.setReceiver(customer.getEmail());
            rejectionEmail.setContent("Dear " + customer.getName() + ", your IPO application for " + company.getName() +
                    " has been rejected.");
            emails.add(rejectionEmail);
        }
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:43:17
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R22_IPOApplication_sample15\src\FJC.java:46: 错误: 找不到符号
            if (!isEligibleForIPO || shares <= 0 || amount <= 0 || doc == null) {
                 ^
  符号:   变量 isEligibleForIPO
  位置: 类 Customer
1 个错误
=== END COMPILE LOG ===*/
