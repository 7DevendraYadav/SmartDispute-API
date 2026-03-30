package com.cg.smartdispute.camunda.dto.process;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcessVariableRequest {

  @JsonProperty("filter")
  private FilterRequest filter;

  public FilterRequest getFilter() {
    return filter;
  }

  public void setFilter(FilterRequest filter) {
    this.filter = filter;
  }
}
