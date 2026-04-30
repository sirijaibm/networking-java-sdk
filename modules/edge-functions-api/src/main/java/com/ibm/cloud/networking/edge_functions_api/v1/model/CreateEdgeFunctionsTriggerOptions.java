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
 * The createEdgeFunctionsTrigger options.
 */
public class CreateEdgeFunctionsTriggerOptions extends GenericModel {

  protected String pattern;
  protected String script;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String pattern;
    private String script;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing CreateEdgeFunctionsTriggerOptions instance.
     *
     * @param createEdgeFunctionsTriggerOptions the instance to initialize the Builder with
     */
    private Builder(CreateEdgeFunctionsTriggerOptions createEdgeFunctionsTriggerOptions) {
      this.pattern = createEdgeFunctionsTriggerOptions.pattern;
      this.script = createEdgeFunctionsTriggerOptions.script;
      this.xCorrelationId = createEdgeFunctionsTriggerOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a CreateEdgeFunctionsTriggerOptions.
     *
     * @return the new CreateEdgeFunctionsTriggerOptions instance
     */
    public CreateEdgeFunctionsTriggerOptions build() {
      return new CreateEdgeFunctionsTriggerOptions(this);
    }

    /**
     * Set the pattern.
     *
     * @param pattern the pattern
     * @return the CreateEdgeFunctionsTriggerOptions builder
     */
    public Builder pattern(String pattern) {
      this.pattern = pattern;
      return this;
    }

    /**
     * Set the script.
     *
     * @param script the script
     * @return the CreateEdgeFunctionsTriggerOptions builder
     */
    public Builder script(String script) {
      this.script = script;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the CreateEdgeFunctionsTriggerOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected CreateEdgeFunctionsTriggerOptions() { }

  protected CreateEdgeFunctionsTriggerOptions(Builder builder) {
    pattern = builder.pattern;
    script = builder.script;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a CreateEdgeFunctionsTriggerOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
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

