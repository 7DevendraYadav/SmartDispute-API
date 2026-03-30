package com.cg.smartdispute.service;

import com.cg.smartdispute.model.GlobalCustomerDetail;

public interface SearchTransactionService {

  GlobalCustomerDetail getCentralCustomerDetailByAccount(Integer acctNo);

  GlobalCustomerDetail createCustomerDetail(GlobalCustomerDetail customerDetail);
}
