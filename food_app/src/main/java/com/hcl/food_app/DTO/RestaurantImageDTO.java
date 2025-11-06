package com.hcl.food_app.DTO;

public class RestaurantImageDTO {
    private Long imageId;
    private String imageUrl;
    private Long restaurantId;

    public RestaurantImageDTO() {}

    public RestaurantImageDTO(Long imageId, String imageUrl, Long restaurantId) {
        this.imageId = imageId;
        this.imageUrl = imageUrl;
        this.restaurantId = restaurantId;
    }

    public Long getImageId() { return imageId; }
    public void setImageId(Long imageId) { this.imageId = imageId; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }

    @Override
    public String toString() {
        return "RestaurantImageDTO{" +
                "imageId=" + imageId +
                ", imageUrl='" + imageUrl + '\'' +
                ", restaurantId=" + restaurantId +
                '}';
    }
}
