package com.cg.smartdispute.camunda.dto.process;

public class FilterRequest {

  private String processInstanceKey;

  public String getProcessInstanceKey() {
    return processInstanceKey;
  }

  public void setProcessInstanceKey(String processInstanceKey) {
    this.processInstanceKey = processInstanceKey;
  }
}
