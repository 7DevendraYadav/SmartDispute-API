package com.cg.smartdispute.service;

import com.cg.smartdispute.dto.CentralCustomerDetailDTO;
import com.cg.smartdispute.dto.NeedInfoTaskDetailDTO;
import com.cg.smartdispute.model.SmartDisputeDetail;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.List;

public interface DisputeDetailsService {

//	SmartDisputeDetail findById(Long disputeId);
//	List<SmartDisputeDetail>  findAll();

  SmartDisputeDetail saveDisputeDetails(CentralCustomerDetailDTO customerDetail) throws Exception;

  SmartDisputeDetail fetchDisputeDetails(Long disputeId);
//	SmartDisputeDetail findByDisputeId(Long disputeId);
//	public SmartDisputeDetail findByCaseId(Integer caseId);
//	void updateDisputeDetailsByReason(String disputeReason, SmartDisputeDetail newDetails);
//	void updateDisputeDetailsByType(String disputeType, SmartDisputeDetail newDetails);

  SmartDisputeDetail updateCaseDetails(String actions, SmartDisputeDetail smartDisputeDetail);

  List<SmartDisputeDetail> findAll();

  void customerInfo(Long caseId, String actions, SmartDisputeDetail smartDisputeDetail);

  List<NeedInfoTaskDetailDTO> findNeedInfoTasks() throws JsonProcessingException;
}
