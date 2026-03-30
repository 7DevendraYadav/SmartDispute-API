package com.cg.smartdispute.repo;

import com.cg.smartdispute.model.SmartDisputeDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SmartDisputeDetailRepo extends JpaRepository<SmartDisputeDetail, Long> {

  SmartDisputeDetail findFirstByCustomerDetail_Transactions_TranIdOrderByCreatedOnDesc(
      Long transactionId);


}
