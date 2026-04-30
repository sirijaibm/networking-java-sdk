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
 * The deleteEdgeFunctionsTrigger options.
 */
public class DeleteEdgeFunctionsTriggerOptions extends GenericModel {

  protected String routeId;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String routeId;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing DeleteEdgeFunctionsTriggerOptions instance.
     *
     * @param deleteEdgeFunctionsTriggerOptions the instance to initialize the Builder with
     */
    private Builder(DeleteEdgeFunctionsTriggerOptions deleteEdgeFunctionsTriggerOptions) {
      this.routeId = deleteEdgeFunctionsTriggerOptions.routeId;
      this.xCorrelationId = deleteEdgeFunctionsTriggerOptions.xCorrelationId;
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
     * Builds a DeleteEdgeFunctionsTriggerOptions.
     *
     * @return the new DeleteEdgeFunctionsTriggerOptions instance
     */
    public DeleteEdgeFunctionsTriggerOptions build() {
      return new DeleteEdgeFunctionsTriggerOptions(this);
    }

    /**
     * Set the routeId.
     *
     * @param routeId the routeId
     * @return the DeleteEdgeFunctionsTriggerOptions builder
     */
    public Builder routeId(String routeId) {
      this.routeId = routeId;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the DeleteEdgeFunctionsTriggerOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected DeleteEdgeFunctionsTriggerOptions() { }

  protected DeleteEdgeFunctionsTriggerOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.routeId,
      "routeId cannot be empty");
    routeId = builder.routeId;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a DeleteEdgeFunctionsTriggerOptions builder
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

