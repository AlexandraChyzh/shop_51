package ait._1.shop.service.interfaces;

import ait._1.shop.model.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {

    CustomerDTO save(CustomerDTO dto);
    List<CustomerDTO> getAllActiveCustomers();
    CustomerDTO getActiveCustomerById(Long customerId);
    CustomerDTO updateCustomerById(Long customerId, CustomerDTO dto);
    void deleteCustomerById(Long customerId);
//➢ Удалить покупателя из базы данных по его имени
//➢ Восстановить удалённого покупателя в базе данных по его идентификатору
//➢ Вернуть общее количество покупателей в базе данных (активных)
//➢ Вернуть стоимость корзины покупателя по его идентификатору (если он активен)
//➢ Вернуть среднюю стоимость продукта в корзине покупателя по его идентификатору (если он
//активен)
//➢ Добавить товар в корзину покупателя по их идентификаторам (если оба активны)
    void addProductToCustomersCart(Long customerId, Long productId);

//➢ Удалить товар из корзины покупателя по их идентификаторам
//➢ Полностью очистить корзину покупателя по его идентификатору (если он активен)
}
