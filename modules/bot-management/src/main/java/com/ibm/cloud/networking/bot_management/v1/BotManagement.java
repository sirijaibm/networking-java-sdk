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

package com.ibm.cloud.networking.bot_management.v1;

import com.google.gson.JsonObject;
import com.ibm.cloud.networking.bot_management.v1.model.BotMgtResp;
import com.ibm.cloud.networking.bot_management.v1.model.GetBotManagementOptions;
import com.ibm.cloud.networking.bot_management.v1.model.UpdateBotManagementOptions;
import com.ibm.cloud.networking.common.SdkCommon;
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
 * Bot Management.
 *
 * API Version: 1.0.1
 */
public class BotManagement extends BaseService {

  /**
   * Default service name used when configuring the `BotManagement` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "bot_management";

  /**
   * Default service endpoint URL.
   */
  public static final String DEFAULT_SERVICE_URL = "https://api.cis.cloud.ibm.com";

  private String crn;

  private String zoneIdentifier;

 /**
   * Class method which constructs an instance of the `BotManagement` client.
   * The default service name is used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Identifier of zone.
   * @return an instance of the `BotManagement` client using external configuration
   */
  public static BotManagement newInstance(String crn, String zoneIdentifier) {
    return newInstance(crn, zoneIdentifier, DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `BotManagement` client.
   * The specified service name is used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Identifier of zone.
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `BotManagement` client using external configuration
   */
  public static BotManagement newInstance(String crn, String zoneIdentifier, String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    BotManagement service = new BotManagement(crn, zoneIdentifier, serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `BotManagement` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Identifier of zone.
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public BotManagement(String crn, String zoneIdentifier, String serviceName, Authenticator authenticator) {
    super(serviceName, authenticator);
    setServiceUrl(DEFAULT_SERVICE_URL);
    setCrn(crn);
    setZoneIdentifier(zoneIdentifier);
  }

  /**
   * Gets the crn.
   *
   * Full url-encoded CRN of the service instance.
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
   * Identifier of zone.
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
   * Get Bot management setting.
   *
   * Get Bot management setting for a given zone.
   *
   * @param getBotManagementOptions the {@link GetBotManagementOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BotMgtResp}
   */
  public ServiceCall<BotMgtResp> getBotManagement(GetBotManagementOptions getBotManagementOptions) {
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/bot_management", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("bot_management", "v1", "getBotManagement");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    ResponseConverter<BotMgtResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BotMgtResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get Bot management setting.
   *
   * Get Bot management setting for a given zone.
   *
   * @return a {@link ServiceCall} with a result of type {@link BotMgtResp}
   */
  public ServiceCall<BotMgtResp> getBotManagement() {
    return getBotManagement(null);
  }

  /**
   * Update Bot management setting.
   *
   * Update Bot management setting for given zone.
   *
   * @param updateBotManagementOptions the {@link UpdateBotManagementOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BotMgtResp}
   */
  public ServiceCall<BotMgtResp> updateBotManagement(UpdateBotManagementOptions updateBotManagementOptions) {
    boolean skipBody = false;
    if (updateBotManagementOptions == null) {
      updateBotManagementOptions = new UpdateBotManagementOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/bot_management", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("bot_management", "v1", "updateBotManagement");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (updateBotManagementOptions.fightMode() != null) {
        contentJson.addProperty("fight_mode", updateBotManagementOptions.fightMode());
      }
      if (updateBotManagementOptions.sessionScore() != null) {
        contentJson.addProperty("session_score", updateBotManagementOptions.sessionScore());
      }
      if (updateBotManagementOptions.enableJs() != null) {
        contentJson.addProperty("enable_js", updateBotManagementOptions.enableJs());
      }
      if (updateBotManagementOptions.authIdLogging() != null) {
        contentJson.addProperty("auth_id_logging", updateBotManagementOptions.authIdLogging());
      }
      if (updateBotManagementOptions.useLatestModel() != null) {
        contentJson.addProperty("use_latest_model", updateBotManagementOptions.useLatestModel());
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<BotMgtResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BotMgtResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Update Bot management setting.
   *
   * Update Bot management setting for given zone.
   *
   * @return a {@link ServiceCall} with a result of type {@link BotMgtResp}
   */
  public ServiceCall<BotMgtResp> updateBotManagement() {
    return updateBotManagement(null);
  }

}
