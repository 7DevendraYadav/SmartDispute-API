package com.cg.smartdispute.controller;

import com.cg.smartdispute.model.DisputeQualify;
import com.cg.smartdispute.service.DisputeQualifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class DisputeQualifyController extends BaseController {

  @Autowired
  DisputeQualifyService disputeQualifyService;

  @PostMapping(value = "/case/dispute/qualify")
  public ResponseEntity<DisputeQualify> createCaseDetails(
      @RequestBody DisputeQualify disputeQualify) {
    return new ResponseEntity<>(disputeQualifyService.saveDisputeQualify(disputeQualify),
        HttpStatus.CREATED);
  }

}
