package pe.edu.idat.techsol.stock;

import lombok.Data;
import pe.edu.idat.techsol.entity.Product;

@Data
public class StockResponse {
    private Product product;
    private String alert;

    public StockResponse(Product product, String alert){
        this.product = product;
        this.alert = alert;
    }
}