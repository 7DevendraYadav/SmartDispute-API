package com.cg.smartdispute.camunda.dto.process;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProcessVariableResponse {


  @JsonProperty("items")
  private List<ProcessVariable> processVariable;
  private List<Long> sortValues;
  private Integer total;

  public List<ProcessVariable> getProcessVariable() {
    return processVariable;
  }

  public void setProcessVariable(
      List<ProcessVariable> processVariable) {
    this.processVariable = processVariable;
  }

  public List<Long> getSortValues() {
    return sortValues;
  }

  public void setSortValues(List<Long> sortValues) {
    this.sortValues = sortValues;
  }

  public Integer getTotal() {
    return total;
  }

  public void setTotal(Integer total) {
    this.total = total;
  }
}
