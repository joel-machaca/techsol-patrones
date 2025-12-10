package pe.edu.idat.techsol.pricing;

import pe.edu.idat.techsol.entity.Product;

// Dynamic (ejemplo: si stock bajo subir precio)
public class DynamicPricing implements PricingStrategy {
    public double computePrice(Product p){
        if(p.getStock() < p.getMinStock()) return p.getBasePrice() * 1.2;
        return p.getBasePrice();
    }
    public String name(){ return "DYNAMIC"; }
}


