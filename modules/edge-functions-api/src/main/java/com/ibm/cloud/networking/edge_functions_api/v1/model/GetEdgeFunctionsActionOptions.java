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
 * The getEdgeFunctionsAction options.
 */
public class GetEdgeFunctionsActionOptions extends GenericModel {

  protected String scriptName;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String scriptName;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing GetEdgeFunctionsActionOptions instance.
     *
     * @param getEdgeFunctionsActionOptions the instance to initialize the Builder with
     */
    private Builder(GetEdgeFunctionsActionOptions getEdgeFunctionsActionOptions) {
      this.scriptName = getEdgeFunctionsActionOptions.scriptName;
      this.xCorrelationId = getEdgeFunctionsActionOptions.xCorrelationId;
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
     * Builds a GetEdgeFunctionsActionOptions.
     *
     * @return the new GetEdgeFunctionsActionOptions instance
     */
    public GetEdgeFunctionsActionOptions build() {
      return new GetEdgeFunctionsActionOptions(this);
    }

    /**
     * Set the scriptName.
     *
     * @param scriptName the scriptName
     * @return the GetEdgeFunctionsActionOptions builder
     */
    public Builder scriptName(String scriptName) {
      this.scriptName = scriptName;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the GetEdgeFunctionsActionOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected GetEdgeFunctionsActionOptions() { }

  protected GetEdgeFunctionsActionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.scriptName,
      "scriptName cannot be empty");
    scriptName = builder.scriptName;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a GetEdgeFunctionsActionOptions builder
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

