package pe.edu.idat.techsol.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.repository.ProductRepository;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final ProductRepository prodRepo;
    @Override
    public void run(String... args){
        prodRepo.save(new Product(null,"Lapicero",10,5,1.5));
        prodRepo.save(new Product(null,"Cuaderno",3,5,4.0));
    }
}
