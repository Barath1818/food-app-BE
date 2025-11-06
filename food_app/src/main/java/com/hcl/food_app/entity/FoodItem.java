package com.hcl.food_app.entity;

import jakarta.persistence.*;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "food_items")
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long foodItemId;
    private String name;
    private String description;
    private double price;
    @Column(nullable = false)
    private int quantity;

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    @JsonIgnore
    private Restaurant restaurant;

    @OneToMany(mappedBy = "foodItem", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<FoodImage> foodImages;

    public FoodItem() {}
    public FoodItem(Long foodItemId, String name, String description, double price, Restaurant restaurant, int quantity) {
        this.foodItemId = foodItemId; this.name = name; this.description = description; this.price = price; this.restaurant = restaurant;
    this.quantity = quantity;}
    public Long getFoodItemId() { return foodItemId; }
    public void setFoodItemId(Long foodItemId) { this.foodItemId = foodItemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    public Set<FoodImage> getFoodImages() { return foodImages; }
    public void setFoodImages(Set<FoodImage> foodImages) { this.foodImages = foodImages; }
    @Override public String toString() { return "FoodItem{"+"foodItemId="+foodItemId+", name='"+name+'\''+", price="+price+'}'; }
}

