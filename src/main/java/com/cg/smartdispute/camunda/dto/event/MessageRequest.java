package com.cg.smartdispute.camunda.dto.event;

import lombok.Data;

@Data
public class MessageRequest {

  private String correlationKey;
  private String messageName;
  private String variableName;
  private Object variableValue;

  public String getCorrelationKey() {
    return correlationKey;
  }

  public void setCorrelationKey(String correlationKey) {
    this.correlationKey = correlationKey;
  }

  public String getMessageName() {
    return messageName;
  }

  public void setMessageName(String messageName) {
    this.messageName = messageName;
  }

  public String getVariableName() {
    return variableName;
  }

  public void setVariableName(String variableName) {
    this.variableName = variableName;
  }

  public Object getVariableValue() {
    return variableValue;
  }

  public void setVariableValue(Object variableValue) {
    this.variableValue = variableValue;
  }

}
