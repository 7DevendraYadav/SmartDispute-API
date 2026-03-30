package com.cg.smartdispute.camunda.services.events.impl;

import com.cg.smartdispute.camunda.services.events.CamundaEventsService;
import io.camunda.zeebe.client.ZeebeClient;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Slf4j
@Component
public class CamundaEventsServiceImpl implements CamundaEventsService {

  @Autowired
  ZeebeClient zeebeClient;

  @Override
  public String messageSend(String correlationKey, String messageName, String variableName,
      Object variableValue) {
    Map<String, Object> variables = new HashMap<>();
    if (!StringUtils.isEmpty(variableName)) {
      variables.put(variableName, variableValue);
    }
    zeebeClient.newPublishMessageCommand()
        .messageName(messageName)
        .correlationKey(correlationKey)
        .variables(variables)
        .send().join();
    return "OK";
  }
}
