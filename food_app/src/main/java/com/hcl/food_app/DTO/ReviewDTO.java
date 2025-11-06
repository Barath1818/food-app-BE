package com.hcl.food_app.DTO;


public class ReviewDTO {
    private int rating;
    private String comment;
    private Long foodItemId;
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Long getFoodItemId() {
		return foodItemId;
	}
	public void setFoodItemId(Long foodItemId) {
		this.foodItemId = foodItemId;
	}
	@Override
	public String toString() {
		return "ReviewDTO [rating=" + rating + ", comment=" + comment + ", foodItemId=" + foodItemId + "]";
	}
	public ReviewDTO(int rating, String comment, Long foodItemId) {
		super();
		this.rating = rating;
		this.comment = comment;
		this.foodItemId = foodItemId;
	}
	public ReviewDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}