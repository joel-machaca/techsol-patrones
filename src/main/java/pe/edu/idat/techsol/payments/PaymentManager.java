package pe.edu.idat.techsol.payments;

import org.springframework.stereotype.Service;


import java.util.HashMap;
import java.util.HashSet;

import java.util.Map;
import java.util.Set;

@Service
public class PaymentManager {
    private final Map<String, PaymentAdapter> adapters = new HashMap<>();
    private final Set<String> enabled = new HashSet<>();

    public PaymentManager() {
        register(new PaypalAdapter());
        register(new YapeAdapter());
        register(new PlinAdapter());

        enabled.add("PAYPAL");
        enabled.add("YAPE");
    }

    // registrar adaptadores
    public void register(PaymentAdapter a) {
        adapters.put(a.name(), a);
    }

    // listar pasarelas
    public Set<String> available() {
        return adapters.keySet();
    }

    // habilitar / deshabilitar
    public void setEnabled(String name, boolean on) {
        if(on) enabled.add(name.toUpperCase());
        else enabled.remove(name.toUpperCase());
    }

    // verificar si está habilitada
    public boolean isEnabled(String name){
        return enabled.contains(name.toUpperCase());
    }

    // ejecutar pago
    public boolean pay(String name, double amount, String ref) {
        name = name.toUpperCase();

        if (!isEnabled(name))
            throw new RuntimeException("Pasarela deshabilitada");

        PaymentAdapter a = adapters.get(name);

        if (a == null)
            throw new RuntimeException("Pasarela no existe");

        return a.pay(amount, ref);
    }
}

