package com.coffeeshop.order;

public class TakeawayOrder extends Order {

    private final int pickupNumber;

    public TakeawayOrder(int pickupNumber) {
        this.pickupNumber = pickupNumber;
    }

    public int getPickupNumber() {
        return pickupNumber;
    }

    @Override
    public String getOrderType() {
        return "Takeaway";
    }
}