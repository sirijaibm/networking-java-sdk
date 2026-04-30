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

package com.ibm.cloud.networking.edge_functions_api.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateEdgeFunctionsTrigger options.
 */
public class UpdateEdgeFunctionsTriggerOptions extends GenericModel {

  protected String routeId;
  protected String pattern;
  protected String script;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String routeId;
    private String pattern;
    private String script;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing UpdateEdgeFunctionsTriggerOptions instance.
     *
     * @param updateEdgeFunctionsTriggerOptions the instance to initialize the Builder with
     */
    private Builder(UpdateEdgeFunctionsTriggerOptions updateEdgeFunctionsTriggerOptions) {
      this.routeId = updateEdgeFunctionsTriggerOptions.routeId;
      this.pattern = updateEdgeFunctionsTriggerOptions.pattern;
      this.script = updateEdgeFunctionsTriggerOptions.script;
      this.xCorrelationId = updateEdgeFunctionsTriggerOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param routeId the routeId
     */
    public Builder(String routeId) {
      this.routeId = routeId;
    }

    /**
     * Builds a UpdateEdgeFunctionsTriggerOptions.
     *
     * @return the new UpdateEdgeFunctionsTriggerOptions instance
     */
    public UpdateEdgeFunctionsTriggerOptions build() {
      return new UpdateEdgeFunctionsTriggerOptions(this);
    }

    /**
     * Set the routeId.
     *
     * @param routeId the routeId
     * @return the UpdateEdgeFunctionsTriggerOptions builder
     */
    public Builder routeId(String routeId) {
      this.routeId = routeId;
      return this;
    }

    /**
     * Set the pattern.
     *
     * @param pattern the pattern
     * @return the UpdateEdgeFunctionsTriggerOptions builder
     */
    public Builder pattern(String pattern) {
      this.pattern = pattern;
      return this;
    }

    /**
     * Set the script.
     *
     * @param script the script
     * @return the UpdateEdgeFunctionsTriggerOptions builder
     */
    public Builder script(String script) {
      this.script = script;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the UpdateEdgeFunctionsTriggerOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected UpdateEdgeFunctionsTriggerOptions() { }

  protected UpdateEdgeFunctionsTriggerOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.routeId,
      "routeId cannot be empty");
    routeId = builder.routeId;
    pattern = builder.pattern;
    script = builder.script;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a UpdateEdgeFunctionsTriggerOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the routeId.
   *
   * trigger identifier.
   *
   * @return the routeId
   */
  public String routeId() {
    return routeId;
  }

  /**
   * Gets the pattern.
   *
   * a string pattern.
   *
   * @return the pattern
   */
  public String pattern() {
    return pattern;
  }

  /**
   * Gets the script.
   *
   * Name of the script to apply when the route is matched. The route is skipped when this is blank/missing.
   *
   * @return the script
   */
  public String script() {
    return script;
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

