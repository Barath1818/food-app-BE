package com.hcl.food_app.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private Order order;

    @ManyToOne
    @JoinColumn(name = "food_item_id")
    @JsonIgnore
    private FoodItem product;

    private Integer quantity;
    private double discount;
    private double orderedProductPrice;

//    @Column(name = "price_at_purchase")
//    private double priceAtPurchase;

    public OrderItem() {}

    public OrderItem(Long orderItemId, Order order, FoodItem product, Integer quantity,
                     double discount, double orderedProductPrice) {
        this.orderItemId = orderItemId;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        this.orderedProductPrice = orderedProductPrice;
//        this.priceAtPurchase = priceAtPurchase;
    }

	public Long getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public FoodItem getProduct() {
		return product;
	}

	public void setProduct(FoodItem product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public double getOrderedProductPrice() {
		return orderedProductPrice;
	}

	public void setOrderedProductPrice(double orderedProductPrice) {
		this.orderedProductPrice = orderedProductPrice;
	}

//	public double getPriceAtPurchase() {
//		return priceAtPurchase;
//	}
//
//	public void setPriceAtPurchase(double priceAtPurchase) {
//		this.priceAtPurchase = priceAtPurchase;
//	}

	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", order=" + order + ", product=" + product + ", quantity="
				+ quantity + ", discount=" + discount + ", orderedProductPrice=" + orderedProductPrice
				+ ", priceAtPurchase="  + "]";
	}

	
    // Getters and setters...
    
	
//	[OrderItem 
//	[orderItemId=null, order=null, product=
//			FoodItem{foodItemId=1, name='cheese piza', price=200.0}, quantity=5, discount=0.0, orderedProductPrice=1000.0, priceAtPurchase=200.0], 
//	OrderItem [orderItemId=null, order=null, product=FoodItem{foodItemId=1, name='cheese piza', price=200.0}, 
//	quantity=20, discount=0.0, orderedProductPrice=4000.0, priceAtPurchase=200.0],
//	OrderItem [orderItemId=null, order=null, 
//	product=FoodItem{foodItemId=1, name='cheese piza', price=200.0}, quantity=30, discount=0.0, orderedProductPrice=6000.0, priceAtPurchase=200.0],
//	OrderItem [orderItemId=null, order=null, product=FoodItem{foodItemId=1, name='cheese piza', price=200.0}, quantity=5, discount=0.0, orderedProductPrice=1000.0, priceAtPurchase=200.0]]

}

