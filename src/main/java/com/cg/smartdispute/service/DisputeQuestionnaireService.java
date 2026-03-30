package com.cg.smartdispute.service;

import com.cg.smartdispute.model.DisputeQuestionnaire;
import java.util.Optional;

public interface DisputeQuestionnaireService {

  DisputeQuestionnaire saveDisputeQuestionnaire(DisputeQuestionnaire disputeQuestionnaire);

  Optional<DisputeQuestionnaire> getDisputeQuestionnaireById(Long id);
}
