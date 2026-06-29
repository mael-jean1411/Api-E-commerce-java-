package securite.jwt.Api.Modeles;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "cartItems")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private double price;
    private  String name;
    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Product product;
    private int quantity;
    private double subTotal;
}
