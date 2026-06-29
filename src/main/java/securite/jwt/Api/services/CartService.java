package securite.jwt.Api.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import securite.jwt.Api.Dtos.CartItemResponse;
import securite.jwt.Api.Dtos.CartRequestDto;
import securite.jwt.Api.Modeles.CartItem;
import securite.jwt.Api.Modeles.Product;
import securite.jwt.Api.Repository.CartRepository;
import securite.jwt.Api.Repository.ProductRepository;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CartService implements  ServiceCart {
    private  final CartRepository cartRepository;
    private  final ProductRepository productRepository;




    @Override
    public CartItemResponse creeCommande(CartRequestDto cartRequestDto) {
        Product product =productRepository.findById(cartRequestDto.getProductId())
                .orElseThrow(()->new RuntimeException("Produit incrovable"));

        //je cree une nouvelle  boite  dans laquelle
        // je mets  la requete donc
        // les donneees envoyer par le
        // user je fais une condition
        // ou je compare le stcok
        // en Bdd en faissanr product.getS
        // les donnes saisi par le user

        int quantiteDemande = cartRequestDto.getStockQuantity();
        if(product.getStockQuantity()<quantiteDemande){
            throw  new RuntimeException(
                    "Stock insuffissant pour cre produit"+""+product.getName());
        }
        // je cree une nouvelle variable NouveauStock
        // je recupere directement
        // le stock  directement dans
        // le table de Product en faisanr
        // product.getStockQuantity
        // et je fais la soustraction avec la variable quantiteDemande
        // c'est la ou j'ai  mis ;e CqrtRequestDto
        // on mets a jour avec setStocKQuantite


        int nouveauStock =product.getStockQuantity()-quantiteDemande;
        product.setStockQuantity(nouveauStock);

        CartItem cart = new CartItem();
        cart.setQuantity(cartRequestDto.getStockQuantity());
        cart.setName(product.getName());
    
        cart.setPrice(product.getPrice());
        cart.setSubTotal(product.getPrice()*cartRequestDto.getStockQuantity());
        CartItem save=cartRepository.save(cart);

        CartItemResponse response = new CartItemResponse();

        response.setQuantity(save.getQuantity());
        response.setSubTotal(save.getSubTotal());
        response.setName(save.getName());
        response.setSubTotal(save.getSubTotal());
        response.setId(save.getId());
        response.setPrice(save.getPrice());
        return  response;

    }
    public CartItem recupCart(Long id){
        Optional<CartItem> cartItem = cartRepository.findById(id);

        if (cartItem.isPresent()){
            return cartItem.get();
        }
        return  null;

    }
    public CartItem  UpdateCart(Long id, CartItem item){
        Optional<CartItem> cartItem= cartRepository.findById(id);
        if (cartItem.isPresent()) {
            CartItem existe= cartItem.get();
            existe.setQuantity(item.getQuantity());
         
            CartItem save = cartRepository.save(existe);
            return save;

        }
        throw  new IllegalArgumentException("UPDAT FAILED TRY AGAIN ");

    }
}
