package com.cg.smartdispute.service.impl;

import com.cg.smartdispute.model.DisputeQualify;
import com.cg.smartdispute.repo.DisputeQualifyRepo;
import com.cg.smartdispute.service.DisputeQualifyService;
import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DisputeQualifyImpl implements DisputeQualifyService {

  @Autowired
  DisputeQualifyRepo disputeQualifyRepo;
  @Autowired
  ZeebeClient client;

  @Override
  public DisputeQualify saveDisputeQualify(DisputeQualify disputeQualify) {

    return disputeQualifyRepo.saveAndFlush(disputeQualify);
  }

}
