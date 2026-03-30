package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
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


@Entity
@Table(name = "GlobalTransactionDetail")
public class GlobalTransactionDetail {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;
  @Column(name = "tran_id")
  private Integer tranId;
  @Column(name = "tran_amt")
  private Double tranAmt;
  @Column(name = "tran_dt")
  private LocalDate tranDt;
  @Column(name = "tran_desc")
  private String tranDesc;
  @Column(name = "fraud_ind")
  private String fraudInd;
  @Column(name = "acct_no")
  private Long acctNo;
  @Column(name = "mer_name")
  private String merchantName;
  @Column(name = "mer_category")
  private String merchantCategory;
  @Column(name = "ref_no")
  private Long refNo;
  @Column(name = "comm_source")
  private String communicationSource;
  @Column(name = "last_updated_on")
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


  public String getMerchantDescription() {
    return merchantDescription;
  }

  public void setMerchantDescription(String merchantDescription) {
    this.merchantDescription = merchantDescription;
  }


  @JsonBackReference
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cust_id")
  private GlobalCustomerDetail customerDetail;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Integer getTranId() {
    return tranId;
  }

  public void setTranId(Integer tranId) {
    this.tranId = tranId;
  }

  public Double getTranAmt() {
    return tranAmt;
  }

  public void setTranAmt(Double tranAmt) {
    this.tranAmt = tranAmt;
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

  public GlobalCustomerDetail getCustomerDetail() {
    return customerDetail;
  }

  public void setCustomerDetail(GlobalCustomerDetail customerDetail) {
    this.customerDetail = customerDetail;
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

  public Long getRefNo() {
    return refNo;
  }

  public void setRefNo(Long refNo) {
    this.refNo = refNo;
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

  public String getCommunicationSource() {
    return communicationSource;
  }

  public void setCommunicationSource(String communicationSource) {
    this.communicationSource = communicationSource;
  }


  public Double getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Double disputeAmount) {
    this.disputeAmount = disputeAmount;
  }

  public LocalDate getTranDt() {
    return tranDt;
  }

  public void setTranDt(LocalDate tranDt) {
    this.tranDt = tranDt;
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
    return "GlobalTransactionDetail [id=" + id + ", tranId=" + tranId + ", tranAmt=" + tranAmt
        + ", tranDt="
        + tranDt + ", tranDesc=" + tranDesc + ", fraudInd=" + fraudInd + ", acctNo=" + acctNo
        + ", merchantName=" + merchantName + ", merchantCategory=" + merchantCategory + ", refNo="
        + refNo
        + ", communicationSource=" + communicationSource + ", requestDate=" + requestDate
        + ", authCode="
        + authCode + ", arn=" + arn + ", merchantDescription=" + merchantDescription
        + ", postedDate="
        + postedDate + ", disputeAmount=" + disputeAmount + ", customerDetail=" + customerDetail
        + "]";
  }


}
