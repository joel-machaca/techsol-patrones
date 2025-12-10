package pe.edu.idat.techsol.payments;

public class PlinAdapter implements PaymentAdapter{
    @Override
    public String name() {
        return "PLIN";
    }

    @Override
    public boolean pay(double amount, String reference){ return true; }
}
