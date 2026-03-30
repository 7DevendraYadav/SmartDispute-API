package com.cg.smartdispute.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.List;

@Entity

@Table(name = "GlobalCustomerDetail")
public class GlobalCustomerDetail {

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
  private Integer acctNo;
  @Column(name = "acct_typ_cde")
  private String acctTypCde;

  @Column(name = "acct_typ_desc")
  private String acctTypDesc;
  @Column(name = "acct_open_dt")
  private Date acctOpenDt;
  @Column(name = "acct_stat")
  private String acctStat;


  @JsonManagedReference
  @OneToMany(mappedBy = "customerDetail", fetch = FetchType.EAGER)
  List<GlobalTransactionDetail> transactions;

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

  public Integer getAcctNo() {
    return acctNo;
  }

  public void setAcctNo(Integer acctNo) {
    this.acctNo = acctNo;
  }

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

  public List<GlobalTransactionDetail> getTransactions() {
    return transactions;
  }

  public void setTransactions(List<GlobalTransactionDetail> transactions) {
    this.transactions = transactions;
  }

  @Override
  public String toString() {
    return "GlobalCustomerDetail [id=" + id + ", cif=" + cif + ", custNm=" + custNm + ", addr="
        + addr + ", acctNo="
        + acctNo + ", acctTypCde=" + acctTypCde + ", acctTypDesc=" + acctTypDesc + ", acctOpenDt="
        + acctOpenDt
        + ", acctStat=" + acctStat + ", transactions=" + transactions + "]";
  }


}
