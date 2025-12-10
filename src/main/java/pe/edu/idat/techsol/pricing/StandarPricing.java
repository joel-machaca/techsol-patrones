package pe.edu.idat.techsol.pricing;

import pe.edu.idat.techsol.entity.Product;

public class StandarPricing implements PricingStrategy{
    public double computePrice(Product p){ return p.getBasePrice(); }
    public String name(){ return "STANDARD"; }
}

