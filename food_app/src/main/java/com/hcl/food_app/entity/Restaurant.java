package com.hcl.food_app.entity;

import jakarta.persistence.*;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "restaurants")
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restaurantId;
    private String name;
    private String address;
    private String contactNumber;
    private String mainImageUrl;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<FoodItem> foodItems;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<RestaurantImage> restaurantImages;

    public Restaurant() {}
    public Restaurant(Long restaurantId, String name, String address, String contactNumber, String mainImageUrl) {
        this.restaurantId = restaurantId; this.name = name; this.address = address; this.contactNumber = contactNumber; this.mainImageUrl = mainImageUrl;
    }
    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getMainImageUrl() { return mainImageUrl; }
    public void setMainImageUrl(String mainImageUrl) { this.mainImageUrl = mainImageUrl; }
    public Set<FoodItem> getFoodItems() { return foodItems; }
    public void setFoodItems(Set<FoodItem> foodItems) { this.foodItems = foodItems; }
    public Set<RestaurantImage> getRestaurantImages() { return restaurantImages; }
    public void setRestaurantImages(Set<RestaurantImage> restaurantImages) { this.restaurantImages = restaurantImages; }
    @Override public String toString() { return "Restaurant{"+"restaurantId="+restaurantId+", name='"+name+'\''+", address='"+address+'\''+", contactNumber='"+contactNumber+'\''+'}'; }
}
