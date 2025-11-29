package com.amigos.fraud;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author pc
 **/
@AllArgsConstructor
@Service
public class FraudCheckService {
    private final FraudCheckHistoryRepo repo;

    public boolean isFraudulent(Integer customerId){

        LocalDateTime ldt = LocalDateTime.now();
        FraudCheckHistory fraud= new FraudCheckHistory();
        fraud.setCustomerId(customerId);
        fraud.setFraudster(false);
        fraud.setIsCreatedAt(ldt);
        repo.save(FraudCheckHistory.builder()
                .customerId(customerId)
                .isFraudster(false)
                .isCreatedAt(LocalDateTime.now())
                .build());
        return false; //in real life you would want to use a third-part service
    }
}
