package pe.edu.idat.techsol.pricing;

import pe.edu.idat.techsol.entity.Product;

public interface PricingStrategy {
    double computePrice(Product p);
    String name();
}
