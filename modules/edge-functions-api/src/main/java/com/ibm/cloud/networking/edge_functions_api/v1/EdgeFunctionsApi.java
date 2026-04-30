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

package com.ibm.cloud.networking.edge_functions_api.v1;

import com.google.gson.JsonObject;
import com.ibm.cloud.networking.common.SdkCommon;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsActionsOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsActionsResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsTriggersOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsTriggersResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.sdk.core.http.RequestBuilder;
import com.ibm.cloud.sdk.core.http.ResponseConverter;
import com.ibm.cloud.sdk.core.http.ServiceCall;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.ConfigBasedAuthenticatorFactory;
import com.ibm.cloud.sdk.core.service.BaseService;
import com.ibm.cloud.sdk.core.util.ResponseConverterUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Edge Functions.
 *
 * API Version: 1.0.0
 */
public class EdgeFunctionsApi extends BaseService {

  /**
   * Default service name used when configuring the `EdgeFunctionsApi` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "edge_functions_api";

  /**
   * Default service endpoint URL.
   */
  public static final String DEFAULT_SERVICE_URL = "https://api.cis.cloud.ibm.com";

  private String crn;

  private String zoneIdentifier;

 /**
   * Class method which constructs an instance of the `EdgeFunctionsApi` client.
   * The default service name is used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @return an instance of the `EdgeFunctionsApi` client using external configuration
   */
  public static EdgeFunctionsApi newInstance(String crn, String zoneIdentifier) {
    return newInstance(crn, zoneIdentifier, DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `EdgeFunctionsApi` client.
   * The specified service name is used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `EdgeFunctionsApi` client using external configuration
   */
  public static EdgeFunctionsApi newInstance(String crn, String zoneIdentifier, String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    EdgeFunctionsApi service = new EdgeFunctionsApi(crn, zoneIdentifier, serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `EdgeFunctionsApi` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public EdgeFunctionsApi(String crn, String zoneIdentifier, String serviceName, Authenticator authenticator) {
    super(serviceName, authenticator);
    setServiceUrl(DEFAULT_SERVICE_URL);
    setCrn(crn);
    setZoneIdentifier(zoneIdentifier);
  }

  /**
   * Gets the crn.
   *
   * cloud resource name.
   *
   * @return the crn
   */
  public String getCrn() {
    return this.crn;
  }

  /**
   * Sets the crn.
   *
   * @param crn the new crn
   */
  public void setCrn(final String crn) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(crn, "crn cannot be empty.");
    this.crn = crn;
  }

  /**
   * Gets the zoneIdentifier.
   *
   * zone identifier.
   *
   * @return the zoneIdentifier
   */
  public String getZoneIdentifier() {
    return this.zoneIdentifier;
  }

  /**
   * Sets the zoneIdentifier.
   *
   * @param zoneIdentifier the new zoneIdentifier
   */
  public void setZoneIdentifier(final String zoneIdentifier) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(zoneIdentifier, "zoneIdentifier cannot be empty.");
    this.zoneIdentifier = zoneIdentifier;
  }

  /**
   * Get all edge functions scripts for a given instance.
   *
   * Get all edge functions scripts for a given instance.
   *
   * @param listEdgeFunctionsActionsOptions the {@link ListEdgeFunctionsActionsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListEdgeFunctionsActionsResp}
   */
  public ServiceCall<ListEdgeFunctionsActionsResp> listEdgeFunctionsActions(ListEdgeFunctionsActionsOptions listEdgeFunctionsActionsOptions) {
    if (listEdgeFunctionsActionsOptions == null) {
      listEdgeFunctionsActionsOptions = new ListEdgeFunctionsActionsOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/workers/scripts", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "listEdgeFunctionsActions");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listEdgeFunctionsActionsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", listEdgeFunctionsActionsOptions.xCorrelationId());
    }
    ResponseConverter<ListEdgeFunctionsActionsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListEdgeFunctionsActionsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get all edge functions scripts for a given instance.
   *
   * Get all edge functions scripts for a given instance.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListEdgeFunctionsActionsResp}
   */
  public ServiceCall<ListEdgeFunctionsActionsResp> listEdgeFunctionsActions() {
    return listEdgeFunctionsActions(null);
  }

  /**
   * Upload or replace an edge functions action for a given instance.
   *
   * Upload or replace an exitsing edge functions action for a given instance.
   *
   * @param updateEdgeFunctionsActionOptions the {@link UpdateEdgeFunctionsActionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetEdgeFunctionsActionResp}
   */
  public ServiceCall<GetEdgeFunctionsActionResp> updateEdgeFunctionsAction(UpdateEdgeFunctionsActionOptions updateEdgeFunctionsActionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateEdgeFunctionsActionOptions,
      "updateEdgeFunctionsActionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("script_name", updateEdgeFunctionsActionOptions.scriptName());
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/workers/scripts/{script_name}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "updateEdgeFunctionsAction");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (updateEdgeFunctionsActionOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", updateEdgeFunctionsActionOptions.xCorrelationId());
    }
    if (updateEdgeFunctionsActionOptions.edgeFunctionsAction() != null) {
      builder.bodyContent(updateEdgeFunctionsActionOptions.edgeFunctionsAction(), "application/javascript");
    }
    ResponseConverter<GetEdgeFunctionsActionResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetEdgeFunctionsActionResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Download a edge functions action for a given instance.
   *
   * Fetch raw script content for your worker. Note this is the original script content, not JSON encoded.
   *
   * @param getEdgeFunctionsActionOptions the {@link GetEdgeFunctionsActionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link InputStream}
   */
  public ServiceCall<InputStream> getEdgeFunctionsAction(GetEdgeFunctionsActionOptions getEdgeFunctionsActionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getEdgeFunctionsActionOptions,
      "getEdgeFunctionsActionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("script_name", getEdgeFunctionsActionOptions.scriptName());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/workers/scripts/{script_name}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "getEdgeFunctionsAction");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/javascript");
    if (getEdgeFunctionsActionOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getEdgeFunctionsActionOptions.xCorrelationId());
    }
    ResponseConverter<InputStream> responseConverter = ResponseConverterUtils.getInputStream();
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a edge functions action for a given instance.
   *
   * Delete an edge functions action for a given instance.
   *
   * @param deleteEdgeFunctionsActionOptions the {@link DeleteEdgeFunctionsActionOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link DeleteEdgeFunctionsActionResp}
   */
  public ServiceCall<DeleteEdgeFunctionsActionResp> deleteEdgeFunctionsAction(DeleteEdgeFunctionsActionOptions deleteEdgeFunctionsActionOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteEdgeFunctionsActionOptions,
      "deleteEdgeFunctionsActionOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("script_name", deleteEdgeFunctionsActionOptions.scriptName());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/workers/scripts/{script_name}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "deleteEdgeFunctionsAction");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (deleteEdgeFunctionsActionOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", deleteEdgeFunctionsActionOptions.xCorrelationId());
    }
    ResponseConverter<DeleteEdgeFunctionsActionResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<DeleteEdgeFunctionsActionResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create an edge functions trigger on a given zone.
   *
   * Create an edge functions trigger on a given zone.
   *
   * @param createEdgeFunctionsTriggerOptions the {@link CreateEdgeFunctionsTriggerOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link CreateEdgeFunctionsTriggerResp}
   */
  public ServiceCall<CreateEdgeFunctionsTriggerResp> createEdgeFunctionsTrigger(CreateEdgeFunctionsTriggerOptions createEdgeFunctionsTriggerOptions) {
    boolean skipBody = false;
    if (createEdgeFunctionsTriggerOptions == null) {
      createEdgeFunctionsTriggerOptions = new CreateEdgeFunctionsTriggerOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/workers/routes", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "createEdgeFunctionsTrigger");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (createEdgeFunctionsTriggerOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", createEdgeFunctionsTriggerOptions.xCorrelationId());
    }
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (createEdgeFunctionsTriggerOptions.pattern() != null) {
        contentJson.addProperty("pattern", createEdgeFunctionsTriggerOptions.pattern());
      }
      if (createEdgeFunctionsTriggerOptions.script() != null) {
        contentJson.addProperty("script", createEdgeFunctionsTriggerOptions.script());
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<CreateEdgeFunctionsTriggerResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<CreateEdgeFunctionsTriggerResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Create an edge functions trigger on a given zone.
   *
   * Create an edge functions trigger on a given zone.
   *
   * @return a {@link ServiceCall} with a result of type {@link CreateEdgeFunctionsTriggerResp}
   */
  public ServiceCall<CreateEdgeFunctionsTriggerResp> createEdgeFunctionsTrigger() {
    return createEdgeFunctionsTrigger(null);
  }

  /**
   * List all edge functions triggers on a given zone.
   *
   * List all edge functions triggers on a given zone.
   *
   * @param listEdgeFunctionsTriggersOptions the {@link ListEdgeFunctionsTriggersOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListEdgeFunctionsTriggersResp}
   */
  public ServiceCall<ListEdgeFunctionsTriggersResp> listEdgeFunctionsTriggers(ListEdgeFunctionsTriggersOptions listEdgeFunctionsTriggersOptions) {
    if (listEdgeFunctionsTriggersOptions == null) {
      listEdgeFunctionsTriggersOptions = new ListEdgeFunctionsTriggersOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/workers/routes", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "listEdgeFunctionsTriggers");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listEdgeFunctionsTriggersOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", listEdgeFunctionsTriggersOptions.xCorrelationId());
    }
    ResponseConverter<ListEdgeFunctionsTriggersResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListEdgeFunctionsTriggersResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List all edge functions triggers on a given zone.
   *
   * List all edge functions triggers on a given zone.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListEdgeFunctionsTriggersResp}
   */
  public ServiceCall<ListEdgeFunctionsTriggersResp> listEdgeFunctionsTriggers() {
    return listEdgeFunctionsTriggers(null);
  }

  /**
   * Get an edge functions trigger on a given zone.
   *
   * Get an edge functions trigger on a given zone.
   *
   * @param getEdgeFunctionsTriggerOptions the {@link GetEdgeFunctionsTriggerOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetEdgeFunctionsTriggerResp}
   */
  public ServiceCall<GetEdgeFunctionsTriggerResp> getEdgeFunctionsTrigger(GetEdgeFunctionsTriggerOptions getEdgeFunctionsTriggerOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getEdgeFunctionsTriggerOptions,
      "getEdgeFunctionsTriggerOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("route_id", getEdgeFunctionsTriggerOptions.routeId());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/workers/routes/{route_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "getEdgeFunctionsTrigger");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getEdgeFunctionsTriggerOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getEdgeFunctionsTriggerOptions.xCorrelationId());
    }
    ResponseConverter<GetEdgeFunctionsTriggerResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetEdgeFunctionsTriggerResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update an edge functions trigger on a given zone.
   *
   * Update an edge functions trigger on a given zone.
   *
   * @param updateEdgeFunctionsTriggerOptions the {@link UpdateEdgeFunctionsTriggerOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetEdgeFunctionsTriggerResp}
   */
  public ServiceCall<GetEdgeFunctionsTriggerResp> updateEdgeFunctionsTrigger(UpdateEdgeFunctionsTriggerOptions updateEdgeFunctionsTriggerOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(updateEdgeFunctionsTriggerOptions,
      "updateEdgeFunctionsTriggerOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("route_id", updateEdgeFunctionsTriggerOptions.routeId());
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/workers/routes/{route_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "updateEdgeFunctionsTrigger");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (updateEdgeFunctionsTriggerOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", updateEdgeFunctionsTriggerOptions.xCorrelationId());
    }
    final JsonObject contentJson = new JsonObject();
    if (updateEdgeFunctionsTriggerOptions.pattern() != null) {
      contentJson.addProperty("pattern", updateEdgeFunctionsTriggerOptions.pattern());
    }
    if (updateEdgeFunctionsTriggerOptions.script() != null) {
      contentJson.addProperty("script", updateEdgeFunctionsTriggerOptions.script());
    }
    builder.bodyJson(contentJson);
    ResponseConverter<GetEdgeFunctionsTriggerResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetEdgeFunctionsTriggerResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete an edge functions trigger on a given zone.
   *
   * Delete an edge functions trigger on a given zone.
   *
   * @param deleteEdgeFunctionsTriggerOptions the {@link DeleteEdgeFunctionsTriggerOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link CreateEdgeFunctionsTriggerResp}
   */
  public ServiceCall<CreateEdgeFunctionsTriggerResp> deleteEdgeFunctionsTrigger(DeleteEdgeFunctionsTriggerOptions deleteEdgeFunctionsTriggerOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteEdgeFunctionsTriggerOptions,
      "deleteEdgeFunctionsTriggerOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("route_id", deleteEdgeFunctionsTriggerOptions.routeId());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/workers/routes/{route_id}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("edge_functions_api", "v1", "deleteEdgeFunctionsTrigger");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (deleteEdgeFunctionsTriggerOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", deleteEdgeFunctionsTriggerOptions.xCorrelationId());
    }
    ResponseConverter<CreateEdgeFunctionsTriggerResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<CreateEdgeFunctionsTriggerResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

}
