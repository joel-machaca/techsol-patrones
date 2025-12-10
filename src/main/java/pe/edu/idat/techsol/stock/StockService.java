package pe.edu.idat.techsol.stock;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.idat.techsol.repository.ProductRepository;
import pe.edu.idat.techsol.entity.Product;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockService{
    private final ProductRepository repo;
    private final List<StockListener> listeners = new ArrayList<>();

    @PostConstruct
    public void testCheck() {
        if(listeners.isEmpty()) {
            System.out.println("Listeners vacíos! No se dispararán alertas");
        } else {
            System.out.println("Listeners registrados: " + listeners.size());
        }
    }

    @Autowired
    public StockService(ProductRepository repo, List<StockListener> listeners) {
        this.repo = repo;
        this.listeners.addAll(listeners);
    }

    public StockResponse save(Product p){
        Product saved = repo.save(p);
        String alert = null;
        if(saved.getStock() < saved.getMinStock()){
            for(StockListener l: listeners) l.onLowStock(saved.getId(), saved.getName(), saved.getStock());
            alert = "ALERTA: Stock bajo de " + saved.getName();
        }
        return new StockResponse(saved, alert);
    }

    public void check(Product p){
        if(p.getStock() < p.getMinStock()){
            for(StockListener l: listeners) l.onLowStock(p.getId(), p.getName(), p.getStock());
        }
    }
}
