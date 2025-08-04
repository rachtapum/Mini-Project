package Lib.Discount;

import Lib.CartItem;
/**
 * กลยุทธ์การคิดราคาแบบปกติ
 */
public class DefaultPriceStrategy implements DiscountStrategy {
    @Override
    public double calculatePrice(CartItem item) {
       return item.getProduct().getPrice() * item.getQuantity();
    }
    
}