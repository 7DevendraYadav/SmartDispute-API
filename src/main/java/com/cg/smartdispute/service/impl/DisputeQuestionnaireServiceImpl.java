package com.cg.smartdispute.service.impl;

import com.cg.smartdispute.model.DisputeQuestionnaire;
import com.cg.smartdispute.repo.DisputeQuestionnaireRepo;
import com.cg.smartdispute.service.DisputeQuestionnaireService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DisputeQuestionnaireServiceImpl implements DisputeQuestionnaireService {

  @Autowired
  DisputeQuestionnaireRepo disputeQuestionnaireRepo;

  @Override
  public DisputeQuestionnaire saveDisputeQuestionnaire(DisputeQuestionnaire disputeQuestionnaire) {
    DisputeQuestionnaire savedDisputeQuestionnaire = disputeQuestionnaireRepo.saveAndFlush(
        disputeQuestionnaire);

    return savedDisputeQuestionnaire;
  }

  public Optional<DisputeQuestionnaire> getDisputeQuestionnaireById(Long id) {

    return disputeQuestionnaireRepo.findById(id);
  }


}
