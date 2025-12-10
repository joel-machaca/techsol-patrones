package pe.edu.idat.techsol.stock;


public interface StockListener {
    void onLowStock(Long productId, String productName, int stock);
}
