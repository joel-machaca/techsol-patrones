package pe.edu.idat.techsol.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.idat.techsol.entity.Pedido;
import pe.edu.idat.techsol.repository.PedidoRepository;

import java.util.ArrayDeque;
import java.util.Deque;


@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository repo;
    private final Deque<Pedido> mementos = new ArrayDeque<>();

    public Pedido create(String cliente, double total){
        Pedido p = new Pedido();
        p.setCliente(cliente);
        p.setTotal(total);
        p.setEstado("CREADO");

        Pedido saved = repo.save(p);
        saved.setSnapshot(snapshotOf(saved));
        repo.save(saved);

        saveMemento(saved);
        return saved;
    }

    public Pedido changeState(Long id, String newState){
        Pedido p = repo.findById(id).orElseThrow();
        saveMemento(p);
        p.setEstado(newState);
        p.setSnapshot(snapshotOf(p));
        return repo.save(p);
    }

    public void saveMemento(Pedido p){
        Pedido copy = new Pedido(p.getId(), p.getCliente(), p.getEstado(), p.getTotal(), p.getSnapshot());
        mementos.push(copy);
    }

    public Pedido restoreLast(){
        if(mementos.isEmpty()) throw new RuntimeException("No hay mementos");
        Pedido prev = mementos.pop();
        return repo.save(prev);
    }

    private String snapshotOf(Pedido p){
        return p.getId()+":"+p.getCliente()+":"+p.getEstado()+":"+p.getTotal();
    }
}

