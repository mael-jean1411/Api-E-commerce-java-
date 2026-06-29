package securite.jwt.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import securite.jwt.Api.Modeles.CartItem;

public interface CartRepository extends JpaRepository<CartItem,Long> {

}
