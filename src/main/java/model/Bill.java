package model;

import java.time.LocalDateTime;

/**
 * Represents a bill that is being made once an order is being placed
 * @param orderId the ID of the order
 * @param quantity the quantity of the order
 * @param price the total price of the products
 * @param issuedAt the date and time bill was issued
 */
public record Bill(int orderId, int quantity, double price, LocalDateTime issuedAt) {}
