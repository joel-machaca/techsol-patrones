package pe.edu.idat.techsol.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.techsol.entity.Pedido;
import pe.edu.idat.techsol.entity.Product;
import pe.edu.idat.techsol.service.PedidoService;
import pe.edu.idat.techsol.service.ProductService;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoRestController {

    private final PedidoService service;
    private final ProductService productService;

    @PostMapping
    public Pedido create(@RequestParam String cliente, @RequestParam double total){
        return service.create(cliente, total);
    }

    @PostMapping("/{id}/state")
    public Pedido changeState(@PathVariable Long id, @RequestParam String state){
        return service.changeState(id, state);
    }

    @PostMapping("/restore")
    public Pedido restore(){
        return service.restoreLast();
    }
    @GetMapping("/paged")
    public Page<Product> listPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        return productService.listPaged(page, size);
    }
}