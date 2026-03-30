package com.cg.smartdispute.controller;

import com.cg.smartdispute.model.DisputeQuestionnaire;
import com.cg.smartdispute.service.DisputeQuestionnaireService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class DisputeQuestionnaireController extends BaseController {

  @Autowired
  DisputeQuestionnaireService disputeQuestionnaireService;

  @PostMapping("/case/dispute/questionnaire")
  public ResponseEntity<DisputeQuestionnaire> createCaseDetails(
      @RequestBody DisputeQuestionnaire disputeQuestionnaire) {
    return new ResponseEntity<>(
        disputeQuestionnaireService.saveDisputeQuestionnaire(disputeQuestionnaire),
        HttpStatus.CREATED);
  }

  @GetMapping("/case/dispute/{id}")
  public ResponseEntity<DisputeQuestionnaire> getDisputeQuestionnaireById(@PathVariable Long id) {
    Optional<DisputeQuestionnaire> disputeQuestionnaire = disputeQuestionnaireService.getDisputeQuestionnaireById(
        id);
    if (disputeQuestionnaire.isPresent()) {
      return new ResponseEntity<>(disputeQuestionnaire.get(), HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

}
