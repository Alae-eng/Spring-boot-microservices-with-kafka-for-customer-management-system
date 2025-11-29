package com.amigos.fraud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author pc
 **/
@Repository
public interface FraudCheckHistoryRepo extends JpaRepository<FraudCheckHistory, Long> {
}
