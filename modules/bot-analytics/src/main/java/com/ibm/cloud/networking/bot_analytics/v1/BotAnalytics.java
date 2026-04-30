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

package com.ibm.cloud.networking.bot_analytics.v1;

import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTimeseriesResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTopnsResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotScoreOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTimeseriesOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTopnsOptions;
import com.ibm.cloud.networking.common.SdkCommon;
import com.ibm.cloud.sdk.core.http.RequestBuilder;
import com.ibm.cloud.sdk.core.http.ResponseConverter;
import com.ibm.cloud.sdk.core.http.ServiceCall;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.ConfigBasedAuthenticatorFactory;
import com.ibm.cloud.sdk.core.service.BaseService;
import com.ibm.cloud.sdk.core.util.DateUtils;
import com.ibm.cloud.sdk.core.util.ResponseConverterUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Bot Analytics.
 *
 * API Version: 1.0.1
 */
public class BotAnalytics extends BaseService {

  /**
   * Default service name used when configuring the `BotAnalytics` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "bot_analytics";

  /**
   * Default service endpoint URL.
   */
  public static final String DEFAULT_SERVICE_URL = "https://api.cis.cloud.ibm.com";

  private String crn;

  private String zoneIdentifier;

 /**
   * Class method which constructs an instance of the `BotAnalytics` client.
   * The default service name is used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Zone identifier to identifiy the zone.
   * @return an instance of the `BotAnalytics` client using external configuration
   */
  public static BotAnalytics newInstance(String crn, String zoneIdentifier) {
    return newInstance(crn, zoneIdentifier, DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `BotAnalytics` client.
   * The specified service name is used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Zone identifier to identifiy the zone.
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `BotAnalytics` client using external configuration
   */
  public static BotAnalytics newInstance(String crn, String zoneIdentifier, String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    BotAnalytics service = new BotAnalytics(crn, zoneIdentifier, serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `BotAnalytics` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param crn Full url-encoded CRN of the service instance.
   * @param zoneIdentifier Zone identifier to identifiy the zone.
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public BotAnalytics(String crn, String zoneIdentifier, String serviceName, Authenticator authenticator) {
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
   * Zone identifier to identifiy the zone.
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
   * Get Bot Analytics score source.
   *
   * Get Bot Analytics score source for a given zone. Use this to identify the most common detection engines used to
   * score your traffic.
   *
   * @param getBotScoreOptions the {@link GetBotScoreOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BotScoreResp}
   */
  public ServiceCall<BotScoreResp> getBotScore(GetBotScoreOptions getBotScoreOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getBotScoreOptions,
      "getBotScoreOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/bot_analytics/score_source", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("bot_analytics", "v1", "getBotScore");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("since", DateUtils.formatAsDateTime(getBotScoreOptions.since()));
    builder.query("until", DateUtils.formatAsDateTime(getBotScoreOptions.until()));
    ResponseConverter<BotScoreResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BotScoreResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get Bot Analytics timeseries.
   *
   * Get Bot Analytics timeseries for a given zone.
   *
   * @param getBotTimeseriesOptions the {@link GetBotTimeseriesOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BotTimeseriesResp}
   */
  public ServiceCall<BotTimeseriesResp> getBotTimeseries(GetBotTimeseriesOptions getBotTimeseriesOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getBotTimeseriesOptions,
      "getBotTimeseriesOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/bot_analytics/timeseries", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("bot_analytics", "v1", "getBotTimeseries");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("since", DateUtils.formatAsDateTime(getBotTimeseriesOptions.since()));
    builder.query("until", DateUtils.formatAsDateTime(getBotTimeseriesOptions.until()));
    ResponseConverter<BotTimeseriesResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BotTimeseriesResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get Bot Analytics top attributes.
   *
   * Get Bot Analytics top attributes for a given zone. Use this to view more detailed information on specific IP
   * addresses and other characteristics.
   *
   * @param getBotTopnsOptions the {@link GetBotTopnsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link BotTopnsResp}
   */
  public ServiceCall<BotTopnsResp> getBotTopns(GetBotTopnsOptions getBotTopnsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getBotTopnsOptions,
      "getBotTopnsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/bot_analytics/top_ns", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("bot_analytics", "v1", "getBotTopns");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    builder.query("since", DateUtils.formatAsDateTime(getBotTopnsOptions.since()));
    builder.query("until", DateUtils.formatAsDateTime(getBotTopnsOptions.until()));
    ResponseConverter<BotTopnsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<BotTopnsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

}
