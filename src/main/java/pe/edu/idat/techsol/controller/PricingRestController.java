package pe.edu.idat.techsol.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.pricing.DiscountPricing;
import pe.edu.idat.techsol.pricing.DynamicPricing;
import pe.edu.idat.techsol.pricing.PricingManager;
import pe.edu.idat.techsol.pricing.StandarPricing;
import pe.edu.idat.techsol.repository.ProductRepository;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingRestController {

    private final PricingManager manager;
    private final ProductRepository repo;

    @PostMapping("/strategy/standard")
    public String setStandard() {
        manager.setStrategy(new StandarPricing());
        return "STANDARD OK";
    }

    @PostMapping("/strategy/discount")
    public String setDiscount(@RequestParam double percent) {
        manager.setStrategy(new DiscountPricing(percent));
        return "DISCOUNT " + percent + "% OK";
    }

    @PostMapping("/strategy/dynamic")
    public String setDynamic() {
        manager.setStrategy(new DynamicPricing());
        return "DYNAMIC OK";
    }

    @GetMapping("/product/{id}")
    public double compute(@PathVariable Long id) {
        Product p = repo.findById(id).orElseThrow();
        return manager.price(p);
    }
}