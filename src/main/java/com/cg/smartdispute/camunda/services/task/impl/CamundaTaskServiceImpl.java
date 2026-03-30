package com.cg.smartdispute.camunda.services.task.impl;

import com.cg.smartdispute.camunda.dto.task.TaskSearchRequest;
import com.cg.smartdispute.camunda.dto.task.TaskSearchResponse;
import com.cg.smartdispute.camunda.services.task.CamundaTaskService;
import com.cg.smartdispute.camunda.util.CamundaAuthUtils;
import com.cg.smartdispute.model.SmartDisputeDetail;
import com.google.gson.Gson;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
public class CamundaTaskServiceImpl implements CamundaTaskService {

  @Autowired
  CamundaAuthUtils camundaAuthUtils;
  @Autowired
  RestTemplate restTemplate;
  @Value("${task.service.base.url}")
  private String taskServiceBaseUrl;

  public List<TaskSearchResponse> fetchTaskList(TaskSearchRequest searchRequest) {
    HttpHeaders headers = this.camundaAuthUtils.getSaaSAuthToken("tasklist");
    HttpEntity<TaskSearchRequest> entity = new HttpEntity(searchRequest, headers);
    TaskSearchResponse[] responseList = this.restTemplate.postForObject(
        this.taskServiceBaseUrl + "v1/tasks/search", entity, TaskSearchResponse[].class,
        new Object[0]);
    return Arrays.asList(responseList);
  }

  public List<TaskSearchResponse> getTasksByAssignee(String assignee) {
    TaskSearchRequest searchRequest = new TaskSearchRequest();
    searchRequest.setAssignee(assignee);
    return fetchTaskList(searchRequest);
  }

  public List<TaskSearchResponse> getActiveTaskForCurrentProcess(String processInstanceKey,
      String taskDefinitionId) {
    TaskSearchRequest searchRequest = new TaskSearchRequest();
    searchRequest.setProcessInstanceKey(processInstanceKey);
    searchRequest.setTaskDefinitionId(taskDefinitionId);
    System.out.println(searchRequest);
    String str = (new Gson()).toJson(searchRequest);
    System.out.println(str);
    return fetchTaskList(searchRequest);
  }

//  private Map<String, Object> getTaskCompleteRequestBody(SmartDisputeDetail variables) {
//    Map<String, Object> requestBody = new HashMap<>();
//    List<Map<?, ?>> variableList = new ArrayList<>();
//    Map<String, Object> variableMap = new HashMap<>();
//    if ("N".equals(variables.getProceedWithDuplicate())) {
//      variableMap.put("name", "proceedWithDuplicate");
//      variableMap.put("value", "\"" + "N" + "\"");
//      variableList.add(variableMap);
//    }
//    if ("Y".equals(variables.getProceedWithDuplicate())) {
//      variableMap.put("name", "proceedWithDuplicate");
//      variableMap.put("value", "\"" + "Y" + "\"");
//      variableList.add(variableMap);
//    }
//
//    System.out.println(variables.getDisputeQualify().getIsFraud());
//    boolean flag = false;
//    if (variables.getDisputeQualify().getIsFraud() != null && variables.getDisputeQualify()
//        .getIsFraud()) {
//      flag = true;
//    }
//
//    System.out.println(flag);
//    variableMap = new HashMap<>();
//    variableMap.put("name", "isFraud");
//    variableMap.put("value", flag);
//    variableList.add(variableMap);
//
//    boolean isAuthorisationNeeded = false;
//    if (variables.getDisputeQualify().getAuthorizationNeeded() != null
//        && variables.getDisputeQualify().getAuthorizationNeeded()) {
//      isAuthorisationNeeded = true;
//    }
//    variableMap = new HashMap<>();
//    variableMap.put("name", "isAuthorisationNeeded");
//    variableMap.put("value", isAuthorisationNeeded);
//    // variableMap.put("value","\""+"Y"+"\"");
//    variableList.add(variableMap);
//
//    if (variables.getProcessAuthorization() != null) {
//      variableMap = new HashMap<>();
//      variableMap.put("name", "authoisationAction");
//      variableMap.put("value", variables.getProcessAuthorization());
//      variableList.add(variableMap);
//    }
//
//    boolean authorizationNeeded = false;
//
//    if (variables.getDisputeQualify().getAmount() != null
//        && variables.getDisputeQualify().getRiskAssessment() != null) {
//      if (variables.getDisputeQualify().getAmount() <= 10 && "Low".equalsIgnoreCase(
//          variables.getDisputeQualify().getRiskAssessment())) {
//        authorizationNeeded = true;
//      }
//    }
//
//    System.out.println("Dispute Qualify values:: " + variables.getDisputeQualify());
//
//    variableMap = new HashMap<>();
//    variableMap.put("name", "myValue");
//    variableMap.put("value", true);
//    variableMap.put("isAuthorisationNeeded", authorizationNeeded);
//
//    variableList.add(variableMap);
//    requestBody.put("variables", variableList);
//    return requestBody;
//  }

  private Map<String, Object> getTaskCompleteRequestBody(SmartDisputeDetail variables) {
    Map<String, Object> variableMap = new HashMap<>();

    variableMap.put("variables", variables);
    variableMap.put("action", "complete");

    return variableMap;
  }

  public TaskSearchResponse completeTask(String taskId, SmartDisputeDetail variables) {
    HttpHeaders headers = this.camundaAuthUtils.getSaaSAuthToken("tasklist");
    HttpEntity<Object> entity = new HttpEntity(getTaskCompleteRequestBody(variables), headers);
      TaskSearchResponse taskSearchResponse = this.restTemplate.postForObject(
        this.taskServiceBaseUrl + "v2/user-tasks/" + taskId + "/completion", entity,
        TaskSearchResponse.class);
    System.out.println(taskSearchResponse);
    String str = (new Gson()).toJson(taskSearchResponse);
    System.out.println(str);
    return taskSearchResponse;
  }

  public TaskSearchResponse completeActiveTask(String processInstanceKey, String taskDefinitionId,
      SmartDisputeDetail variables) {
    List<TaskSearchResponse> taskSearchResponseList = getActiveTaskForCurrentProcess(
        processInstanceKey, taskDefinitionId);
    TaskSearchResponse taskSearchResponse = null;
    if (taskSearchResponseList.size() > 0) {
      taskSearchResponse = completeTask(taskSearchResponseList.get(0).getId(), variables);
    }
    return taskSearchResponse;
  }

}