package tourism_booking.demo.dto;

import java.time.LocalDate;

public class BookingRequest {
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private Long destinationId;
    private LocalDate travelDate;
    private Integer numberOfPeople;

    // Constructors
    public BookingRequest() {}

    public BookingRequest(String customerName, String customerEmail, String customerPhone,
                          Long destinationId, LocalDate travelDate, Integer numberOfPeople) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.destinationId = destinationId;
        this.travelDate = travelDate;
        this.numberOfPeople = numberOfPeople;
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public Long getDestinationId() {
        return destinationId;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public Integer getNumberOfPeople() {
        return numberOfPeople;
    }

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setDestinationId(Long destinationId) {
        this.destinationId = destinationId;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public void setNumberOfPeople(Integer numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }
}