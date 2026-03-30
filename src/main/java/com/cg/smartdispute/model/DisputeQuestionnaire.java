package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
import java.time.LocalTime;

@Entity
@Table(name = "dispute_questionnaire")
public class DisputeQuestionnaire {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Column(name = "dis_category")
  private String disputeCategory;

  @Column(name = "dis_amount")
  private Long disputeAmount;

  @Column(name = "dis_due_reason")
  private String disputeDueReason;

  @Column(name = "pro_type")
  private String productType;

  @Column(name = "description")
  private String description;

  @Column(name = "rec_date")
  private LocalDate receiptDate;

  @Column(name = "rec_time")
  private LocalTime receiptTime;
  @Column(name = "cholder_attempt")
  private String cholderAttempt;

  @JsonBackReference
  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "case_id")
  private SmartDisputeDetail smartDisputeDetail;

  @Column(name = "what_not_received")
  private String whatNotReceived;

  @Column(name = "validation_process_option")
  private String validationProcessingOption;


  public String getValidationProcessingOption() {
    return validationProcessingOption;
  }

  public void setValidationProcessingOption(String validationProcessingOption) {
    this.validationProcessingOption = validationProcessingOption;
  }

  public String getWhatNotReceived() {
    return whatNotReceived;
  }

  public void setWhatNotReceived(String whatNotReceived) {
    this.whatNotReceived = whatNotReceived;
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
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


  public String getDisputeDueReason() {
    return disputeDueReason;
  }

  public void setDisputeDueReason(String disputeDueReason) {
    this.disputeDueReason = disputeDueReason;
  }


  public String getProductType() {
    return productType;
  }

  public void setProductType(String productType) {
    this.productType = productType;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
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

  public SmartDisputeDetail getSmartDisputeDetail() {
    return smartDisputeDetail;
  }

  public void setSmartDisputeDetail(SmartDisputeDetail smartDisputeDetail) {
    this.smartDisputeDetail = smartDisputeDetail;
  }

  public String getCholderAttempt() {
    return cholderAttempt;
  }

  public void setCholderAttempt(String cholderAttempt) {
    this.cholderAttempt = cholderAttempt;
  }


}
