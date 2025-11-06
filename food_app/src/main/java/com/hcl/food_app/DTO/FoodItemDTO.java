package com.hcl.food_app.DTO;

public class FoodItemDTO {
    private Long foodItemId;
    private String name;
    private String description;
    private double price;
    private int quantity;
    private Long restaurantId;



public int getQuantity() { return quantity; }
public void setQuantity(int quantity) { this.quantity = quantity;} 


    public FoodItemDTO() {}
    public FoodItemDTO(Long foodItemId, String name, String description, double price, Long restaurantId,int quantity) {
        this.foodItemId = foodItemId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.restaurantId = restaurantId;
        this.quantity = quantity;
    }
    public Long getFoodItemId() { return foodItemId; }
    public void setFoodItemId(Long foodItemId) { this.foodItemId = foodItemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
   @Override
    public String toString() {
        return "FoodItemDTO{" +
                "foodItemId=" + foodItemId +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
	public void setImageUrl(String imageUrl) {
		// TODO Auto-generated method stub
		
	}
}
