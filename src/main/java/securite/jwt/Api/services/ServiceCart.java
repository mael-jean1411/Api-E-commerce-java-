package securite.jwt.Api.services;

import securite.jwt.Api.Dtos.CartItemResponse;
import securite.jwt.Api.Dtos.CartRequestDto;
import securite.jwt.Api.Modeles.CartItem;

public interface ServiceCart {
    CartItemResponse creeCommande (CartRequestDto cartRequestDto);

}
