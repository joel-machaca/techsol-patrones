package pe.edu.idat.techsol.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.techsol.payments.PaymentManager;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentRestController {
    private final PaymentManager pm;

    @GetMapping("/list")
    public Object list() {
        return pm.available();
    }

    @PostMapping("/enable/{name}")
    public void enable(@PathVariable String name) {
        pm.setEnabled(name, true);
    }

    @PostMapping("/disable/{name}")
    public void disable(@PathVariable String name) {
        pm.setEnabled(name, false);
    }

    @PostMapping("/pay/{name}")
    public String pay(@PathVariable String name, @RequestParam double amount) {
        try {
            boolean ok = pm.pay(name.toUpperCase(), amount, "ref123");
            return ok ? "OK" : "FAIL";
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
