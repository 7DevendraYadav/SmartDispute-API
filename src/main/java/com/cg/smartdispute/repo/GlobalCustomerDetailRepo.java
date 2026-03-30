package com.cg.smartdispute.repo;

import com.cg.smartdispute.model.GlobalCustomerDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GlobalCustomerDetailRepo extends JpaRepository<GlobalCustomerDetail, Long> {

  public GlobalCustomerDetail findFirstByAcctNo(Integer acctNo);
}
