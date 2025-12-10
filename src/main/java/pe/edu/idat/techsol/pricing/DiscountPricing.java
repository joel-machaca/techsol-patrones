package pe.edu.idat.techsol.pricing;

import pe.edu.idat.techsol.entity.Product;


public class DiscountPricing implements PricingStrategy {
    private final double percent;
    public DiscountPricing(double percent){ this.percent = percent; }
    public double computePrice(Product p){ return p.getBasePrice() * (1 - percent/100.0); }
    public String name(){ return "DISCOUNT_"+percent; }
}

