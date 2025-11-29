package com.amigos.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author pc
 **/
@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {
}
