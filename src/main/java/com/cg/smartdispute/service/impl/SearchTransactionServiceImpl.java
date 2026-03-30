package com.cg.smartdispute.service.impl;

import com.cg.smartdispute.model.GlobalCustomerDetail;
import com.cg.smartdispute.repo.GlobalCustomerDetailRepo;
import com.cg.smartdispute.repo.GlobalTransactionDetailRepo;
import com.cg.smartdispute.service.SearchTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class SearchTransactionServiceImpl implements SearchTransactionService {

  @Autowired
  GlobalCustomerDetailRepo globalCustomerDetailRepo;

  @Autowired
  GlobalTransactionDetailRepo globalTransactionDetailRepo;


  @Override
  public GlobalCustomerDetail getCentralCustomerDetailByAccount(Integer acctNo) {
    return globalCustomerDetailRepo.findFirstByAcctNo(acctNo);
  }

  @Override
  public GlobalCustomerDetail createCustomerDetail(GlobalCustomerDetail globalCustomerDetail) {

    GlobalCustomerDetail savedCustomerDetail = globalCustomerDetailRepo.save(globalCustomerDetail);
    //System.out.println("Saved Customer Detail: " + savedCustomerDetail);

    if (globalCustomerDetail.getTransactions() != null) {
      globalCustomerDetail.setTransactions(
          globalTransactionDetailRepo.saveAllAndFlush(globalCustomerDetail.getTransactions()));
    }

    return savedCustomerDetail;
  }


}
