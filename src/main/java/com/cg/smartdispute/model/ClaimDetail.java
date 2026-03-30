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
import java.util.Date;


@Entity
@Table(name = "Claim")
public class ClaimDetail {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;
  @Column(name = "dispute_Status")
  private String disputeStatus;
  @Column(name = "created_on")
  private Date createdOn;
  @Column(name = "created_by")
  private String createdBy;
  @Column(name = "last_updated_on")
  private Date lastUpdatedOn;
  @Column(name = "last_updated_By")
  private String lastUpdatedBy;

  @JsonBackReference
  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "case_id")
  private SmartDisputeDetail smartDisputeDetail;
}
