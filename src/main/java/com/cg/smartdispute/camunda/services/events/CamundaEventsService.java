package com.cg.smartdispute.camunda.services.events;

public interface CamundaEventsService {

  public String messageSend(String correlationKey, String messageName, String variableName,
      Object variableValue);
}
