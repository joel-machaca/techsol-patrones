package pe.edu.idat.techsol.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.service.ProductService;
import pe.edu.idat.techsol.stock.StockResponse;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductRestController {

    private final ProductService productService;

    @GetMapping
    public List<Product> list() {
        return productService.list();
    }

    @PostMapping
    public StockResponse create(@RequestBody Product p){
        return productService.save(p);
    }

    @PutMapping("/{id}")
    public StockResponse update(@PathVariable Long id, @RequestBody Product p){
        return productService.update(id, p);
    }

    @GetMapping("/{id}/price")
    public double price(@PathVariable Long id){
        return productService.getPrice(id);
    }
}
