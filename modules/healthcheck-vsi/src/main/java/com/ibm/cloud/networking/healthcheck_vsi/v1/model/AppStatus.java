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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Application status.
 */
public class AppStatus extends GenericModel {

  /**
   * The type of the application.
   */
  public interface Application {
    /** custom-resolver. */
    String CUSTOM_RESOLVER = "custom-resolver";
  }

  protected String application;
  protected Boolean health;
  @SerializedName("subnet_crn")
  protected String subnetCrn;

  /**
   * Builder.
   */
  public static class Builder {
    private String application;
    private Boolean health;
    private String subnetCrn;

    /**
     * Instantiates a new Builder from an existing AppStatus instance.
     *
     * @param appStatus the instance to initialize the Builder with
     */
    private Builder(AppStatus appStatus) {
      this.application = appStatus.application;
      this.health = appStatus.health;
      this.subnetCrn = appStatus.subnetCrn;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param application the application
     * @param health the health
     * @param subnetCrn the subnetCrn
     */
    public Builder(String application, Boolean health, String subnetCrn) {
      this.application = application;
      this.health = health;
      this.subnetCrn = subnetCrn;
    }

    /**
     * Builds a AppStatus.
     *
     * @return the new AppStatus instance
     */
    public AppStatus build() {
      return new AppStatus(this);
    }

    /**
     * Set the application.
     *
     * @param application the application
     * @return the AppStatus builder
     */
    public Builder application(String application) {
      this.application = application;
      return this;
    }

    /**
     * Set the health.
     *
     * @param health the health
     * @return the AppStatus builder
     */
    public Builder health(Boolean health) {
      this.health = health;
      return this;
    }

    /**
     * Set the subnetCrn.
     *
     * @param subnetCrn the subnetCrn
     * @return the AppStatus builder
     */
    public Builder subnetCrn(String subnetCrn) {
      this.subnetCrn = subnetCrn;
      return this;
    }
  }

  protected AppStatus() { }

  protected AppStatus(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.application,
      "application cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.health,
      "health cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.subnetCrn,
      "subnetCrn cannot be null");
    application = builder.application;
    health = builder.health;
    subnetCrn = builder.subnetCrn;
  }

  /**
   * New builder.
   *
   * @return a AppStatus builder
   */
  public Builder newBuilder() {
    return new Builder(this);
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
}

