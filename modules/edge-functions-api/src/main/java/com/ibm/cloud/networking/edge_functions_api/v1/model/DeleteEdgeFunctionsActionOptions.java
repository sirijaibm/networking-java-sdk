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
 * The deleteEdgeFunctionsAction options.
 */
public class DeleteEdgeFunctionsActionOptions extends GenericModel {

  protected String scriptName;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String scriptName;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing DeleteEdgeFunctionsActionOptions instance.
     *
     * @param deleteEdgeFunctionsActionOptions the instance to initialize the Builder with
     */
    private Builder(DeleteEdgeFunctionsActionOptions deleteEdgeFunctionsActionOptions) {
      this.scriptName = deleteEdgeFunctionsActionOptions.scriptName;
      this.xCorrelationId = deleteEdgeFunctionsActionOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param scriptName the scriptName
     */
    public Builder(String scriptName) {
      this.scriptName = scriptName;
    }

    /**
     * Builds a DeleteEdgeFunctionsActionOptions.
     *
     * @return the new DeleteEdgeFunctionsActionOptions instance
     */
    public DeleteEdgeFunctionsActionOptions build() {
      return new DeleteEdgeFunctionsActionOptions(this);
    }

    /**
     * Set the scriptName.
     *
     * @param scriptName the scriptName
     * @return the DeleteEdgeFunctionsActionOptions builder
     */
    public Builder scriptName(String scriptName) {
      this.scriptName = scriptName;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the DeleteEdgeFunctionsActionOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected DeleteEdgeFunctionsActionOptions() { }

  protected DeleteEdgeFunctionsActionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.scriptName,
      "scriptName cannot be empty");
    scriptName = builder.scriptName;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a DeleteEdgeFunctionsActionOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the scriptName.
   *
   * the edge function action name.
   *
   * @return the scriptName
   */
  public String scriptName() {
    return scriptName;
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

