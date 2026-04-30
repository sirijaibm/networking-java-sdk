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

package com.ibm.cloud.networking.authenticated_origin_pull_api.v1;

import com.google.gson.JsonObject;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameOriginPullCertificateResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListAllPerHostnameAuthenticatedOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListHostnameOriginPullCertificatesResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListHostnameOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListZoneOriginPullCertificatesOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListZoneOriginPullCertificatesResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.SetHostnameOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.SetZoneOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.UploadHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.UploadZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ZoneOriginPullCertificateResp;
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
 * Authenticated Origin Pull.
 *
 * API Version: 1.0.0
 */
public class AuthenticatedOriginPullApi extends BaseService {

  /**
   * Default service name used when configuring the `AuthenticatedOriginPullApi` client.
   */
  public static final String DEFAULT_SERVICE_NAME = "authenticated_origin_pull_api";

  /**
   * Default service endpoint URL.
   */
  public static final String DEFAULT_SERVICE_URL = "https://api.cis.cloud.ibm.com";

  private String crn;

  private String zoneIdentifier;

 /**
   * Class method which constructs an instance of the `AuthenticatedOriginPullApi` client.
   * The default service name is used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @return an instance of the `AuthenticatedOriginPullApi` client using external configuration
   */
  public static AuthenticatedOriginPullApi newInstance(String crn, String zoneIdentifier) {
    return newInstance(crn, zoneIdentifier, DEFAULT_SERVICE_NAME);
  }

  /**
   * Class method which constructs an instance of the `AuthenticatedOriginPullApi` client.
   * The specified service name is used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @param serviceName the service name to be used when configuring the client instance
   * @return an instance of the `AuthenticatedOriginPullApi` client using external configuration
   */
  public static AuthenticatedOriginPullApi newInstance(String crn, String zoneIdentifier, String serviceName) {
    Authenticator authenticator = ConfigBasedAuthenticatorFactory.getAuthenticator(serviceName);
    AuthenticatedOriginPullApi service = new AuthenticatedOriginPullApi(crn, zoneIdentifier, serviceName, authenticator);
    service.configureService(serviceName);
    return service;
  }

  /**
   * Constructs an instance of the `AuthenticatedOriginPullApi` client.
   * The specified service name and authenticator are used to configure the client instance.
   *
   * @param crn cloud resource name.
   * @param zoneIdentifier zone identifier.
   * @param serviceName the service name to be used when configuring the client instance
   * @param authenticator the {@link Authenticator} instance to be configured for this client
   */
  public AuthenticatedOriginPullApi(String crn, String zoneIdentifier, String serviceName, Authenticator authenticator) {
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
   * Get Zone level Authenticated Origin Pull Settings.
   *
   * Get whether zone-level authenticated origin pulls is enabled or not. It is false by default.
   *
   * @param getZoneOriginPullSettingsOptions the {@link GetZoneOriginPullSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetZoneOriginPullSettingsResp}
   */
  public ServiceCall<GetZoneOriginPullSettingsResp> getZoneOriginPullSettings(GetZoneOriginPullSettingsOptions getZoneOriginPullSettingsOptions) {
    if (getZoneOriginPullSettingsOptions == null) {
      getZoneOriginPullSettingsOptions = new GetZoneOriginPullSettingsOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/settings", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "getZoneOriginPullSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getZoneOriginPullSettingsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getZoneOriginPullSettingsOptions.xCorrelationId());
    }
    ResponseConverter<GetZoneOriginPullSettingsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetZoneOriginPullSettingsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Get Zone level Authenticated Origin Pull Settings.
   *
   * Get whether zone-level authenticated origin pulls is enabled or not. It is false by default.
   *
   * @return a {@link ServiceCall} with a result of type {@link GetZoneOriginPullSettingsResp}
   */
  public ServiceCall<GetZoneOriginPullSettingsResp> getZoneOriginPullSettings() {
    return getZoneOriginPullSettings(null);
  }

  /**
   * Set Zone level Authenticated Origin Pull Settings.
   *
   * Enable or disable zone-level authenticated origin pulls. 'enabled' should be set true either before/after the
   * certificate is uploaded to see the certificate in use.
   *
   * @param setZoneOriginPullSettingsOptions the {@link SetZoneOriginPullSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetZoneOriginPullSettingsResp}
   */
  public ServiceCall<GetZoneOriginPullSettingsResp> setZoneOriginPullSettings(SetZoneOriginPullSettingsOptions setZoneOriginPullSettingsOptions) {
    boolean skipBody = false;
    if (setZoneOriginPullSettingsOptions == null) {
      setZoneOriginPullSettingsOptions = new SetZoneOriginPullSettingsOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/settings", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "setZoneOriginPullSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (setZoneOriginPullSettingsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", setZoneOriginPullSettingsOptions.xCorrelationId());
    }
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (setZoneOriginPullSettingsOptions.enabled() != null) {
        contentJson.addProperty("enabled", setZoneOriginPullSettingsOptions.enabled());
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<GetZoneOriginPullSettingsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetZoneOriginPullSettingsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Set Zone level Authenticated Origin Pull Settings.
   *
   * Enable or disable zone-level authenticated origin pulls. 'enabled' should be set true either before/after the
   * certificate is uploaded to see the certificate in use.
   *
   * @return a {@link ServiceCall} with a result of type {@link GetZoneOriginPullSettingsResp}
   */
  public ServiceCall<GetZoneOriginPullSettingsResp> setZoneOriginPullSettings() {
    return setZoneOriginPullSettings(null);
  }

  /**
   * List Zone level Authenticated Origin Pull Certificates.
   *
   * List zone-level authenticated origin pulls certificates.
   *
   * @param listZoneOriginPullCertificatesOptions the {@link ListZoneOriginPullCertificatesOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListZoneOriginPullCertificatesResp}
   */
  public ServiceCall<ListZoneOriginPullCertificatesResp> listZoneOriginPullCertificates(ListZoneOriginPullCertificatesOptions listZoneOriginPullCertificatesOptions) {
    if (listZoneOriginPullCertificatesOptions == null) {
      listZoneOriginPullCertificatesOptions = new ListZoneOriginPullCertificatesOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "listZoneOriginPullCertificates");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listZoneOriginPullCertificatesOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", listZoneOriginPullCertificatesOptions.xCorrelationId());
    }
    ResponseConverter<ListZoneOriginPullCertificatesResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListZoneOriginPullCertificatesResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List Zone level Authenticated Origin Pull Certificates.
   *
   * List zone-level authenticated origin pulls certificates.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListZoneOriginPullCertificatesResp}
   */
  public ServiceCall<ListZoneOriginPullCertificatesResp> listZoneOriginPullCertificates() {
    return listZoneOriginPullCertificates(null);
  }

  /**
   * Upload Zone level Authenticated Origin Pull Certificate.
   *
   * Upload your own certificate you want Cloudflare to use for edge-to-origin communication to override the shared
   * certificate Please note that it is important to keep only one certificate active. Also, make sure to enable
   * zone-level authenticated  origin pulls by making a PUT call to settings endpoint to see the uploaded certificate in
   * use.
   *
   * @param uploadZoneOriginPullCertificateOptions the {@link UploadZoneOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ZoneOriginPullCertificateResp}
   */
  public ServiceCall<ZoneOriginPullCertificateResp> uploadZoneOriginPullCertificate(UploadZoneOriginPullCertificateOptions uploadZoneOriginPullCertificateOptions) {
    boolean skipBody = false;
    if (uploadZoneOriginPullCertificateOptions == null) {
      uploadZoneOriginPullCertificateOptions = new UploadZoneOriginPullCertificateOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "uploadZoneOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (uploadZoneOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", uploadZoneOriginPullCertificateOptions.xCorrelationId());
    }
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (uploadZoneOriginPullCertificateOptions.certificate() != null) {
        contentJson.addProperty("certificate", uploadZoneOriginPullCertificateOptions.certificate());
      }
      if (uploadZoneOriginPullCertificateOptions.privateKey() != null) {
        contentJson.addProperty("private_key", uploadZoneOriginPullCertificateOptions.privateKey());
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<ZoneOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ZoneOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Upload Zone level Authenticated Origin Pull Certificate.
   *
   * Upload your own certificate you want Cloudflare to use for edge-to-origin communication to override the shared
   * certificate Please note that it is important to keep only one certificate active. Also, make sure to enable
   * zone-level authenticated  origin pulls by making a PUT call to settings endpoint to see the uploaded certificate in
   * use.
   *
   * @return a {@link ServiceCall} with a result of type {@link ZoneOriginPullCertificateResp}
   */
  public ServiceCall<ZoneOriginPullCertificateResp> uploadZoneOriginPullCertificate() {
    return uploadZoneOriginPullCertificate(null);
  }

  /**
   * Get a Zone level Authenticated Origin Pull Certificate.
   *
   * Get a zone-level authenticated origin pulls certificate.
   *
   * @param getZoneOriginPullCertificateOptions the {@link GetZoneOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ZoneOriginPullCertificateResp}
   */
  public ServiceCall<ZoneOriginPullCertificateResp> getZoneOriginPullCertificate(GetZoneOriginPullCertificateOptions getZoneOriginPullCertificateOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getZoneOriginPullCertificateOptions,
      "getZoneOriginPullCertificateOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("cert_identifier", getZoneOriginPullCertificateOptions.certIdentifier());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/{cert_identifier}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "getZoneOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getZoneOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getZoneOriginPullCertificateOptions.xCorrelationId());
    }
    ResponseConverter<ZoneOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ZoneOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a Zone level Authenticated Origin Pull Certificate.
   *
   * Delete a zone-level authenticated origin pulls certificate.
   *
   * @param deleteZoneOriginPullCertificateOptions the {@link DeleteZoneOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ZoneOriginPullCertificateResp}
   */
  public ServiceCall<ZoneOriginPullCertificateResp> deleteZoneOriginPullCertificate(DeleteZoneOriginPullCertificateOptions deleteZoneOriginPullCertificateOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteZoneOriginPullCertificateOptions,
      "deleteZoneOriginPullCertificateOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("cert_identifier", deleteZoneOriginPullCertificateOptions.certIdentifier());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/{cert_identifier}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "deleteZoneOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (deleteZoneOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", deleteZoneOriginPullCertificateOptions.xCorrelationId());
    }
    ResponseConverter<ZoneOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ZoneOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List Per-hostname Authenticated Origin Pull Settings.
   *
   * List all per hostname authenticated origin pull settings.
   *
   * @param listAllPerHostnameAuthenticatedOriginPullSettingsOptions the {@link ListAllPerHostnameAuthenticatedOriginPullSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullSettingsResp}
   */
  public ServiceCall<ListHostnameOriginPullSettingsResp> listAllPerHostnameAuthenticatedOriginPullSettings(ListAllPerHostnameAuthenticatedOriginPullSettingsOptions listAllPerHostnameAuthenticatedOriginPullSettingsOptions) {
    if (listAllPerHostnameAuthenticatedOriginPullSettingsOptions == null) {
      listAllPerHostnameAuthenticatedOriginPullSettingsOptions = new ListAllPerHostnameAuthenticatedOriginPullSettingsOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "listAllPerHostnameAuthenticatedOriginPullSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listAllPerHostnameAuthenticatedOriginPullSettingsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", listAllPerHostnameAuthenticatedOriginPullSettingsOptions.xCorrelationId());
    }
    ResponseConverter<ListHostnameOriginPullSettingsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListHostnameOriginPullSettingsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List Per-hostname Authenticated Origin Pull Settings.
   *
   * List all per hostname authenticated origin pull settings.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullSettingsResp}
   */
  public ServiceCall<ListHostnameOriginPullSettingsResp> listAllPerHostnameAuthenticatedOriginPullSettings() {
    return listAllPerHostnameAuthenticatedOriginPullSettings(null);
  }

  /**
   * Set Hostname level Authenticated Origin Pull Settings.
   *
   * Associate a hostname to a certificate and enable, disable or invalidate the association. If disabled, client
   * certificate will not be sent to the hostname even if activated at the zone level. 100 maximum associations on a
   * single certificate are allowed.
   *
   * @param setHostnameOriginPullSettingsOptions the {@link SetHostnameOriginPullSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullSettingsResp}
   */
  public ServiceCall<ListHostnameOriginPullSettingsResp> setHostnameOriginPullSettings(SetHostnameOriginPullSettingsOptions setHostnameOriginPullSettingsOptions) {
    boolean skipBody = false;
    if (setHostnameOriginPullSettingsOptions == null) {
      setHostnameOriginPullSettingsOptions = new SetHostnameOriginPullSettingsOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.put(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "setHostnameOriginPullSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (setHostnameOriginPullSettingsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", setHostnameOriginPullSettingsOptions.xCorrelationId());
    }
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (setHostnameOriginPullSettingsOptions.config() != null) {
        contentJson.add("config", com.ibm.cloud.sdk.core.util.GsonSingleton.getGson().toJsonTree(setHostnameOriginPullSettingsOptions.config()));
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<ListHostnameOriginPullSettingsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListHostnameOriginPullSettingsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Set Hostname level Authenticated Origin Pull Settings.
   *
   * Associate a hostname to a certificate and enable, disable or invalidate the association. If disabled, client
   * certificate will not be sent to the hostname even if activated at the zone level. 100 maximum associations on a
   * single certificate are allowed.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullSettingsResp}
   */
  public ServiceCall<ListHostnameOriginPullSettingsResp> setHostnameOriginPullSettings() {
    return setHostnameOriginPullSettings(null);
  }

  /**
   * Get Hostname level Authenticated Origin Pull Settings.
   *
   * Get hostname-level authenticated origin pulls settings.
   *
   * @param getHostnameOriginPullSettingsOptions the {@link GetHostnameOriginPullSettingsOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link GetHostnameOriginPullSettingsResp}
   */
  public ServiceCall<GetHostnameOriginPullSettingsResp> getHostnameOriginPullSettings(GetHostnameOriginPullSettingsOptions getHostnameOriginPullSettingsOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getHostnameOriginPullSettingsOptions,
      "getHostnameOriginPullSettingsOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("hostname", getHostnameOriginPullSettingsOptions.hostname());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames/{hostname}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "getHostnameOriginPullSettings");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getHostnameOriginPullSettingsOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getHostnameOriginPullSettingsOptions.xCorrelationId());
    }
    ResponseConverter<GetHostnameOriginPullSettingsResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<GetHostnameOriginPullSettingsResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List Per-hostname Authenticated Origin Pull certificates.
   *
   * List all per hostname authenticated origin pull certificates.
   *
   * @param listAllPerHostnameAuthenticatedOriginPullCertificatesOptions the {@link ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullCertificatesResp}
   */
  public ServiceCall<ListHostnameOriginPullCertificatesResp> listAllPerHostnameAuthenticatedOriginPullCertificates(ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions listAllPerHostnameAuthenticatedOriginPullCertificatesOptions) {
    if (listAllPerHostnameAuthenticatedOriginPullCertificatesOptions == null) {
      listAllPerHostnameAuthenticatedOriginPullCertificatesOptions = new ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions.Builder().build();
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames/certificates", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "listAllPerHostnameAuthenticatedOriginPullCertificates");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (listAllPerHostnameAuthenticatedOriginPullCertificatesOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", listAllPerHostnameAuthenticatedOriginPullCertificatesOptions.xCorrelationId());
    }
    ResponseConverter<ListHostnameOriginPullCertificatesResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<ListHostnameOriginPullCertificatesResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * List Per-hostname Authenticated Origin Pull certificates.
   *
   * List all per hostname authenticated origin pull certificates.
   *
   * @return a {@link ServiceCall} with a result of type {@link ListHostnameOriginPullCertificatesResp}
   */
  public ServiceCall<ListHostnameOriginPullCertificatesResp> listAllPerHostnameAuthenticatedOriginPullCertificates() {
    return listAllPerHostnameAuthenticatedOriginPullCertificates(null);
  }

  /**
   * Upload Hostname level Authenticated Origin Pull Certificate.
   *
   * Upload a certificate to be used for client authentication on a hostname. 10 hostname certificates per zone are
   * allowed.
   *
   * @param uploadHostnameOriginPullCertificateOptions the {@link UploadHostnameOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link HostnameOriginPullCertificateResp}
   */
  public ServiceCall<HostnameOriginPullCertificateResp> uploadHostnameOriginPullCertificate(UploadHostnameOriginPullCertificateOptions uploadHostnameOriginPullCertificateOptions) {
    boolean skipBody = false;
    if (uploadHostnameOriginPullCertificateOptions == null) {
      uploadHostnameOriginPullCertificateOptions = new UploadHostnameOriginPullCertificateOptions.Builder().build();
      skipBody = true;
    }
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    RequestBuilder builder = RequestBuilder.post(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames/certificates", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "uploadHostnameOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (uploadHostnameOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", uploadHostnameOriginPullCertificateOptions.xCorrelationId());
    }
    if (!skipBody) {
      final JsonObject contentJson = new JsonObject();
      if (uploadHostnameOriginPullCertificateOptions.certificate() != null) {
        contentJson.addProperty("certificate", uploadHostnameOriginPullCertificateOptions.certificate());
      }
      if (uploadHostnameOriginPullCertificateOptions.privateKey() != null) {
        contentJson.addProperty("private_key", uploadHostnameOriginPullCertificateOptions.privateKey());
      }
      builder.bodyJson(contentJson);
    }
    ResponseConverter<HostnameOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<HostnameOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Upload Hostname level Authenticated Origin Pull Certificate.
   *
   * Upload a certificate to be used for client authentication on a hostname. 10 hostname certificates per zone are
   * allowed.
   *
   * @return a {@link ServiceCall} with a result of type {@link HostnameOriginPullCertificateResp}
   */
  public ServiceCall<HostnameOriginPullCertificateResp> uploadHostnameOriginPullCertificate() {
    return uploadHostnameOriginPullCertificate(null);
  }

  /**
   * Get a Hostname level Authenticated Origin Pull Certificate.
   *
   * Get the certificate by ID to be used for client authentication on a hostname.
   *
   * @param getHostnameOriginPullCertificateOptions the {@link GetHostnameOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link HostnameOriginPullCertificateResp}
   */
  public ServiceCall<HostnameOriginPullCertificateResp> getHostnameOriginPullCertificate(GetHostnameOriginPullCertificateOptions getHostnameOriginPullCertificateOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(getHostnameOriginPullCertificateOptions,
      "getHostnameOriginPullCertificateOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("cert_identifier", getHostnameOriginPullCertificateOptions.certIdentifier());
    RequestBuilder builder = RequestBuilder.get(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames/certificates/{cert_identifier}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "getHostnameOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (getHostnameOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", getHostnameOriginPullCertificateOptions.xCorrelationId());
    }
    ResponseConverter<HostnameOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<HostnameOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

  /**
   * Delete a Hostname level Authenticated Origin Pull Certificate.
   *
   * Delete the certificate by ID to be used for client authentication on a hostname.
   *
   * @param deleteHostnameOriginPullCertificateOptions the {@link DeleteHostnameOriginPullCertificateOptions} containing the options for the call
   * @return a {@link ServiceCall} with a result of type {@link HostnameOriginPullCertificateResp}
   */
  public ServiceCall<HostnameOriginPullCertificateResp> deleteHostnameOriginPullCertificate(DeleteHostnameOriginPullCertificateOptions deleteHostnameOriginPullCertificateOptions) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(deleteHostnameOriginPullCertificateOptions,
      "deleteHostnameOriginPullCertificateOptions cannot be null");
    Map<String, String> pathParamsMap = new HashMap<String, String>();
    pathParamsMap.put("crn", this.crn);
    pathParamsMap.put("zone_identifier", this.zoneIdentifier);
    pathParamsMap.put("cert_identifier", deleteHostnameOriginPullCertificateOptions.certIdentifier());
    RequestBuilder builder = RequestBuilder.delete(RequestBuilder.resolveRequestUrl(getServiceUrl(), "/v1/{crn}/zones/{zone_identifier}/origin_tls_client_auth/hostnames/certificates/{cert_identifier}", pathParamsMap));
    Map<String, String> sdkHeaders = SdkCommon.getSdkHeaders("authenticated_origin_pull_api", "v1", "deleteHostnameOriginPullCertificate");
    for (Entry<String, String> header : sdkHeaders.entrySet()) {
      builder.header(header.getKey(), header.getValue());
    }
    builder.header("Accept", "application/json");
    if (deleteHostnameOriginPullCertificateOptions.xCorrelationId() != null) {
      builder.header("X-Correlation-ID", deleteHostnameOriginPullCertificateOptions.xCorrelationId());
    }
    ResponseConverter<HostnameOriginPullCertificateResp> responseConverter =
      ResponseConverterUtils.getValue(new com.google.gson.reflect.TypeToken<HostnameOriginPullCertificateResp>() { }.getType());
    return createServiceCall(builder.build(), responseConverter);
  }

}
