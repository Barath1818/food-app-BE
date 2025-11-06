package com.hcl.food_app.DTO;

public class CartItemDTO {
    private Long cartItemId;
    private Long cartId;
    private Long foodItemId;
    private int quantity;
    private double price;

    public CartItemDTO() {}
    public CartItemDTO(Long cartItemId, Long cartId, Long foodItemId, int quantity, double price) {
        this.cartItemId = cartItemId;
        this.cartId = cartId;
        this.foodItemId = foodItemId;
        this.quantity = quantity;
        this.price = price;
    }
    public Long getCartItemId() { return cartItemId; }
    public void setCartItemId(Long cartItemId) { this.cartItemId = cartItemId; }
    public Long getCartId() { return cartId; }
    public void setCartId(Long cartId) { this.cartId = cartId; }
    public Long getFoodItemId() { return foodItemId; }
    public void setFoodItemId(Long foodItemId) { this.foodItemId = foodItemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    @Override public String toString() {
        return "CartItemDTO{" +
                "cartItemId=" + cartItemId +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
