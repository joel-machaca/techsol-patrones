package pe.edu.idat.techsol.payments;

public class PaypalAdapter implements PaymentAdapter {
    @Override
    public String name() {
        return "PAYPAL";
    }

    @Override
    public boolean pay(double amount, String reference) {
        return true;
    }

}
