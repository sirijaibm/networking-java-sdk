/*
 * (C) Copyright IBM Corp. 2026.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */

/*
 * IBM OpenAPI SDK Code Generator Version: 3.114.0-a902401e-20260427-192904
 */

package com.ibm.cloud.networking.healthcheck_vsi.v1;

import com.google.gson.JsonObject;
import com.ibm.cloud.networking.common.SdkCommon;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.AppStatus;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.EditHealtcheckVsiOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckOrigin;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckVsi;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateAppStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateOriginStatusOptions;
import com.ibm.cloud.sdk.core.http.RequestBuilder;
import com.ibm.cloud.sdk.core.http.ResponseConverter;
import com.ibm.cloud.sdk.core.http.ServiceCall;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.ConfigBasedAuthenticatorFactory;
import com.ibm.cloud.sdk.core.service.BaseService;
import com.ibm.cloud.sdk.core.util.ResponseConverterUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * GLB Health Event API for Healthcheck VSI.
 *
 * API Version: 1.0.0
 */
public class HealthcheckVsi extends BaseService {

  /**
   * Default service name used when configuring the `HealthcheckVsi` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "healthcheck_vsi";

  /**
   * Default service endpoint URL.
   */
  public static final String DEFAULT_SERVICE_URL = "https://admin.dns-svcs.cloud.ibm.com/internal/v1";

 /**
   * Class method which constructs an instance of the `HealthcheckVsi` client.
   * The default service name is used to configure the client instance.
   *
   * @return an instance of the `HealthcheckVsi` client using external configuration
   */
  public static HealthcheckVsi newInstance() {
    return newInstance(DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `HealthcheckVsi` client.
   * The specified service name is used to configure the client instance.
   *
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `HealthcheckVsi` client using external configuration
   */
  public static HealthcheckVsi newInstance(String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    HealthcheckVsi service = new HealthcheckVsi(serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `HealthcheckVsi` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public HealthcheckVsi(String serviceName, Authenticator authenticator) {
    super(serviceName, authenticator);
    setServiceUrl(DEFAULT_SERVICE_URL);
  }

  /**
   * Edit Healthcheck VSI.
   *
   * Edit healthcheck VSI document in cloudant.
   *
   * @param editHealtcheckVsiOptions the {@link EditHealtcheckVsiOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link HealthcheckVsi}
   */
  public ServiceCall<HealthcheckVsi> editHealtcheckVsi(EditHealtcheckVsiOptions editHealtcheckVsiOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(editHealtcheckVsiOptions,
      "editHealtcheckVsiOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("vsi_doc_id", editHealtcheckVsiOptions.vsiDocId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/healthcheck/vsi/{vsi_doc_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("healthcheck_vsi", "v1", "editHealtcheckVsi");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (editHealtcheckVsiOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", editHealtcheckVsiOptions.xCorrelationId());
    }
    final JsonObject contentJson = new JsonObject();
    if (editHealtcheckVsiOptions.vsiId() != null) {
      contentJson.addProperty("vsi_id", editHealtcheckVsiOptions.vsiId());
    }
    if (editHealtcheckVsiOptions.state() != null) {
      contentJson.addProperty("state", editHealtcheckVsiOptions.state());
    }
    if (editHealtcheckVsiOptions.managementAddress() != null) {
      contentJson.addProperty("management_address", editHealtcheckVsiOptions.managementAddress());
    }
    if (editHealtcheckVsiOptions.managementSubnet() != null) {
      contentJson.addProperty("management_subnet", editHealtcheckVsiOptions.managementSubnet());
    }
    if (editHealtcheckVsiOptions.name() != null) {
      contentJson.addProperty("name", editHealtcheckVsiOptions.name());
    }
    if (editHealtcheckVsiOptions.loginCredentials() != null) {
      contentJson.addProperty("login_credentials", editHealtcheckVsiOptions.loginCredentials());
    }
    if (editHealtcheckVsiOptions.region() != null) {
      contentJson.addProperty("region", editHealtcheckVsiOptions.region());
    }
    if (editHealtcheckVsiOptions.az() != null) {
      contentJson.addProperty("az", editHealtcheckVsiOptions.az());
    }
    if (editHealtcheckVsiOptions.customerNetworks() != null) {
      contentJson.add("customer_networks", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(editHealtcheckVsiOptions.customerNetworks()));
    }
    if (editHealtcheckVsiOptions.performanceProfile() != null) {
      contentJson.addProperty("performance_profile", editHealtcheckVsiOptions.performanceProfile());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<HealthcheckVsi> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<HealthcheckVsi>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update healthcheck status of an origin.
   *
   * Update healthcheck status of an origin.
   *
   * @param updateOriginStatusOptions the {@link UpdateOriginStatusOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link HealthcheckOrigin}
   */
  public ServiceCall<HealthcheckOrigin> updateOriginStatus(UpdateOriginStatusOptions updateOriginStatusOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateOriginStatusOptions,
      "updateOriginStatusOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("vsi_doc_id", updateOriginStatusOptions.vsiDocId());
    pathParamsMap.put("origin_doc_id", updateOriginStatusOptions.originDocId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/healthcheck/vsi/{vsi_doc_id}/origins/{origin_doc_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("healthcheck_vsi", "v1", "updateOriginStatus");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (updateOriginStatusOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", updateOriginStatusOptions.xCorrelationId());
    }
    final JsonObject contentJson = new JsonObject();
    if (updateOriginStatusOptions.status() != null) {
      contentJson.addProperty("status", updateOriginStatusOptions.status());
    }
    if (updateOriginStatusOptions.healthFailureReason() != null) {
      contentJson.addProperty("health_failure_reason", updateOriginStatusOptions.healthFailureReason());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<HealthcheckOrigin> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<HealthcheckOrigin>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update status of an application.
   *
   * Update status of an application.
   *
   * @param updateAppStatusOptions the {@link UpdateAppStatusOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link AppStatus}
   */
  public ServiceCall<AppStatus> updateAppStatus(UpdateAppStatusOptions updateAppStatusOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateAppStatusOptions,
      "updateAppStatusOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("vsi_doc_id", updateAppStatusOptions.vsiDocId());
    RequestBuilder builder = RequestBuilder.patch(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/healthcheck/vsi/{vsi_doc_id}/application", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("healthcheck_vsi", "v1", "updateAppStatus");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (updateAppStatusOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", updateAppStatusOptions.xCorrelationId());
    }
    final JsonObject contentJson = new JsonObject();
    if (updateAppStatusOptions.application() != null) {
      contentJson.addProperty("application", updateAppStatusOptions.application());
    }
    if (updateAppStatusOptions.health() != null) {
      contentJson.addProperty("health", updateAppStatusOptions.health());
    }
    if (updateAppStatusOptions.subnetCrn() != null) {
      contentJson.addProperty("subnet_crn", updateAppStatusOptions.subnetCrn());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<AppStatus> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<AppStatus>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

}
