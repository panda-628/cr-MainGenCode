package online.library_system;

import java.util.*;

 class Order {
    private final List<OrderLine> orderLines = new ArrayList<>();
    private final String orderNumber;
    private final String customerID;
    private final String deliveryDate;

    public Order(String orderNumber, String customerID, String deliveryDate) {
        this.orderNumber = orderNumber;
        this.customerID = customerID;
        this.deliveryDate = deliveryDate;
    }

    // Getters and Setters
    public Order<String> getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public Order<String> getOrderCustomerID() { return customerID; }
    public void setOrderCustomerID(String customerID) { this.customerID = customerID; }
    public Order<String> getOrderDeliveryDate() { return deliveryDate; }
    public void setOrderDeliveryDate(String deliveryDate) { this.deliveryDate = deliveryDate; }

    public boolean addOrderLine(OrderLine orderLine) {
        if (!isOrderPending()) return false;
        if (orderLineibraryItemExists(orderLine)) return false;

        OrderLine newLine = new OrderLine(orderLine, this);
        orderLines.add(newLine);
        updateLibraryItemStatus(orderLine.libraryItem);
        return true;
    }

    public int getOrderLineCount() { return orderLines.size(); }

    public void handleOrder() {
        if (!isOrderPending()) return;
        changeOrderStatusToCompleted();
        updateLibraryItemStatusToLoan();
    }

    private boolean isOrderPending() {
        return deliveryDate == null;
    }

    private void changeOrderStatusToCompleted() {
        deliveryDate = new Date().toString();
    }

    private void updateLibraryItemStatusToLoan() {
        for (OrderLine orderLine : orderLines) {
            if (orderLine/libraryItemHasBeenHold(orderLine.libraryItem)) {
                updateLibraryItemStatus(orderLine.libraryItem, Loan);
            }
        }
    }

    private void updateLibraryItemStatus(orderLibraryItem) {
        if (isPrintFormatOrDisc(orderLibraryItem)) {
            setLibraryItemStatus(Hold);
        } else {
            setLibraryItemStatus(Available);
        }
    }

    private boolean isPrintFormatOrDisc(LibraryItem libraryItem) {
        return libraryItem.getFormat().equals("Book") && libraryItem.getIsPrint() || 
               libraryItem.getFormat().equals("Digital") && libraryItem.getIsDisc();
    }

    private void setLibraryItemStatus(LibraryItem libraryItem, Status status) {
        libraryItem.setStatus(status);
    }

    public boolean removeOrderLine(OrderLine orderLine) {
        if (!isOrderPending()) return false;
        if (libraryItemExists(orderLine)) {
            orderLines.remove(orderLine);
            if (orderLine.libraryItem.getStatus().equals(Hold) && 
                (orderLine.libraryItem.getFormat().equals("Book") && !orderLine.libraryItem.getIsPrint()) &&
                (orderLine.libraryItem.getFormat().equals("Digital") && orderLine.libraryItem.getIsDisc())) {
                setLibraryItemStatus(Available);
            } else {
                setLibraryItemStatus(orderLine.libraryItem.getStatus());
            }
            return true;
        }
        return false;
    }

    public void handleOrderComplete() {
        for (OrderLine orderLine : orderLines) {
            if (orderLine.libraryItem.getStatus().equals(Hold) && 
                (orderLine.libraryItem.getFormat().equals("Book") && !orderLine.libraryItem.getIsPrint()) ||
                (orderLine.libraryItem.getFormat().equals("Digital") && orderLine.libraryItem.getIsDisc())) {
                setLibraryItemStatus(Available);
            } else {
                setLibraryItemStatus(orderLine.libraryItem.getStatus());
            }
        }
        setOrderStatus(Created);
    }

    public void changeOrderStatusToCompleted() {
        setOrderStatus(Created);
    }

    private void setOrderStatus(Status status) {
        this.deliveryDate = status.toString();
    }

    public String getOrderStatus() {
        return deliveryDate;
    }

    public static void main(String[] args) {
        // Example usage:
        Order order = new Order("1234", "John Doe", null);
        order.addOrderLine(new OrderLine(order, new DigitalItem("Audio", "Test", 1, Downloadable, Hold, Disc, true)));
        System.out.println("Order line count: " + order.getOrderLineCount());
        order.removeOrderLine(new OrderLine(order, new DigitalItem("Audio", "Test", 1, Downloadable, Hold, Disc, true)));
        System.out.println("Order line count after removal: " + order.getOrderLineCount());
        order.handleOrder();
        System.out.println("Order status: " + order.deliveryDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample9\src\FJC.java:59: 错误: 需要<标识符>
    private void updateLibraryItemStatus(orderLibraryItem) {
                                                         ^
1 个错误
=== END COMPILE LOG ===*/
