package securite.jwt.Api.Dtos;

import lombok.Data;
import securite.jwt.Api.Modeles.Product;
@Data
public class ProductRequeteDto {
    private Product product;

    private String name;
    private int StockQuantity;
    private double purChasePrice;
    private double subTotal;
    private int price;


}
