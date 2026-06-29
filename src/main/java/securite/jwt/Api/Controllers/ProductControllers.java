package securite.jwt.Api.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import securite.jwt.Api.Dtos.ProductRequeteDto;
import securite.jwt.Api.Dtos.ProductResponseDto;
import securite.jwt.Api.Modeles.Product;
import securite.jwt.Api.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductControllers {
    private final ProductService productService;

    public ProductControllers(ProductService productService) {
        this.productService = productService;
    }


@PostMapping
    public ResponseEntity<?> createProduct(@RequestBody  ProductRequeteDto productRequeteDto){
      ProductResponseDto productCreate= productService.CreateProduct(productRequeteDto);
        if(productCreate==null){
            return new ResponseEntity<>(
                    "Oups! vous avez  du faire" +
                            " un erreur verifer que" +
                            " tous les champs  sont  superieur  a 0 ",
                    HttpStatus.BAD_REQUEST);
        }
        return  new ResponseEntity<>(productCreate,HttpStatus.CREATED);
}
@GetMapping
public List<Product> otenirProduit(){
        return productService.recupererProduit();

}
@GetMapping("/{id}")
    public  ResponseEntity<?> obtenirParId(@PathVariable Long id){
        Product productTrouve= productService.getParId(id);
        if(productTrouve==null){
            return  new ResponseEntity<>("produit non trouver ",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(productTrouve,HttpStatus.OK);

}
@PutMapping("/{id}")
    public ResponseEntity<?> UpdateProduct(@PathVariable Long id ,@RequestBody Product product){
        Product productUpate = productService.Update(id ,product);
        if(productUpate==null){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(productUpate,HttpStatus.OK);

}
@DeleteMapping("/{id}")
     public ResponseEntity<String> deleteProduit(@PathVariable Long id ){
        Product  estSupp= productService.Delete(id);

        if(estSupp == null){
            return  new ResponseEntity<>("Le produit  n'existe  pqs en BDD",HttpStatus.NOT_FOUND);

        }
         return new ResponseEntity<>("Produit supprimer avce succes",HttpStatus.OK);

}

}
