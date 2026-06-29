package securite.jwt.Api.Dtos;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import securite.jwt.Api.Modeles.Product;
@Data
@RequiredArgsConstructor
public class CartRequestDto {
    private double price;
    private Long productId;
    private int StockQuantity;
    private String name;

}
