package pe.edu.idat.techsol.payments;

public class YapeAdapter implements PaymentAdapter{
    @Override
    public String name() {
        return "YAPE";
    }

    @Override
    public boolean pay(double amount, String reference) {
        return true;
    }
}
