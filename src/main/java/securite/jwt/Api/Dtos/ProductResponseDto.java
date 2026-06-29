package securite.jwt.Api.Dtos;

import lombok.Data;
import securite.jwt.Api.Modeles.Product;
@Data
public class ProductResponseDto {
    private Long id;
    private String name;
    private int StockQuantity;
    private double subTotal;
    private double price;
}
