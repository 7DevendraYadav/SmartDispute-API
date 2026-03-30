package com.cg.smartdispute.service.impl;

import com.cg.smartdispute.camunda.dto.process.ProcessVariable;
import com.cg.smartdispute.camunda.dto.process.ProcessVariableResponse;
import com.cg.smartdispute.camunda.dto.task.TaskSearchRequest;
import com.cg.smartdispute.camunda.dto.task.TaskSearchResponse;
import com.cg.smartdispute.camunda.services.events.CamundaEventsService;
import com.cg.smartdispute.camunda.services.process.CamundaProcessService;
import com.cg.smartdispute.camunda.services.task.CamundaTaskService;
import com.cg.smartdispute.dto.CentralCustomerDetailDTO;
import com.cg.smartdispute.dto.CentralTransactionDetailDTO;
import com.cg.smartdispute.dto.NeedInfoTaskDetailDTO;
import com.cg.smartdispute.model.CustomerDetail;
import com.cg.smartdispute.model.DisputeQualify;
import com.cg.smartdispute.model.SmartDisputeDetail;
import com.cg.smartdispute.model.TransactionDetail;
import com.cg.smartdispute.repo.CustomerDetailRepo;
import com.cg.smartdispute.repo.DisputeQualifyRepo;
import com.cg.smartdispute.repo.DisputeQuestionnaireRepo;
import com.cg.smartdispute.repo.SmartDisputeDetailRepo;
import com.cg.smartdispute.repo.TransactionDetailRepo;
import com.cg.smartdispute.service.DisputeDetailsService;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DisputeDetailsServiceImpl implements DisputeDetailsService {

  @Autowired
  SmartDisputeDetailRepo smartDisputeDetailRepo;

  @Autowired
  TransactionDetailRepo transactionDetailRepo;

  @Autowired
  CustomerDetailRepo customerDetailRepo;

  @Autowired
  ZeebeClient client;

  @Autowired
  CamundaTaskService camundaTaskService;

  @Autowired
  CamundaEventsService camundaEventsService;

  @Autowired
  CamundaProcessService camundaProcessService;

  @Autowired
  DisputeQualifyRepo disputeQualifyRepo;

  @Autowired
  DisputeQuestionnaireRepo disputeQuesnnaireRepo;

  @Override
  public SmartDisputeDetail saveDisputeDetails(CentralCustomerDetailDTO customerDetailDTO)
      throws Exception {

    if (customerDetailDTO != null) {
      SmartDisputeDetail smartDisputeDetail = new SmartDisputeDetail();
      // smartDisputeDetail.setProcessInstanceKey(pi.getProcessInstanceKey());
      smartDisputeDetail.setStatus("Initiated");
      smartDisputeDetail.setCreatedOn(LocalDate.now());
      smartDisputeDetail.setCreatedBy("Devendra");
      smartDisputeDetail.setLastUpdatedBy("Devendra");
      smartDisputeDetail.setOwner("Demo");
      smartDisputeDetail.setLastUpdatedOn(LocalDate.now());
      smartDisputeDetail.setDuplicate(false);
      // smartDisputeDetail.setOwner(customerDetailDTO.getOwner());

      smartDisputeDetail.setFraudIndicator(customerDetailDTO.isFraudIndicator());
      smartDisputeDetail.setFraudType(customerDetailDTO.getFraudType());
      smartDisputeDetail.setTotalRecovered(customerDetailDTO.getTotalRecovered());
      smartDisputeDetail.setChargeBack(customerDetailDTO.getChargeBack());
      smartDisputeDetail.setPostAmount(customerDetailDTO.getPostAmount());
      smartDisputeDetail.setChargedCardHolder(customerDetailDTO.
          getChargedCardHolder());
      smartDisputeDetail.setWrittenOff(customerDetailDTO.getWrittenOff());
      smartDisputeDetail.setTotalOutStanding(customerDetailDTO.getTotalOutStanding(
      ));
      System.out.println("FraudType in DTO: " + customerDetailDTO.getFraudType());
      System.out.println("TotalRecovered in DTO: " + customerDetailDTO.getTotalRecovered());

      // Customer Info Save
      CustomerDetail customerDetail = new CustomerDetail();
      customerDetail.setAcctNo(customerDetailDTO.getAcctNo());
      customerDetail.setCif(customerDetailDTO.getCif());
      customerDetail.setAddr(customerDetailDTO.getAddr());
      customerDetail.setPrdtTypCde(customerDetailDTO.getPrdtTypCde());
      customerDetail.setPrdtTypDesc(customerDetailDTO.getPrdtTypDesc());
      customerDetail.setAcctStat(customerDetailDTO.getAcctStat());
      customerDetailRepo.saveAndFlush(customerDetail);
      List<TransactionDetail> transactionDetails = new ArrayList<>();

      if (customerDetailDTO.getTransactions().size() > 0) {
        for (CentralTransactionDetailDTO transactionDetailDTO : customerDetailDTO.getTransactions()) {
          System.out.println(transactionDetailDTO.isSelected());
          boolean duplicate = transactionDetailRepo.existsByTranId(
              transactionDetailDTO.getTranId());
          //boolean duplicate = transactionDetailRepo.findByacctNoAndTranId(transactionDetailDTO.getAcctNo(), transactionDetailDTO.getTranId());
          // if (transactionDetailDTO.isSelected()) {
          if (duplicate) {
            SmartDisputeDetail duplicateDetail = smartDisputeDetailRepo
                .findFirstByCustomerDetail_Transactions_TranIdOrderByCreatedOnDesc(
                    transactionDetailDTO.getTranId());
            smartDisputeDetail.setDuplicate(true);
            smartDisputeDetail.setDuplicateId(duplicateDetail.getId());
            smartDisputeDetailRepo.saveAndFlush(smartDisputeDetail);
          }
          System.out.println(transactionDetailDTO.isSelected());
          if (transactionDetailDTO.isSelected()) {
            TransactionDetail transactionDetail = new TransactionDetail();
            transactionDetail.setAcctNo(transactionDetailDTO.getAcctNo());
            transactionDetail.setTranId(transactionDetailDTO.getTranId());
            transactionDetail.setFraudInd(transactionDetailDTO.getFraudInd());
            transactionDetail.setTranDesc(transactionDetailDTO.getTranDesc());
            transactionDetail.setTranAmt(transactionDetailDTO.getTranAmt());
            transactionDetail.setCreatedOn(LocalDate.now());
            transactionDetail.setCreatedBy("Devendra");
            transactionDetail.setLastUpdatedBy("Devendra");
            transactionDetail.setLastUpdatedOn(LocalDate.now());
            transactionDetail.setCustomerDetail(customerDetail);
            transactionDetail.setMerchantCategory(transactionDetailDTO.getMerchantCategory());
            transactionDetail.setArn(transactionDetailDTO.getArn());
            transactionDetail.setMerchantName(transactionDetailDTO.getMerchantName());
            transactionDetail.setCommunicationSource(transactionDetailDTO.getCommunicationSource());
            transactionDetail.setAuthCode(transactionDetailDTO.getAuthCode());
            transactionDetail.setRequestDate(transactionDetailDTO.getRequestDate());
            transactionDetail.setMerchantDescription(transactionDetailDTO.getMerchantDescription());
            transactionDetail.setPostedDate(transactionDetailDTO.getPostedDate());
            transactionDetail.setRefNo(transactionDetailDTO.getRefNo());
            transactionDetail.setTranDt(transactionDetailDTO.getTranDt());
            //transactionDetail.setDisputeAmount(transactionDetailDTO.getDisputeAmount());
            transactionDetail.setDisputeAmount(transactionDetailDTO.getDisputeAmount());
            System.out.println("Setting postAmount: " + transactionDetailDTO.getDisputeAmount());
            transactionDetails.add(transactionDetail);
            transactionDetailRepo.save(transactionDetail);

          }
        }
      }
      customerDetail.setTransactions(transactionDetails);
      customerDetailRepo.save(customerDetail);

      smartDisputeDetail.setCustomerDetail(customerDetail);

      smartDisputeDetail.setCaseId(customerDetail.getId());
      smartDisputeDetailRepo.saveAndFlush(smartDisputeDetail);
      ProcessInstanceEvent startProcessByProcessId = camundaProcessService
          .startProcessByProcessId("Smart_Disputes", smartDisputeDetail);
      System.out.println("processInstanceId:" + startProcessByProcessId.getProcessInstanceKey());
      smartDisputeDetail.setProcessInstanceKey(startProcessByProcessId.getProcessInstanceKey());
      smartDisputeDetailRepo.saveAndFlush(smartDisputeDetail);

      return smartDisputeDetail;
    }
    return null;
  }

  @Override
  public SmartDisputeDetail fetchDisputeDetails(Long disputeId) {
    SmartDisputeDetail smartDisputeDetail = smartDisputeDetailRepo.findById(disputeId).orElse(null);
    Optional<DisputeQualify> disputeQualify = disputeQualifyRepo.findById(disputeId);
    disputeQualify.ifPresent(qualify -> BeanUtils.copyProperties(qualify, smartDisputeDetail));
    return smartDisputeDetail;
  }

  @Override
  public SmartDisputeDetail updateCaseDetails(String actions,
      SmartDisputeDetail smartDisputeDetail) {

    SmartDisputeDetail existingDetail = smartDisputeDetailRepo.findById(smartDisputeDetail.getId())
        .orElseThrow(
            () -> new RuntimeException(
                "SmartDisputeDetail not found with id: " + smartDisputeDetail.getId()));

    if ("duplicate".equals(actions)) {
      if ("Y".equals(smartDisputeDetail.getProceedWithDuplicate())) {
        existingDetail.setProceedWithDuplicate(smartDisputeDetail.getProceedWithDuplicate());
        existingDetail.setStatus(actions);
        smartDisputeDetailRepo.saveAndFlush(existingDetail);
        camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
            "Activity_0f6pmx7", existingDetail);

      } else if ("N".equals(smartDisputeDetail.getProceedWithDuplicate())) {
        existingDetail.setProceedWithDuplicate(smartDisputeDetail.getProceedWithDuplicate());
        existingDetail.setStatus("completed");
        smartDisputeDetailRepo.saveAndFlush(existingDetail);
        camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
            "Activity_0f6pmx7", existingDetail);

      }

    }
    if ("claim".equals(actions)) {
      existingDetail.setStatus(actions);
      existingDetail.setDisputeQualify(
          disputeQualifyRepo.saveAndFlush(smartDisputeDetail.getDisputeQualify()));
      System.out.println("Claim calling");
      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_01cl6oh",
          existingDetail);
    }
    if ("transactions".equals(actions)) {
      existingDetail.setNeedOrderDetailsHelp(smartDisputeDetail.getNeedOrderDetailsHelp());
      existingDetail.setStatus(actions);
      smartDisputeDetailRepo.saveAndFlush(existingDetail);
      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_0wd9fty",
          existingDetail);
    }

    if ("validation".equals(actions)) {

      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_1kgan7d",
          existingDetail);
      existingDetail.setStatus("completed");
      existingDetail.setDisputeQuestionnaire(
          disputeQuesnnaireRepo.saveAndFlush(smartDisputeDetail.getDisputeQuestionnaire()));
    }

    if ("questionnaire".equals(actions)) {

      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_1eiwrzm",
          existingDetail);
      existingDetail.setStatus(actions);
      existingDetail.setDisputeQuestionnaire(
          disputeQuesnnaireRepo.saveAndFlush(smartDisputeDetail.getDisputeQuestionnaire()));
    }

    if ("authorize".equals(actions)) {
      existingDetail.setStatus(actions);
      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_1o4yoth",
          existingDetail);
    }

    //existingDetail.setStatus(smartDisputeDetail.getStatus());
    return smartDisputeDetailRepo.saveAndFlush(existingDetail);
  }

  @Override
  public List<SmartDisputeDetail> findAll() {

    return smartDisputeDetailRepo.findAll();
  }

  @Override
  public void customerInfo(Long caseId, String actions, SmartDisputeDetail smartDisputeDetail) {
    SmartDisputeDetail existingDetail = smartDisputeDetailRepo.findById(caseId)
        .orElseThrow(
            () -> new RuntimeException(
                "SmartDisputeDetail not found with id: " + caseId));
    if ("post-info".equals(actions)) {
      existingDetail.setNeedOrderDetailsHelp(smartDisputeDetail.getNeedOrderDetailsHelp());
      existingDetail.setStatus(actions);
      camundaTaskService.completeActiveTask(existingDetail.getProcessInstanceKey().toString(),
          "Activity_0nkazu9",
          existingDetail);
    }
    smartDisputeDetailRepo.saveAndFlush(existingDetail);
  }

  @Override
  public List<NeedInfoTaskDetailDTO> findNeedInfoTasks() throws JsonProcessingException {
    TaskSearchRequest searchRequest = new TaskSearchRequest();
    searchRequest.setState("CREATED");
   searchRequest.setTaskDefinitionId("Activity_0nkazu9");//Customer Info user task ID
    List<TaskSearchResponse> taskSearchResponses = camundaTaskService.fetchTaskList(searchRequest);
    List<NeedInfoTaskDetailDTO> needInfoTaskDetailList = new ArrayList<>();

    for (TaskSearchResponse taskSearchResponse : taskSearchResponses) {
      NeedInfoTaskDetailDTO needInfoTaskDetailDTO = new NeedInfoTaskDetailDTO();
      needInfoTaskDetailDTO.setProcessInstanceId(taskSearchResponse.getProcessInstanceKey());
      needInfoTaskDetailDTO.setPendingUserTask(taskSearchResponse.getName());
      ProcessVariableResponse processVariableResponse = camundaProcessService.fetchVariablesByProcessId(
          taskSearchResponse.getProcessInstanceKey());

      for (ProcessVariable processVariable : processVariableResponse.getProcessVariable()) {

        if ("caseId".equalsIgnoreCase(processVariable.getName()) || "ID".equalsIgnoreCase(
            processVariable.getName())) {
          needInfoTaskDetailDTO.setCaseId(
              Long.valueOf(processVariable.getValue().replace("\"", "")));
        }

        if ("customerDetail".equalsIgnoreCase(processVariable.getName())) {
          ObjectMapper mapper = new ObjectMapper();
          mapper.registerModule(new JavaTimeModule());
          mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
          CustomerDetail customerDetail = mapper.readValue(processVariable.getValue(),
              CustomerDetail.class);
          needInfoTaskDetailDTO.setTransactionReferenceNumber(
              String.valueOf(customerDetail.getTransactions().get(0).getRefNo()));
        }
      }

      needInfoTaskDetailList.add(needInfoTaskDetailDTO);
    }
    return needInfoTaskDetailList;
  }

}