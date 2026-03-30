package com.cg.smartdispute.controller;

import com.cg.smartdispute.model.GlobalCustomerDetail;
import com.cg.smartdispute.service.SearchTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class SearchTransactionController extends BaseController {

  @Autowired
  private SearchTransactionService searchTransactionService;


  @GetMapping("/account/{acctNo}")
  public ResponseEntity<GlobalCustomerDetail> getCentralCustomerDetailByAccount(
      @PathVariable Integer acctNo) {
    GlobalCustomerDetail centralCustomerDetail = searchTransactionService.getCentralCustomerDetailByAccount(
        acctNo);
    return ResponseEntity.ok(centralCustomerDetail);
  }

  @PostMapping("/account")
  public ResponseEntity<GlobalCustomerDetail> createCustomerDetail(
      @RequestBody GlobalCustomerDetail centralCustomerDetail) {
    centralCustomerDetail = searchTransactionService.createCustomerDetail(centralCustomerDetail);
    return ResponseEntity.ok(centralCustomerDetail);
  }

}