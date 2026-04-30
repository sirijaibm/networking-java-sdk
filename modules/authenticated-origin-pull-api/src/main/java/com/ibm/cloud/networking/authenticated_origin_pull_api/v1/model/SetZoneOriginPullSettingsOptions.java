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
 * The setZoneOriginPullSettings options.
 */
public class SetZoneOriginPullSettingsOptions extends GenericModel {

  protected Boolean enabled;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private Boolean enabled;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing SetZoneOriginPullSettingsOptions instance.
     *
     * @param setZoneOriginPullSettingsOptions the instance to initialize the Builder with
     */
    private Builder(SetZoneOriginPullSettingsOptions setZoneOriginPullSettingsOptions) {
      this.enabled = setZoneOriginPullSettingsOptions.enabled;
      this.xCorrelationId = setZoneOriginPullSettingsOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a SetZoneOriginPullSettingsOptions.
     *
     * @return the new SetZoneOriginPullSettingsOptions instance
     */
    public SetZoneOriginPullSettingsOptions build() {
      return new SetZoneOriginPullSettingsOptions(this);
    }

    /**
     * Set the enabled.
     *
     * @param enabled the enabled
     * @return the SetZoneOriginPullSettingsOptions builder
     */
    public Builder enabled(Boolean enabled) {
      this.enabled = enabled;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the SetZoneOriginPullSettingsOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected SetZoneOriginPullSettingsOptions() { }

  protected SetZoneOriginPullSettingsOptions(Builder builder) {
    enabled = builder.enabled;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a SetZoneOriginPullSettingsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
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

