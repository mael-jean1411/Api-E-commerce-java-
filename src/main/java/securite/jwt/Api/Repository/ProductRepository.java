package securite.jwt.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import securite.jwt.Api.Dtos.ProductResponseDto;
import securite.jwt.Api.Modeles.Product;

public interface ProductRepository extends JpaRepository<Product ,Long> {

}
