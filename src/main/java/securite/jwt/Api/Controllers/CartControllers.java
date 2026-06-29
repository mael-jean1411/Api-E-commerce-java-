package securite.jwt.Api.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import securite.jwt.Api.Dtos.CartItemResponse;
import securite.jwt.Api.Dtos.CartRequestDto;
import securite.jwt.Api.Modeles.CartItem;
import securite.jwt.Api.services.CartService;
import securite.jwt.Api.services.ServiceCart;

@RestController
@RequestMapping("/api/cart")
public class CartControllers {
    private final ServiceCart serviceCart;
    private final CartService cartService;

    public CartControllers(ServiceCart serviceCart, CartService cartService) {
        this.serviceCart = serviceCart;
        this.cartService = cartService;
    }

    @PostMapping
    public ResponseEntity<?> creeConnande(@RequestBody CartRequestDto cartRequestDto) {
        CartItemResponse cartItemResponse = serviceCart.creeCommande(cartRequestDto);
        if (cartItemResponse == null) {
            return new ResponseEntity<>("Try later", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(cartItemResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")

    public ResponseEntity<?> recupCart(@PathVariable Long id) {
        CartItem cartTrouve = cartService.recupCart(id);
        if (cartTrouve == null) {
            return new ResponseEntity<>(
                    "LE PRODUIT N'EXISTE PAS DANS LE  PANIER ", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(cartTrouve, HttpStatus.OK);

    }
    @PutMapping("/{id}")

    public ResponseEntity updateCart(@PathVariable Long id, @RequestBody CartItem cartItem) {
        CartItem cartItem1 = cartService.UpdateCart(id, cartItem);
        if (cartItem1 == null) {
            return new ResponseEntity<>(
                    "erreur le produit n'existe pas ", HttpStatus.NOT_FOUND);
        }

        return  new ResponseEntity<>(cartItem1,HttpStatus.OK);

    }
}


