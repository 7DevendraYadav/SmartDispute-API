package com.cg.smartdispute.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.sql.Time;
import java.time.LocalDate;
import java.util.Date;


public class CentralTransactionDetailDTO {

  private Long id;
  private Long tranId;
  private Double tranAmt;
  private LocalDate tranDt;
  private Time tranTime;
  private String tranDesc;
  private String fraudInd;
  private Long acctNo;
  private Date createdOn;
  private String createdBy;
  private Date lastUpdatedOn;
  private String lastUpdatedBy;
  private Long refNo;
  private String merchantName;
  private String merchantCategory;
  private String communicationSource;
  private LocalDate requestDate;
  private Long authCode;
  private Long arn;
  private String merchantDescription;
  private LocalDate postedDate;
  private Double disputeAmount;
  @JsonProperty("isSelected")
  private boolean isSelected;

  public boolean isSelected() {
    return isSelected;
  }

  public void setSelected(boolean selected) {
    isSelected = selected;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getTranId() {
    return tranId;
  }

  public void setTranId(Long tranId) {
    this.tranId = tranId;
  }

  public Double getTranAmt() {
    return tranAmt;
  }

  public void setTranAmt(Double tranAmt) {
    this.tranAmt = tranAmt;
  }

  public LocalDate getTranDt() {
    return tranDt;
  }

  public void setTranDt(LocalDate tranDt) {
    this.tranDt = tranDt;
  }

  public Time getTranTime() {
    return tranTime;
  }

  public void setTranTime(Time tranTime) {
    this.tranTime = tranTime;
  }

  public String getTranDesc() {
    return tranDesc;
  }

  public void setTranDesc(String tranDesc) {
    this.tranDesc = tranDesc;
  }

  public String getFraudInd() {
    return fraudInd;
  }

  public void setFraudInd(String fraudInd) {
    this.fraudInd = fraudInd;
  }

  public Long getAcctNo() {
    return acctNo;
  }

  public void setAcctNo(Long acctNo) {
    this.acctNo = acctNo;
  }

  public Date getCreatedOn() {
    return createdOn;
  }

  public void setCreatedOn(Date createdOn) {
    this.createdOn = createdOn;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public Date getLastUpdatedOn() {
    return lastUpdatedOn;
  }

  public void setLastUpdatedOn(Date lastUpdatedOn) {
    this.lastUpdatedOn = lastUpdatedOn;
  }

  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy;
  }

  public Long getRefNo() {
    return refNo;
  }

  public void setRefNo(Long refNo) {
    this.refNo = refNo;
  }

  public String getMerchantName() {
    return merchantName;
  }

  public void setMerchantName(String merchantName) {
    this.merchantName = merchantName;
  }

  public String getMerchantCategory() {
    return merchantCategory;
  }

  public void setMerchantCategory(String merchantCategory) {
    this.merchantCategory = merchantCategory;
  }

  public String getCommunicationSource() {
    return communicationSource;
  }

  public void setCommunicationSource(String communicationSource) {
    this.communicationSource = communicationSource;
  }

  public LocalDate getRequestDate() {
    return requestDate;
  }

  public void setRequestDate(LocalDate requestDate) {
    this.requestDate = requestDate;
  }

  public Long getAuthCode() {
    return authCode;
  }

  public void setAuthCode(Long authCode) {
    this.authCode = authCode;
  }

  public Long getArn() {
    return arn;
  }

  public void setArn(Long arn) {
    this.arn = arn;
  }

  public String getMerchantDescription() {
    return merchantDescription;
  }

  public void setMerchantDescription(String merchantDescription) {
    this.merchantDescription = merchantDescription;
  }

  public LocalDate getPostedDate() {
    return postedDate;
  }

  public void setPostedDate(LocalDate postedDate) {
    this.postedDate = postedDate;
  }

  public Double getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Double disputeAmount) {
    this.disputeAmount = disputeAmount;
  }


}
