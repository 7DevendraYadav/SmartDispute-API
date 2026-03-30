package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name = "Transaction")
public class TransactionDetail {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;
  @Column(name = "tran_id")
  private Long tranId;
  @Column(name = "tran_amt")
  private Double tranAmt;
  @Column(name = "tran_dt")
  private LocalDate tranDt;
  @Column(name = "tran_time")
  private LocalTime tranTime;
  @Column(name = "tran_desc")
  private String tranDesc;
  @Column(name = "fraud_ind")
  private String fraudInd;
  @Column(name = "acct_no")
  private Long acctNo;
  @Column(name = "created_on")
  private LocalDate createdOn;
  @Column(name = "created_by")
  private String createdBy;
  @Column(name = "last_updated_on")
  private LocalDate lastUpdatedOn;
  @Column(name = "last_updated_By")
  private String lastUpdatedBy;
  @Column(name = "ref_no")
  private Long refNo;
  @Column(name = "mer_name")
  private String merchantName;
  @Column(name = "mer_category")
  private String merchantCategory;
  @Column(name = "comm_source")
  private String communicationSource;
  @Column(name = "request_date")
  private LocalDate requestDate;
  @Column(name = "auth_code")
  private Long authCode;
  @Column(name = "arn")
  private Long arn;

  @Column(name = "mer_description")
  private String merchantDescription;

  @Column(name = "posted_date")
  private LocalDate postedDate;

  @Column(name = "post_amount")
  private Double disputeAmount;


  public LocalTime getTranTime() {
    return tranTime;
  }

  public void setTranTime(LocalTime tranTime) {
    this.tranTime = tranTime;
  }

  public Double getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Double disputeAmount) {
    this.disputeAmount = disputeAmount;
  }

  public String getMerchantDescription() {
    return merchantDescription;
  }

  public void setMerchantDescription(String merchantDescription) {
    this.merchantDescription = merchantDescription;
  }


  @JsonBackReference
  @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "cust_id")
  private CustomerDetail customerDetail;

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


  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }


  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy;
  }

  public CustomerDetail getCustomerDetail() {
    return customerDetail;
  }

  public void setCustomerDetail(CustomerDetail customerDetail) {
    this.customerDetail = customerDetail;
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

  public LocalDate getTranDt() {
    return tranDt;
  }

  public void setTranDt(LocalDate tranDt) {
    this.tranDt = tranDt;
  }

  public LocalDate getCreatedOn() {
    return createdOn;
  }

  public void setCreatedOn(LocalDate createdOn) {
    this.createdOn = createdOn;
  }

  public LocalDate getLastUpdatedOn() {
    return lastUpdatedOn;
  }

  public void setLastUpdatedOn(LocalDate lastUpdatedOn) {
    this.lastUpdatedOn = lastUpdatedOn;
  }

  public String getTranDesc() {
    return tranDesc;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public LocalDate getRequestDate() {
    return requestDate;
  }

  public void setRequestDate(LocalDate requestDate) {
    this.requestDate = requestDate;
  }

  public LocalDate getPostedDate() {
    return postedDate;
  }

  public void setPostedDate(LocalDate postedDate) {
    this.postedDate = postedDate;
  }

  @Override
  public String toString() {
    return "TransactionDetail [id=" + id + ", tranId=" + tranId + ", tranAmt=" + tranAmt
        + ", tranDt=" + tranDt
        + ", tranTime=" + tranTime + ", tranDesc=" + tranDesc + ", fraudInd=" + fraudInd
        + ", acctNo=" + acctNo
        + ", createdOn=" + createdOn + ", createdBy=" + createdBy + ", lastUpdatedOn="
        + lastUpdatedOn
        + ", lastUpdatedBy=" + lastUpdatedBy + ", refNo=" + refNo + ", merchantName=" + merchantName
        + ", merchantCategory=" + merchantCategory + ", communicationSource=" + communicationSource
        + ", requestDate=" + requestDate + ", authCode=" + authCode + ", arn=" + arn
        + ", merchantDescription="
        + merchantDescription + ", postedDate=" + postedDate + ", disputeAmount=" + disputeAmount
        + ", customerDetail=" + customerDetail + "]";
  }


}
