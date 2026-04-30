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

package com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * hostname-level authenticated origin pull settings request.
 */
public class HostnameOriginPullSettings extends GenericModel {

  protected String hostname;
  @SerializedName("cert_id")
  protected String certId;
  protected Boolean enabled;

  /**
   * Builder.
   */
  public static class Builder {
    private String hostname;
    private String certId;
    private Boolean enabled;

    /**
     * Instantiates a new Builder from an existing HostnameOriginPullSettings instance.
     *
     * @param hostnameOriginPullSettings the instance to initialize the Builder with
     */
    private Builder(HostnameOriginPullSettings hostnameOriginPullSettings) {
      this.hostname = hostnameOriginPullSettings.hostname;
      this.certId = hostnameOriginPullSettings.certId;
      this.enabled = hostnameOriginPullSettings.enabled;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param hostname the hostname
     * @param certId the certId
     * @param enabled the enabled
     */
    public Builder(String hostname, String certId, Boolean enabled) {
      this.hostname = hostname;
      this.certId = certId;
      this.enabled = enabled;
    }

    /**
     * Builds a HostnameOriginPullSettings.
     *
     * @return the new HostnameOriginPullSettings instance
     */
    public HostnameOriginPullSettings build() {
      return new HostnameOriginPullSettings(this);
    }

    /**
     * Set the hostname.
     *
     * @param hostname the hostname
     * @return the HostnameOriginPullSettings builder
     */
    public Builder hostname(String hostname) {
      this.hostname = hostname;
      return this;
    }

    /**
     * Set the certId.
     *
     * @param certId the certId
     * @return the HostnameOriginPullSettings builder
     */
    public Builder certId(String certId) {
      this.certId = certId;
      return this;
    }

    /**
     * Set the enabled.
     *
     * @param enabled the enabled
     * @return the HostnameOriginPullSettings builder
     */
    public Builder enabled(Boolean enabled) {
      this.enabled = enabled;
      return this;
    }
  }

  protected HostnameOriginPullSettings() { }

  protected HostnameOriginPullSettings(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.hostname,
      "hostname cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.certId,
      "certId cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.enabled,
      "enabled cannot be null");
    hostname = builder.hostname;
    certId = builder.certId;
    enabled = builder.enabled;
  }

  /**
   * New builder.
   *
   * @return a HostnameOriginPullSettings builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the hostname.
   *
   * the hostname on the origin for which the client certificate uploaded will be used.
   *
   * @return the hostname
   */
  public String hostname() {
    return hostname;
  }

  /**
   * Gets the certId.
   *
   * certificate identifier tag.
   *
   * @return the certId
   */
  public String certId() {
    return certId;
  }

  /**
   * Gets the enabled.
   *
   * enabled.
   *
   * @return the enabled
   */
  public Boolean enabled() {
    return enabled;
  }
}

