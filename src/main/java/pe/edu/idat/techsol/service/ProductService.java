package pe.edu.idat.techsol.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.pricing.PricingManager;
import pe.edu.idat.techsol.repository.ProductRepository;
import pe.edu.idat.techsol.stock.StockResponse;
import pe.edu.idat.techsol.stock.StockService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final StockService stockService;
    private final PricingManager pricingManager;

    public List<Product> list(){
        return repo.findAll();
    }

    public StockResponse save(Product p){
        return stockService.save(p);
    }

    public StockResponse update(Long id, Product p){
        Product old = repo.findById(id).orElseThrow();
        old.setName(p.getName());
        old.setStock(p.getStock());
        old.setMinStock(p.getMinStock());
        old.setBasePrice(p.getBasePrice());
        return stockService.save(old);
    }

    public double getPrice(Long id){
        Product p = repo.findById(id).orElseThrow();
        return pricingManager.price(p);
    }
    public Page<Product> listPaged(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAll(pageable);
    }
}
