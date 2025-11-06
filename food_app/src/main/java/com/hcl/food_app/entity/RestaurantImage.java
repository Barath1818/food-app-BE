package com.hcl.food_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_images")
public class RestaurantImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long imageId;
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    @JsonIgnore
    private Restaurant restaurant;

    public RestaurantImage() {}
    public RestaurantImage(Long imageId, String imageUrl, Restaurant restaurant) {
        this.imageId = imageId; this.imageUrl = imageUrl; this.restaurant = restaurant;
    }
    public Long getImageId() { return imageId; }
    public void setImageId(Long imageId) { this.imageId = imageId; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    @Override public String toString() { return "RestaurantImage{"+"imageId="+imageId+", imageUrl='"+imageUrl+'\''+'}'; }
}