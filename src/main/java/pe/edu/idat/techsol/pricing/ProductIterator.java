package pe.edu.idat.techsol.pricing;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductIterator {
    private final ProductRepository repo;

    public Page<Product> list(int page, int size, String q){
        Pageable p = PageRequest.of(page, size);
        if(q==null || q.isBlank()) return repo.findAll(p);

        return repo.findAll(p).map(prod -> prod)
                ;
    }
}
