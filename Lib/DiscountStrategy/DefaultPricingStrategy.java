package Lib.DiscountStrategy;

import Lib.CartItem;

public class DefaultPricingStrategy implements DiscountStrategy {

    @Override
    public double CalculatePrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }

    
    
}
