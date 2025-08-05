

package Lib.DiscountStrategy;

import Lib.CartItem;

public interface DiscountStrategy {

    double CalculatePrice(CartItem item);
    
}