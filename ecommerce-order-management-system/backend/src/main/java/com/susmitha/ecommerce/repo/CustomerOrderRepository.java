package com.susmitha.ecommerce.repo;

import com.susmitha.ecommerce.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
}
