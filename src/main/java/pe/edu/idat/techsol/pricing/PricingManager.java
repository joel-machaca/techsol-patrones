package pe.edu.idat.techsol.pricing;

import org.springframework.stereotype.Service;
import pe.edu.idat.techsol.entity.Product;

@Service
public class PricingManager {
    private PricingStrategy strategy = new StandarPricing();

    public void setStrategy(PricingStrategy s){ this.strategy = s; }
    public double price(Product p){ return strategy.computePrice(p); }
    public String current(){ return strategy.name(); }
}


