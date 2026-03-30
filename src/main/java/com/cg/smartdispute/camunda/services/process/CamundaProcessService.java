package com.cg.smartdispute.camunda.services.process;

import com.cg.smartdispute.camunda.dto.process.ProcessVariableResponse;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import java.util.Map;

public interface CamundaProcessService {

  ProcessInstanceEvent startProcessByProcessId(String processId, Map<String, Object> variableMap)
      throws Exception;

  ProcessInstanceEvent startProcessByProcessId(String processId, Object variableObj)
      throws Exception;

  ProcessVariableResponse fetchVariablesByProcessId(String processId);
}
