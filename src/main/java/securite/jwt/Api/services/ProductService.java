package securite.jwt.Api.services;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import securite.jwt.Api.Dtos.ProductRequeteDto;
import securite.jwt.Api.Dtos.ProductResponseDto;
import securite.jwt.Api.Modeles.Product;
import securite.jwt.Api.Repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements  ProduitService{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponseDto CreateProduct(ProductRequeteDto productRequeteDto) {
        Product product= new Product();
        product.setName(productRequeteDto.getName());
        product.setPrice(productRequeteDto.getPrice());
        product.setPurChasePrice(productRequeteDto.getPurChasePrice());
        product.setStockQuantity(productRequeteDto.getStockQuantity());
        if(product.getStockQuantity()==0|| product.getPrice() ==0||product.getPurChasePrice()==0) {
            return  null;
        }

        Product product1= productRepository.save(product);

        ProductResponseDto CreateResponseDto =  new ProductResponseDto();
        CreateResponseDto.setId(product1.getId());
         CreateResponseDto.setName(product1.getName());
         CreateResponseDto.setPrice(product1.getPrice());
         CreateResponseDto.setStockQuantity(product1.getStockQuantity());


         return  CreateResponseDto;




    }

    public List<Product> recupererProduit(){
        return productRepository.findAll();
    }

  public Product getParId(Long id){
      Optional<Product> prod = productRepository.findById(id);
      if(prod.isPresent()){
          return  prod.get();
      }
     return null;

  }
  public  Product Update(Long id  , Product edit ){
        Optional<Product> prod = productRepository.findById(id);
        if(prod.isPresent()){
            Product existe = prod.get();
            existe.setName(edit.getName());
            existe.setPrice(edit.getPrice());
            existe.setPurChasePrice(edit.getPurChasePrice());
            existe.setStockQuantity(edit.getStockQuantity());
            Product p =  productRepository.save(existe);
            return  p;




        }
      throw  new IllegalArgumentException("erreur le produits n'existe pas impossible de " +
                                          "modifier!");
  }

  public Product Delete(Long id) {
      Optional<Product> prod = productRepository.findById(id);
      if(prod.isPresent()){
          Product productTotale =prod.get();
          productRepository.delete(productTotale);
          return  productTotale;
      }
      return  null;


  }

}
