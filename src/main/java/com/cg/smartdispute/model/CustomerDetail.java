package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "CustomerDetail")
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerDetail {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;
  @Column(name = "cif")
  private Integer cif;
  @Column(name = "cust_nm")
  private String custNm;
  @Column(name = "addr")
  private String addr;
  @Column(name = "acct_no")
  private Long acctNo;
  @Column(name = "acct_typ_cde")
  private String acctTypCde;
  @Column(name = "acct_typ_desc")
  private String acctTypDesc;
  @Column(name = "acct_open_dt")
  private Date acctOpenDt;
  @Column(name = "acct_stat")
  private String acctStat;
  @Column(name = "created_on")
  private Date createdOn;
  @Column(name = "created_by")
  private String createdBy;
  @Column(name = "last_updated_on")
  private Date lastUpdatedOn;
  @Column(name = "last_updated_By")
  private String lastUpdatedBy;

  @JsonBackReference
  @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "case_id")
  private SmartDisputeDetail smartDisputeDetail;

  @JsonManagedReference
  @OneToMany(mappedBy = "customerDetail", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  List<TransactionDetail> transactions;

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
    return acctTypCde;
  }

  public void setPrdtTypCde(String acctTypCde) {
    this.acctTypCde = acctTypCde;
  }

  public String getPrdtTypDesc() {
    return acctTypDesc;
  }

  public void setPrdtTypDesc(String acctTypDesc) {
    this.acctTypDesc = acctTypDesc;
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

  public SmartDisputeDetail getSmartDisputeDetail() {
    return smartDisputeDetail;
  }

  public void setSmartDisputeDetail(SmartDisputeDetail smartDisputeDetail) {
    this.smartDisputeDetail = smartDisputeDetail;
  }

  public List<TransactionDetail> getTransactions() {
    return transactions;
  }

  public void setTransactions(List<TransactionDetail> transactions) {
    this.transactions = transactions;
  }


}
