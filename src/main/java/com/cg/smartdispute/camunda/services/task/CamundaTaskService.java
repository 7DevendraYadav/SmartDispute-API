package com.cg.smartdispute.camunda.services.task;

import com.cg.smartdispute.camunda.dto.task.TaskSearchRequest;
import com.cg.smartdispute.camunda.dto.task.TaskSearchResponse;
import com.cg.smartdispute.model.SmartDisputeDetail;
import java.util.List;

public interface CamundaTaskService {

  List<TaskSearchResponse> getTasksByAssignee(String assignee);

  List<TaskSearchResponse> fetchTaskList(TaskSearchRequest searchRequest);

  TaskSearchResponse completeActiveTask(String processInstanceKey, String taskDefinitionId,
      SmartDisputeDetail details);
}
