package com.cg.smartdispute.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "dispute_qualify")
public class DisputeQualify {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Column(name = "dis_reason")
  private String disputeDueReason;

  @Column(name = "cholder_attempt")
  private String cholderAttempt;

  @Column(name = "dis_not_recived")
  private String disputeNotReceived;

  @Column(name = "rec_date")
  private LocalDate receiptDate;

  @Column(name = "rec_time")
  private LocalTime receiptTime;

  @Column(name = "description")
  private String description;

  @Column(name = "contact_merchant")
  private String contactMerchant;
  @Column(name = "what_not_received")
  private String whatNotReceived;
  @Column(name = "is_fraud")
  private Boolean isFraud;


  @Column(name = "amount")
  private Double amount;

  @Column(name = "risk_assessment")
  private String riskAssessment;


  @Column(name = "authorization_needed") // Add this field
  private Boolean authorizationNeeded;











  /*
   * @Lob
   *
   * @Column(name="supp_doc", columnDefinition="BYTEA") private byte[]
   * supportedDocuments;
   */


  public Boolean getAuthorizationNeeded() {
    return authorizationNeeded;
  }

  public void setAuthorizationNeeded(Boolean authorizationNeeded) {
    this.authorizationNeeded = authorizationNeeded;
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

  public Boolean getIsFraud() {
    return isFraud;
  }

  public void setIsFraud(Boolean isFraud) {
    this.isFraud = isFraud;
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

  public String getContactMerchant() {
    return contactMerchant;
  }


  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public String getDisputeDueReason() {
    return disputeDueReason;
  }

  public void setDisputeDueReason(String disputeDueReason) {
    this.disputeDueReason = disputeDueReason;
  }

  public String getCholderAttempt() {
    return cholderAttempt;
  }

  public void setCholderAttempt(String cholderAttempt) {
    this.cholderAttempt = cholderAttempt;
  }

  public String getDisputeNotReceived() {
    return disputeNotReceived;
  }

  public void setDisputeNotReceived(String disputeNotReceived) {
    this.disputeNotReceived = disputeNotReceived;
  }

  public LocalDate getReceiptDate() {
    return receiptDate;
  }

  public void setReceiptDate(LocalDate receiptDate) {
    this.receiptDate = receiptDate;
  }

  public LocalTime getReceiptTime() {
    return receiptTime;
  }

  public void setReceiptTime(LocalTime receiptTime) {
    this.receiptTime = receiptTime;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  @Override
  public String toString() {
    return "DisputeQualify [id=" + id + ", disputeDueReason=" + disputeDueReason
        + ", cholderAttempt="
        + cholderAttempt + ", disputeNotReceived=" + disputeNotReceived + ", receiptDate="
        + receiptDate
        + ", receiptTime=" + receiptTime + ", description=" + description + ", contactMerchant="
        + contactMerchant + ", whatNotReceived=" + whatNotReceived + ", isFraud=" + isFraud
        + ", amount="
        + amount + ", riskAssessment=" + riskAssessment + ", authorizationNeeded="
        + authorizationNeeded + "]";
  }

  /*
   * public byte[] getSupportedDocuments() { return supportedDocuments; }
   *
   * public void setSupportedDocuments(byte[] supportedDocuments) {
   * this.supportedDocuments = supportedDocuments; }
   */


}
