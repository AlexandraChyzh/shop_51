package ait._1.shop.service.mapping;

import ait._1.shop.model.dto.CustomerDTO;
import ait._1.shop.model.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = CartMappingService.class)
public interface CustomerMappingService {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cart", ignore = true)
    @Mapping(target = "active", constant = "true")
    Customer mapDtoToEntity(CustomerDTO dto);
    CustomerDTO mapEntityToDto(Customer entity);

}
