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

package com.ibm.cloud.networking.bot_management.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateBotManagement options.
 */
public class UpdateBotManagementOptions extends GenericModel {

  protected Boolean fightMode;
  protected Boolean sessionScore;
  protected Boolean enableJs;
  protected Boolean authIdLogging;
  protected Boolean useLatestModel;

  /**
   * Builder.
   */
  public static class Builder {
    private Boolean fightMode;
    private Boolean sessionScore;
    private Boolean enableJs;
    private Boolean authIdLogging;
    private Boolean useLatestModel;

    /**
     * Instantiates a new Builder from an existing UpdateBotManagementOptions instance.
     *
     * @param updateBotManagementOptions the instance to initialize the Builder with
     */
    private Builder(UpdateBotManagementOptions updateBotManagementOptions) {
      this.fightMode = updateBotManagementOptions.fightMode;
      this.sessionScore = updateBotManagementOptions.sessionScore;
      this.enableJs = updateBotManagementOptions.enableJs;
      this.authIdLogging = updateBotManagementOptions.authIdLogging;
      this.useLatestModel = updateBotManagementOptions.useLatestModel;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a UpdateBotManagementOptions.
     *
     * @return the new UpdateBotManagementOptions instance
     */
    public UpdateBotManagementOptions build() {
      return new UpdateBotManagementOptions(this);
    }

    /**
     * Set the fightMode.
     *
     * @param fightMode the fightMode
     * @return the UpdateBotManagementOptions builder
     */
    public Builder fightMode(Boolean fightMode) {
      this.fightMode = fightMode;
      return this;
    }

    /**
     * Set the sessionScore.
     *
     * @param sessionScore the sessionScore
     * @return the UpdateBotManagementOptions builder
     */
    public Builder sessionScore(Boolean sessionScore) {
      this.sessionScore = sessionScore;
      return this;
    }

    /**
     * Set the enableJs.
     *
     * @param enableJs the enableJs
     * @return the UpdateBotManagementOptions builder
     */
    public Builder enableJs(Boolean enableJs) {
      this.enableJs = enableJs;
      return this;
    }

    /**
     * Set the authIdLogging.
     *
     * @param authIdLogging the authIdLogging
     * @return the UpdateBotManagementOptions builder
     */
    public Builder authIdLogging(Boolean authIdLogging) {
      this.authIdLogging = authIdLogging;
      return this;
    }

    /**
     * Set the useLatestModel.
     *
     * @param useLatestModel the useLatestModel
     * @return the UpdateBotManagementOptions builder
     */
    public Builder useLatestModel(Boolean useLatestModel) {
      this.useLatestModel = useLatestModel;
      return this;
    }
  }

  protected UpdateBotManagementOptions() { }

  protected UpdateBotManagementOptions(Builder builder) {
    fightMode = builder.fightMode;
    sessionScore = builder.sessionScore;
    enableJs = builder.enableJs;
    authIdLogging = builder.authIdLogging;
    useLatestModel = builder.useLatestModel;
  }

  /**
   * New builder.
   *
   * @return a UpdateBotManagementOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the fightMode.
   *
   * @return the fightMode
   */
  public Boolean fightMode() {
    return fightMode;
  }

  /**
   * Gets the sessionScore.
   *
   * @return the sessionScore
   */
  public Boolean sessionScore() {
    return sessionScore;
  }

  /**
   * Gets the enableJs.
   *
   * @return the enableJs
   */
  public Boolean enableJs() {
    return enableJs;
  }

  /**
   * Gets the authIdLogging.
   *
   * @return the authIdLogging
   */
  public Boolean authIdLogging() {
    return authIdLogging;
  }

  /**
   * Gets the useLatestModel.
   *
   * @return the useLatestModel
   */
  public Boolean useLatestModel() {
    return useLatestModel;
  }
}

