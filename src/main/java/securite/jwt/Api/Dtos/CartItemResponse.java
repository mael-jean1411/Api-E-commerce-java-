package securite.jwt.Api.Dtos;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import securite.jwt.Api.Modeles.Product;
@Data
@RequiredArgsConstructor
public class CartItemResponse {
private int Quantity;
    private double subTotal;
    private String name;
    private  double price;
    private  Long id;

}
