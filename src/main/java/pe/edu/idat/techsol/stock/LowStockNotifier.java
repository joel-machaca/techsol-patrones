package pe.edu.idat.techsol.stock;


import org.springframework.stereotype.Component;

@Component

public class LowStockNotifier implements StockListener {

    @Override
    public void onLowStock(Long productId, String productName, int stock){
        System.out.println("ALERTA: Stock bajo de "+productName+" (id:"+productId+") stock="+stock);
    }
}