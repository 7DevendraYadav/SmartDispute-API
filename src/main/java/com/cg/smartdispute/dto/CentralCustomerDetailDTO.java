package com.cg.smartdispute.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CentralCustomerDetailDTO {

  private Long id;
  private Integer cif;
  private String custNm;
  private String addr;
  private Long acctNo;
  private String prdtTypCde;
  private String prdtTypDesc;
  private Date acctOpenDt;
  private String acctStat;


  List<CentralTransactionDetailDTO> transactions = new ArrayList<>();


  private String owner;
  private boolean fraudIndicator;
  private String fraudType;
  private Long totalRecovered;
  private Long chargeBack;
  private Long postAmount;
  private Long chargedCardHolder;
  private Long writtenOff;
  private Long totalOutStanding;

  private Long disputeAmount;
  private String acctTypCde;
  private String acctTypDesc;
  private Date createdOn;
  private String createdBy;
  private Date lastUpdatedOn;
  private String lastUpdatedBy;

  public String getAcctTypCde() {
    return acctTypCde;
  }

  public void setAcctTypCde(String acctTypCde) {
    this.acctTypCde = acctTypCde;
  }

  public String getAcctTypDesc() {
    return acctTypDesc;
  }

  public void setAcctTypDesc(String acctTypDesc) {
    this.acctTypDesc = acctTypDesc;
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

  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public boolean isFraudIndicator() {
    return fraudIndicator;
  }

  public void setFraudIndicator(boolean fraudIndicator) {
    this.fraudIndicator = fraudIndicator;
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

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Integer getCif() {
    return cif;
  }

  public void setCif(Integer cif) {
    this.cif = cif;
  }

  public String getCustNm() {
    return custNm;
  }

  public void setCustNm(String custNm) {
    this.custNm = custNm;
  }

  public String getAddr() {
    return addr;
  }

  public void setAddr(String addr) {
    this.addr = addr;
  }

  public Long getAcctNo() {
    return acctNo;
  }

  public void setAcctNo(Long acctNo) {
    this.acctNo = acctNo;
  }

  public String getPrdtTypCde() {
    return prdtTypCde;
  }

  public void setPrdtTypCde(String prdtTypCde) {
    this.prdtTypCde = prdtTypCde;
  }

  public String getPrdtTypDesc() {
    return prdtTypDesc;
  }

  public void setPrdtTypDesc(String prdtTypDesc) {
    this.prdtTypDesc = prdtTypDesc;
  }

  public Date getAcctOpenDt() {
    return acctOpenDt;
  }

  public void setAcctOpenDt(Date acctOpenDt) {
    this.acctOpenDt = acctOpenDt;
  }

  public String getAcctStat() {
    return acctStat;
  }

  public void setAcctStat(String acctStat) {
    this.acctStat = acctStat;
  }

  public List<CentralTransactionDetailDTO> getTransactions() {
    return transactions;
  }

  public void setTransactions(List<CentralTransactionDetailDTO> transactions) {
    this.transactions = transactions;
  }

  public Long getDisputeAmount() {
    return disputeAmount;
  }

  public void setDisputeAmount(Long disputeAmount) {
    this.disputeAmount = disputeAmount;
  }


}
