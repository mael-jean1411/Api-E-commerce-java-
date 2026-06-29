package securite.jwt.Api.services;

import securite.jwt.Api.Dtos.ProductRequeteDto;
import securite.jwt.Api.Dtos.ProductResponseDto;

public interface ProduitService {
    ProductResponseDto CreateProduct (ProductRequeteDto productRequeteDto);

}
