package com.cg.smartdispute.camunda.services.process.impl;

import com.cg.smartdispute.camunda.dto.process.FilterRequest;
import com.cg.smartdispute.camunda.dto.process.ProcessVariableRequest;
import com.cg.smartdispute.camunda.dto.process.ProcessVariableResponse;
import com.cg.smartdispute.camunda.services.process.CamundaProcessService;
import com.cg.smartdispute.camunda.util.CamundaAuthUtils;
import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class CamundaProcessServiceImpl implements CamundaProcessService {

  @Autowired
  ZeebeClient zeebeClient;

  @Autowired
  CamundaAuthUtils camundaAuthUtils;
  @Autowired
  RestTemplate restTemplate;

  @Value("${operate.service.base.url}")
  private String operateServiceBaseUrl;


  public CamundaProcessServiceImpl() {
  }

  public ProcessInstanceEvent startProcessByProcessId(String processId,
      Map<String, Object> variableMap) throws Exception {
    if (null == processId) {
      throw new Exception("Process Id Can not be null");
    } else {
      ProcessInstanceEvent instanceEvent = this.zeebeClient.newCreateInstanceCommand()
          .bpmnProcessId(processId).latestVersion().variables(variableMap).send().join();
      return instanceEvent;
    }
  }

  public ProcessInstanceEvent startProcessByProcessId(String processId, Object variableObj)
      throws Exception {
    if (null == processId) {
      throw new Exception("Process Id Can not be null");
    } else {
      ProcessInstanceEvent instanceEvent = this.zeebeClient.newCreateInstanceCommand()
          .bpmnProcessId(processId).latestVersion().variables(variableObj).send().join();
      return instanceEvent;
    }
  }

  @Override
  public ProcessVariableResponse fetchVariablesByProcessId(String processId) {
    HttpHeaders headers = this.camundaAuthUtils.getSaaSAuthToken("operate");
    ProcessVariableRequest searchRequest = new ProcessVariableRequest();
    FilterRequest filterRequest = new FilterRequest();
    filterRequest.setProcessInstanceKey(processId);
    searchRequest.setFilter(filterRequest);

    HttpEntity<ProcessVariableRequest> entity = new HttpEntity(searchRequest, headers);

    ProcessVariableResponse responseList = this.restTemplate.postForObject(
        this.operateServiceBaseUrl + "v1/variables/search", entity, ProcessVariableResponse.class);

    return responseList;
  }
}
