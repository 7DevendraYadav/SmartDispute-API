package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "SmartDisputeDetail")
public class SmartDisputeDetail {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;
  @Column(name = "case_id")
  private Long caseId;
  @Column(name = "is_duplicate")
  private Boolean isDuplicate;
  @Column(name = "duplicate_Id")
  private Long duplicateId;
  @Column(name = "proceed_with_duplicate")
  private String proceedWithDuplicate;
  @Column(name = "owner")
  private String owner;
  @Column(name = "status")
  private String status;
  @Column(name = "created_on")
  private LocalDate createdOn;
  @Column(name = "created_by")
  private String createdBy;
  @Column(name = "last_updated_on")
  private LocalDate lastUpdatedOn;
  @Column(name = "last_updated_By")
  private String lastUpdatedBy;
  @Column(name = "fraud_indicator")
  private Boolean fraudIndicator;
  @Column(name = "fraud_type")
  private String fraudType;
  @Column(name = "total_recoverd")
  private Long totalRecovered;
  @Column(name = "charge_back")
  private Long chargeBack;
  @Column(name = "post_amount")
  private Long postAmount;
  @Column(name = "c_card_holder")
  private Long chargedCardHolder;
  @Column(name = "written_off")
  private Long writtenOff;
  @Column(name = "process_inst_key")
  private Long processInstanceKey;
  @Column(name = "need_order_help")
  private String needOrderDetailsHelp;
  @Column(name = "total_out_stand")
  private Long totalOutStanding;
  @Column(name = "actions")
  private String actions;

  @Column(name = "contact_merchant")
  private String contactMerchant;
  @Column(name = "what_not_received")
  private String whatNotReceived;
  @Column(name = "last_expected_receipt_date")
  private LocalDate lastExpectedReceiptDate;
  @Column(name = "last_expected_receipt_time")
  private LocalDate lastExpectedReceiptTime;
  @Column(name = "dispute_reason")
  private String disputeReason;

  @Column(name = "dispute_category")
  private String disputeCategory;

  @Column(name = "dispute_amount")
  private Long disputeAmount;

  @Column(name = "is_fraud")
  private Boolean isFraud;

  @Column(name = "amount")
  private Double amount;

  @Column(name = "risk_assessment")
  private String riskAssessment;

  @Column(name = "authorization_needed")
  private Boolean authorizationNeeded;

  @Column(name = "is_authorised")
  private Boolean isAuthorised;

  @JsonManagedReference
  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "claim_id")
  private ClaimDetail claimDetail;

  @JsonManagedReference
  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "cust_id")
  private CustomerDetail customerDetail;

  @JsonManagedReference
  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "ques_id")
  private DisputeQuestionnaire disputeQuestionnaire;

  // @JsonManagedReference

  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "qualify_id")
  private DisputeQualify disputeQualify;

  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "process_authorization")
  private ProcessAuthorization processAuthorization;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getCaseId() {
    return caseId;
  }

  public void setCaseId(Long caseId) {
    this.caseId = caseId;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getCreatedBy() {
    return createdBy;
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

  public ClaimDetail getClaimDetail() {
    return claimDetail;
  }

  public void setClaimDetail(ClaimDetail claimDetail) {
    this.claimDetail = claimDetail;
  }

  public CustomerDetail getCustomerDetail() {
    return customerDetail;
  }

  public void setCustomerDetail(CustomerDetail customerDetail) {
    this.customerDetail = customerDetail;
  }

  public Boolean isDuplicate() {
    return isDuplicate;
  }

  public void setDuplicate(Boolean isDuplicate) {
    this.isDuplicate = isDuplicate;
  }

  public DisputeQuestionnaire getDisputeQuestionnaire() {
    return disputeQuestionnaire;
  }

  public void setDisputeQuestionnaire(DisputeQuestionnaire disputeQuestionnaire) {
    this.disputeQuestionnaire = disputeQuestionnaire;
  }

  public String getFraudType() {
    return fraudType;
  }

  public void setFraudType(String fraudType) {
    this.fraudType = fraudType;
  }

  public Long getTotalRecovered() {
    return totalRecovered;
  }

  public void setTotalRecovered(Long totalRecovered) {
    this.totalRecovered = totalRecovered;
  }

  public Long getChargeBack() {
    return chargeBack;
  }

  public void setChargeBack(Long chargeBack) {
    this.chargeBack = chargeBack;
  }

  public Long getPostAmount() {
    return postAmount;
  }

  public void setPostAmount(Long postAmount) {
    this.postAmount = postAmount;
  }

  public Long getChargedCardHolder() {
    return chargedCardHolder;
  }

  public void setChargedCardHolder(Long chargedCardHolder) {
    this.chargedCardHolder = chargedCardHolder;
  }

  public Long getWrittenOff() {
    return writtenOff;
  }

  public void setWrittenOff(Long writtenOff) {
    this.writtenOff = writtenOff;
  }

  public Long getTotalOutStanding() {
    return totalOutStanding;
  }

  public void setTotalOutStanding(Long totalOutStanding) {
    this.totalOutStanding = totalOutStanding;
  }

  public Boolean isFraudIndicator() {
    return fraudIndicator;
  }

  public void setFraudIndicator(Boolean fraudIndicator) {
    this.fraudIndicator = fraudIndicator;
  }

  public Boolean getIsDuplicate() {
    return isDuplicate;
  }

  public void setIsDuplicate(Boolean isDuplicate) {
    this.isDuplicate = isDuplicate;
  }

  public String getProceedWithDuplicate() {
    return proceedWithDuplicate;
  }

  public void setProceedWithDuplicate(String proceedWithDuplicate) {
    this.proceedWithDuplicate = proceedWithDuplicate;
  }

  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public Boolean getFraudIndicator() {
    return fraudIndicator;
  }

  public String getActions() {
    return actions;
  }

  public void setActions(String actions) {
    this.actions = actions;
  }

  public Long getProcessInstanceKey() {
    return processInstanceKey;
  }

  public void setProcessInstanceKey(Long processInstanceKey) {
    this.processInstanceKey = processInstanceKey;
  }

  public String getNeedOrderDetailsHelp() {
    return needOrderDetailsHelp;
  }

  public void setNeedOrderDetailsHelp(String needOrderDetailsHelp) {
    this.needOrderDetailsHelp = needOrderDetailsHelp;
  }

  public Long getDuplicateId() {
    return duplicateId;
  }

  public void setDuplicateId(Long duplicateId) {
    this.duplicateId = duplicateId;
  }

  public String getContactMerchant() {
    return contactMerchant;
  }

  public void setContactMerchant(String contactMerchant) {
    this.contactMerchant = contactMerchant;
  }

  public String getWhatNotReceived() {
    return whatNotReceived;
  }

  public void setWhatNotReceived(String whatNotReceived) {
    this.whatNotReceived = whatNotReceived;
  }

  public String getDisputeReason() {
    return disputeReason;
  }

  public void setDisputeReason(String disputeReason) {
    this.disputeReason = disputeReason;
  }

  public String getDisputeCategory() {
    return disputeCategory;
  }

  public void setDisputeCategory(String disputeCategory) {
    this.disputeCategory = disputeCategory;
  }

  public Long getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Long disputeAmount) {
    this.disputeAmount = disputeAmount;
  }

  public DisputeQualify getDisputeQualify() {
    return disputeQualify;
  }

  public void setDisputeQualify(DisputeQualify disputeQualify) {
    this.disputeQualify = disputeQualify;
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

  public LocalDate getLastExpectedReceiptDate() {
    return lastExpectedReceiptDate;
  }

  public void setLastExpectedReceiptDate(LocalDate lastExpectedReceiptDate) {
    this.lastExpectedReceiptDate = lastExpectedReceiptDate;
  }

  public LocalDate getLastExpectedReceiptTime() {
    return lastExpectedReceiptTime;
  }

  public void setLastExpectedReceiptTime(LocalDate lastExpectedReceiptTime) {
    this.lastExpectedReceiptTime = lastExpectedReceiptTime;
  }

  public Boolean getIsFraud() {
    return isFraud;
  }

  public void setIsFraud(Boolean isFraud) {
    this.isFraud = isFraud;
  }

  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public String getRiskAssessment() {
    return riskAssessment;
  }

  public void setRiskAssessment(String riskAssessment) {
    this.riskAssessment = riskAssessment;
  }

  public Boolean getAuthorizationNeeded() {
    return authorizationNeeded;
  }

  public void setAuthorizationNeeded(Boolean authorizationNeeded) {
    this.authorizationNeeded = authorizationNeeded;
  }

  public Boolean getIsAuthorised() {
    return isAuthorised;
  }

  public void setIsAuthorised(Boolean isAuthorised) {
    this.isAuthorised = isAuthorised;
  }

  public ProcessAuthorization getProcessAuthorization() {
    return processAuthorization;
  }

  public void setProcessAuthorization(ProcessAuthorization processAuthorization) {
    this.processAuthorization = processAuthorization;
  }

  @Override
  public String toString() {
    return "SmartDisputeDetail [id=" + id + ", caseId=" + caseId + ", isDuplicate=" + isDuplicate
        + ", duplicateId="
        + duplicateId + ", proceedWithDuplicate=" + proceedWithDuplicate + ", owner=" + owner
        + ", status="
        + status + ", createdOn=" + createdOn + ", createdBy=" + createdBy + ", lastUpdatedOn="
        + lastUpdatedOn
        + ", lastUpdatedBy=" + lastUpdatedBy + ", fraudIndicator=" + fraudIndicator + ", fraudType="
        + fraudType
        + ", totalRecovered=" + totalRecovered + ", chargeBack=" + chargeBack + ", postAmount="
        + postAmount
        + ", chargedCardHolder=" + chargedCardHolder + ", writtenOff=" + writtenOff
        + ", processInstanceKey="
        + processInstanceKey + ", needOrderDetailsHelp=" + needOrderDetailsHelp
        + ", totalOutStanding="
        + totalOutStanding + ", actions=" + actions + ", contactMerchant=" + contactMerchant
        + ", whatNotReceived=" + whatNotReceived + ", lastExpectedReceiptDate="
        + lastExpectedReceiptDate
        + ", lastExpectedReceiptTime=" + lastExpectedReceiptTime + ", disputeReason="
        + disputeReason
        + ", disputeCategory=" + disputeCategory + ", disputeAmount=" + disputeAmount + ", isFraud="
        + isFraud
        + ", amount=" + amount + ", riskAssessment=" + riskAssessment + ", authorizationNeeded="
        + authorizationNeeded + ", isAuthorised=" + isAuthorised + ", claimDetail=" + claimDetail
        + ", customerDetail=" + customerDetail + ", disputeQuestionnaire=" + disputeQuestionnaire
        + ", disputeQualify=" + disputeQualify + ", processAuthorization=" + processAuthorization
        + "]";
  }

}
