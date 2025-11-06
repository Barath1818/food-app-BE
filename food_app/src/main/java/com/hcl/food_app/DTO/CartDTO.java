package com.hcl.food_app.DTO;

public class CartDTO {
    private Long foodItemId;
    private int quantity;

    public CartDTO() {}

    public CartDTO(Long foodItemId, int quantity) {
        this.foodItemId = foodItemId;
        this.quantity = quantity;
    }

    public Long getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(Long foodItemId) {
        this.foodItemId = foodItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "CartDTO{" +
                "foodItemId=" + foodItemId +
                ", quantity=" + quantity +
                '}';
    }
}
