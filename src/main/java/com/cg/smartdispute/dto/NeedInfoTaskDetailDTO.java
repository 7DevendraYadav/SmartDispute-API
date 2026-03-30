package com.cg.smartdispute.dto;

public class NeedInfoTaskDetailDTO {

  private String processInstanceId;
  private String transactionReferenceNumber;
  private String pendingUserTask;
  private Long caseId;

  public String getPendingUserTask() {
    return pendingUserTask;
  }

  public void setPendingUserTask(String pendingUserTask) {
    this.pendingUserTask = pendingUserTask;
  }

  public String getProcessInstanceId() {
    return processInstanceId;
  }

  public void setProcessInstanceId(String processInstanceId) {
    this.processInstanceId = processInstanceId;
  }

  public String getTransactionReferenceNumber() {
    return transactionReferenceNumber;
  }

  public void setTransactionReferenceNumber(String transactionReferenceNumber) {
    this.transactionReferenceNumber = transactionReferenceNumber;
  }

  public Long getCaseId() {
    return caseId;
  }

  public void setCaseId(Long caseId) {
    this.caseId = caseId;
  }
}
