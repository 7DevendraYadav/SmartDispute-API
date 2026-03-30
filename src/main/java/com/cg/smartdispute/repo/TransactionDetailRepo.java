package com.cg.smartdispute.repo;

import com.cg.smartdispute.model.TransactionDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionDetailRepo extends JpaRepository<TransactionDetail, Long> {

  public boolean existsByacctNo(Long acctNo);

  public Integer countByTranId(Long acctNo);

  public boolean existsByTranId(Long tranId);

  public boolean findByacctNoAndTranId(Long acctNo, Long tranId);

}
