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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The getHostnameOriginPullSettings options.
 */
public class GetHostnameOriginPullSettingsOptions extends GenericModel {

  protected String hostname;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String hostname;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing GetHostnameOriginPullSettingsOptions instance.
     *
     * @param getHostnameOriginPullSettingsOptions the instance to initialize the Builder with
     */
    private Builder(GetHostnameOriginPullSettingsOptions getHostnameOriginPullSettingsOptions) {
      this.hostname = getHostnameOriginPullSettingsOptions.hostname;
      this.xCorrelationId = getHostnameOriginPullSettingsOptions.xCorrelationId;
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
     */
    public Builder(String hostname) {
      this.hostname = hostname;
    }

    /**
     * Builds a GetHostnameOriginPullSettingsOptions.
     *
     * @return the new GetHostnameOriginPullSettingsOptions instance
     */
    public GetHostnameOriginPullSettingsOptions build() {
      return new GetHostnameOriginPullSettingsOptions(this);
    }

    /**
     * Set the hostname.
     *
     * @param hostname the hostname
     * @return the GetHostnameOriginPullSettingsOptions builder
     */
    public Builder hostname(String hostname) {
      this.hostname = hostname;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the GetHostnameOriginPullSettingsOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected GetHostnameOriginPullSettingsOptions() { }

  protected GetHostnameOriginPullSettingsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.hostname,
      "hostname cannot be empty");
    hostname = builder.hostname;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a GetHostnameOriginPullSettingsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the hostname.
   *
   * the hostname on the origin for which the client certificate associate.
   *
   * @return the hostname
   */
  public String hostname() {
    return hostname;
  }

  /**
   * Gets the xCorrelationId.
   *
   * Uniquely identifying a request.
   *
   * @return the xCorrelationId
   */
  public String xCorrelationId() {
    return xCorrelationId;
  }
}

