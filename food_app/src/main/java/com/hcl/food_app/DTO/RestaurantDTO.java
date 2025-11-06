package com.hcl.food_app.DTO;

public class RestaurantDTO {
    private Long restaurantId;
    private String name;
    private String address;
    private String contactNumber;
    private String mainImageUrl;

    public RestaurantDTO() {}
    public RestaurantDTO(Long restaurantId, String name, String address, String contactNumber, String mainImageUrl) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
        this.mainImageUrl = mainImageUrl;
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
    @Override public String toString() {
        return "RestaurantDTO{" +
                "restaurantId=" + restaurantId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}
