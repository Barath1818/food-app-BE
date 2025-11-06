package com.hcl.food_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "food_images")
public class FoodImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long imageId;
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "food_item_id", nullable = false)
    @JsonIgnore
    private FoodItem foodItem;

    public FoodImage() {}
    public FoodImage(Long imageId, String imageUrl, FoodItem foodItem) {
        this.imageId = imageId; this.imageUrl = imageUrl; this.foodItem = foodItem;
    }
    public Long getImageId() { return imageId; }
    public void setImageId(Long imageId) { this.imageId = imageId; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }
    @Override public String toString() { return "FoodImage{"+"imageId="+imageId+", imageUrl='"+imageUrl+'\''+'}'; }
}

