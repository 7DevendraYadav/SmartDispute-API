package com.cg.smartdispute.controller;

import com.cg.smartdispute.dto.CentralCustomerDetailDTO;
import com.cg.smartdispute.dto.NeedInfoTaskDetailDTO;
import com.cg.smartdispute.model.SmartDisputeDetail;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class DisputeDetailsController extends BaseController {

  @PostMapping("/case/trigger-process")
  public ResponseEntity<SmartDisputeDetail> createCaseDetails(
      @RequestBody CentralCustomerDetailDTO customerDetail) throws Exception {
    return new ResponseEntity<>(disputeDetailsService.saveDisputeDetails(customerDetail),
        HttpStatus.CREATED);
  }


  @PutMapping("/update-case/{actions}")
  public ResponseEntity<SmartDisputeDetail> updateCaseDetails(@PathVariable String actions,
      @RequestBody SmartDisputeDetail smartDisputeDetail) {
    SmartDisputeDetail updatedDetail = disputeDetailsService.updateCaseDetails(actions,
        smartDisputeDetail);
    return ResponseEntity.ok(updatedDetail);
  }

  @PutMapping("/customer/{caseId}/{actions}")
  public ResponseEntity<String> customerNeedInfo(@PathVariable Long caseId,
      @PathVariable String actions, @RequestBody SmartDisputeDetail smartDisputeDetail) {
    disputeDetailsService.customerInfo(caseId, actions, smartDisputeDetail);
    return new ResponseEntity<>(HttpStatus.OK);
  }

  @GetMapping("/case/{disputeId}")
  public ResponseEntity<SmartDisputeDetail> fetchDisputeDetails(@PathVariable Long disputeId) {
    SmartDisputeDetail samrtDisputeDetail = disputeDetailsService.fetchDisputeDetails(disputeId);
    return ResponseEntity.ok(samrtDisputeDetail);
  }

  @GetMapping("/cases")
  public ResponseEntity<List<SmartDisputeDetail>> fetchAllDisputeDetails() {
    List<SmartDisputeDetail> smartDisputeDetails = disputeDetailsService.findAll();
    // System.out.println("Fetching all dispute details");
    return ResponseEntity.ok(smartDisputeDetails);
  }
//	@GetMapping("/cases")
//	public ResponseEntity<List<SmartDisputeDetail>> fetchAllDisputeDetails() {
//		List<SmartDisputeDetail> smartDisputeDetails = disputeDetailsService.findAll();
//		return ResponseEntity.ok(smartDisputeDetails);
//	}

//	@PostMapping("/case/case-details")
//	public ResponseEntity<AssessmentDetail> createCaseDetails(@RequestBody AssessmentDetail assessmentDetail) {
//		//AssessmentDetail savedCaseDetails = caseDetailsService.saveCaseDetails(assessmentDetail);
//		//return new ResponseEntity<>(savedCaseDetails, HttpStatus.CREATED);
//		return null;
//	}

//    getAllDisputeDetails(){
//
//        disputeDetailsRepo.finaLl(){
//
//        }
//    }

//	@PostMapping("/dispute/dispute-details")
//	public ResponseEntity<SmartDisputeDetail> createDisputeDetails(@RequestBody SmartDisputeDetail SmartDisputeDetail)
//	{
//		SmartDisputeDetail savedDetails =disputeDetailsService.saveDisputeDetails(SmartDisputeDetail);
//		return new ResponseEntity<>(savedDetails, HttpStatus.CREATED);
//	}
//
//	@PutMapping("/update/disputeReason/{disputeReason}")
//	public void updateDisputeDetailsByReason(@PathVariable String disputeReason,@RequestBody SmartDisputeDetail newDetails)
//	{
//		disputeDetailsService.updateDisputeDetailsByReason(disputeReason, newDetails);
//	}
//
//	@PutMapping("/update/disputeType/{disputeType}")
//	public void updateDisputeDetailsByType(@PathVariable String disputeType, @RequestBody SmartDisputeDetail newDetails)
//	{
//		disputeDetailsService.updateDisputeDetailsByType(disputeType, newDetails);
//	}
//
//	@GetMapping("/dispute/{disputeId}")
//	public ResponseEntity<SmartDisputeDetail> fetchDisputeDetails(@PathVariable Long disputeId) {
//		SmartDisputeDetail findByDisputeId = disputeDetailsService.findById(disputeId);
//		return ResponseEntity.ok(findByDisputeId);
//	}
//
//	@GetMapping("caseDetails/dispute/{caseId}")
//	public ResponseEntity<SmartDisputeDetail> fetchDisputeDetailsByCaseId(@PathVariable Integer caseId) {
//		SmartDisputeDetail findByCaseId = disputeDetailsService.findByCaseId(caseId);
//		return ResponseEntity.ok(findByCaseId);
//	}

  @GetMapping("/caseDetails/needInfo/taskList")
  public ResponseEntity<List<NeedInfoTaskDetailDTO>> fetchTaskListForNeedInfo()
      throws JsonProcessingException {
    List<NeedInfoTaskDetailDTO> needInfoTasks = disputeDetailsService.findNeedInfoTasks();
    return new ResponseEntity<>(needInfoTasks, HttpStatus.OK);
  }
}
