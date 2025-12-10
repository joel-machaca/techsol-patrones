package pe.edu.idat.techsol.payments;

public interface PaymentAdapter {
    String name();
    boolean pay(double amount, String reference);
}
