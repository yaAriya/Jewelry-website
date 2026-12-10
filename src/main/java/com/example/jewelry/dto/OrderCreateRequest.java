package com.example.jewelry.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class OrderCreateRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name is too long")
    private String customerName;

    @NotBlank(message = "Phone is required")
    @Size(max = 30, message = "Phone is too long")
    private String customerPhone;

    @Email(message = "Email must be valid")
    @Size(max = 120, message = "Email is too long")
    private String customerEmail;

    @Size(max = 50, message = "Delivery method is too long")
    private String deliveryMethod;

    @Size(max = 500, message = "Delivery address is too long")
    private String deliveryAddress;

    @Size(max = 1000, message = "Comment is too long")
    private String comment;

    @NotEmpty(message = "Order must contain at least one item")
    @Valid
    private List<OrderItemRequest> items;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getDeliveryMethod() { return deliveryMethod; }
    public void setDeliveryMethod(String deliveryMethod) { this.deliveryMethod = deliveryMethod; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public List<OrderItemRequest> getItems() { return items; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }
}
