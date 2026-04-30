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

package com.ibm.cloud.networking.healthcheck_vsi.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateAppStatus options.
 */
public class UpdateAppStatusOptions extends GenericModel {

  /**
   * The type of the application.
   */
  public interface Application {
    /** custom-resolver. */
    String CUSTOM_RESOLVER = "custom-resolver";
  }

  protected String vsiDocId;
  protected String application;
  protected Boolean health;
  protected String subnetCrn;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String vsiDocId;
    private String application;
    private Boolean health;
    private String subnetCrn;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing UpdateAppStatusOptions instance.
     *
     * @param updateAppStatusOptions the instance to initialize the Builder with
     */
    private Builder(UpdateAppStatusOptions updateAppStatusOptions) {
      this.vsiDocId = updateAppStatusOptions.vsiDocId;
      this.application = updateAppStatusOptions.application;
      this.health = updateAppStatusOptions.health;
      this.subnetCrn = updateAppStatusOptions.subnetCrn;
      this.xCorrelationId = updateAppStatusOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param vsiDocId the vsiDocId
     */
    public Builder(String vsiDocId) {
      this.vsiDocId = vsiDocId;
    }

    /**
     * Builds a UpdateAppStatusOptions.
     *
     * @return the new UpdateAppStatusOptions instance
     */
    public UpdateAppStatusOptions build() {
      return new UpdateAppStatusOptions(this);
    }

    /**
     * Set the vsiDocId.
     *
     * @param vsiDocId the vsiDocId
     * @return the UpdateAppStatusOptions builder
     */
    public Builder vsiDocId(String vsiDocId) {
      this.vsiDocId = vsiDocId;
      return this;
    }

    /**
     * Set the application.
     *
     * @param application the application
     * @return the UpdateAppStatusOptions builder
     */
    public Builder application(String application) {
      this.application = application;
      return this;
    }

    /**
     * Set the health.
     *
     * @param health the health
     * @return the UpdateAppStatusOptions builder
     */
    public Builder health(Boolean health) {
      this.health = health;
      return this;
    }

    /**
     * Set the subnetCrn.
     *
     * @param subnetCrn the subnetCrn
     * @return the UpdateAppStatusOptions builder
     */
    public Builder subnetCrn(String subnetCrn) {
      this.subnetCrn = subnetCrn;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the UpdateAppStatusOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }

    /**
     * Set the appStatus.
     *
     * @param appStatus the appStatus
     * @return the UpdateAppStatusOptions builder
     */
    public Builder appStatus(AppStatus appStatus) {
      this.application = appStatus.application();
      this.health = appStatus.health();
      this.subnetCrn = appStatus.subnetCrn();
      return this;
    }
  }

  protected UpdateAppStatusOptions() { }

  protected UpdateAppStatusOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.vsiDocId,
      "vsiDocId cannot be empty");
    vsiDocId = builder.vsiDocId;
    application = builder.application;
    health = builder.health;
    subnetCrn = builder.subnetCrn;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a UpdateAppStatusOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the vsiDocId.
   *
   * The healthcheck VSI document ID.
   *
   * @return the vsiDocId
   */
  public String vsiDocId() {
    return vsiDocId;
  }

  /**
   * Gets the application.
   *
   * The type of the application.
   *
   * @return the application
   */
  public String application() {
    return application;
  }

  /**
   * Gets the health.
   *
   * Whether the application is healthy.
   *
   * @return the health
   */
  public Boolean health() {
    return health;
  }

  /**
   * Gets the subnetCrn.
   *
   * The customer subnet CRN of the VSI that the application resides in.
   *
   * @return the subnetCrn
   */
  public String subnetCrn() {
    return subnetCrn;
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

