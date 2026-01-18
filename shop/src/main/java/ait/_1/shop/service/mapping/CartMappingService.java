package ait._1.shop.service.mapping;

import ait._1.shop.model.dto.CartDTO;
import ait._1.shop.model.entity.Cart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = ProductMappingService.class)
public interface CartMappingService {

    Cart mapDtoToEntity(CartDTO dto);
    CartDTO mapEntityToDto(Cart entity);
}
