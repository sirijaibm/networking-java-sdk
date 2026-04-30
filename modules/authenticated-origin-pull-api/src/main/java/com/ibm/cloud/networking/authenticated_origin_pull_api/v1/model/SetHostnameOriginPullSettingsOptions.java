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

import java.util.ArrayList;
import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The setHostnameOriginPullSettings options.
 */
public class SetHostnameOriginPullSettingsOptions extends GenericModel {

  protected List<HostnameOriginPullSettings> config;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private List<HostnameOriginPullSettings> config;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing SetHostnameOriginPullSettingsOptions instance.
     *
     * @param setHostnameOriginPullSettingsOptions the instance to initialize the Builder with
     */
    private Builder(SetHostnameOriginPullSettingsOptions setHostnameOriginPullSettingsOptions) {
      this.config = setHostnameOriginPullSettingsOptions.config;
      this.xCorrelationId = setHostnameOriginPullSettingsOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a SetHostnameOriginPullSettingsOptions.
     *
     * @return the new SetHostnameOriginPullSettingsOptions instance
     */
    public SetHostnameOriginPullSettingsOptions build() {
      return new SetHostnameOriginPullSettingsOptions(this);
    }

    /**
     * Adds a new element to config.
     *
     * @param config the new element to be added
     * @return the SetHostnameOriginPullSettingsOptions builder
     */
    public Builder addConfig(HostnameOriginPullSettings config) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(config,
        "config cannot be null");
      if (this.config == null) {
        this.config = new ArrayList<HostnameOriginPullSettings>();
      }
      this.config.add(config);
      return this;
    }

    /**
     * Set the config.
     * Existing config will be replaced.
     *
     * @param config the config
     * @return the SetHostnameOriginPullSettingsOptions builder
     */
    public Builder config(List<HostnameOriginPullSettings> config) {
      this.config = config;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the SetHostnameOriginPullSettingsOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected SetHostnameOriginPullSettingsOptions() { }

  protected SetHostnameOriginPullSettingsOptions(Builder builder) {
    config = builder.config;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a SetHostnameOriginPullSettingsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the config.
   *
   * An array with items in the settings request.
   *
   * @return the config
   */
  public List<HostnameOriginPullSettings> config() {
    return config;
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

