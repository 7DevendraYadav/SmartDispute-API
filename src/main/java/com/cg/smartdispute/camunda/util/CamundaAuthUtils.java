package com.cg.smartdispute.camunda.util;

import com.cg.smartdispute.camunda.dto.AuthTokenPayload;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CamundaAuthUtils {

  @Value("${zeebe.client.cloud.clientId}")
  private String clientId;

  @Value("${cg.camunda.isSAAS}")
  private String isSAAS;

  @Value("${zeebe.client.cloud.clientSecret}")
  private String clientSecret;

  @Value("${zeebe.camunda.auth.url}")
  private String camundaAuthUrl;

  @Autowired
  private RestTemplate restTemplate;

  private String activeAuthToken;
  private JsonObject jsonObject;

  public HttpHeaders getSaaSAuthToken(String audience) {
    if (jsonObject == null || isTokenInvalid(jsonObject)) {
      AuthTokenPayload payload = new AuthTokenPayload();
      payload.setClient_id(this.clientId);
      payload.setClient_secret(this.clientSecret);
      if ("tasklist".equalsIgnoreCase(audience)) {
        payload.setAudience("tasklist.camunda.io"); // Ensure this is correct for your use case
      } else if ("operate".equalsIgnoreCase(audience)) {
        payload.setAudience("operate.camunda.io");
      }
      payload.setGrant_type("client_credentials");

      HttpEntity<AuthTokenPayload> request = new HttpEntity<>(payload);
      ResponseEntity<String> response = restTemplate.postForEntity(camundaAuthUrl, request,
          String.class);

      jsonObject = JsonParser.parseString(response.getBody()).getAsJsonObject();
      activeAuthToken = jsonObject.get("access_token").getAsString();
    }

    HttpHeaders headers = new HttpHeaders();
    headers.setBearerAuth(activeAuthToken);
    return headers;
  }

  private boolean isTokenInvalid(JsonObject jsonObject) {
    Long expiresIn = Long.parseLong(String.valueOf(jsonObject.get("expires_in")));
    // Long expiresIn = jsonObject.get("expires_in").getAsLong();
    long expirationTimeMillis = expiresIn * 1000;
    long currentTimeMillis = System.currentTimeMillis();
    return currentTimeMillis > expirationTimeMillis;
  }

  public String getOperateAuthToken() {
    AuthTokenPayload payload = new AuthTokenPayload();
    payload.setClient_id(this.clientId);
    payload.setClient_secret(this.clientSecret);
    payload.setAudience("api.cloud.camunda.io");

    HttpEntity<AuthTokenPayload> request = new HttpEntity<>(payload);
    ResponseEntity<String> response = restTemplate.postForEntity(camundaAuthUrl, request,
        String.class);

    JsonObject jsonObject = JsonParser.parseString(response.getBody()).getAsJsonObject();
    return jsonObject.get("access_token").getAsString();
  }

  public Map<String, Object> getMapFromObject(Object obj) {
    ObjectMapper objectMapper = new ObjectMapper();
    return objectMapper.convertValue(obj, new TypeReference<Map<String, Object>>() {
    });
  }

  private HttpHeaders getLocalToken(String url) {
    HttpEntity<String> entity = new HttpEntity<>(null, new HttpHeaders());
    ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
    HttpHeaders headers = response.getHeaders();
    List<String> cookies = headers.get("Set-Cookie");
    HttpHeaders authHeaders = new HttpHeaders();
    if (cookies != null) {
      for (String cookie : cookies) {
        authHeaders.add("Cookie", cookie.split(";", 2)[0]);
      }
    }
    return authHeaders;
  }

  public HttpHeaders getTaskListToken() {
    String url = "http://localhost:8090/api/login?username=demo&password=demo";
    return getLocalToken(url);
  }

  public HttpHeaders getOperateToken() {
    String url = "http://localhost:8080/api/login?username=demo&password=demo";
    return getLocalToken(url);
  }
}
