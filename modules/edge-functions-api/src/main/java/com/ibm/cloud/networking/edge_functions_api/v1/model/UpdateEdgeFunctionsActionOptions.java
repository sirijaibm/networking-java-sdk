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

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateEdgeFunctionsAction options.
 */
public class UpdateEdgeFunctionsActionOptions extends GenericModel {

  protected String scriptName;
  protected InputStream edgeFunctionsAction;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String scriptName;
    private InputStream edgeFunctionsAction;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing UpdateEdgeFunctionsActionOptions instance.
     *
     * @param updateEdgeFunctionsActionOptions the instance to initialize the Builder with
     */
    private Builder(UpdateEdgeFunctionsActionOptions updateEdgeFunctionsActionOptions) {
      this.scriptName = updateEdgeFunctionsActionOptions.scriptName;
      this.edgeFunctionsAction = updateEdgeFunctionsActionOptions.edgeFunctionsAction;
      this.xCorrelationId = updateEdgeFunctionsActionOptions.xCorrelationId;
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
     * Builds a UpdateEdgeFunctionsActionOptions.
     *
     * @return the new UpdateEdgeFunctionsActionOptions instance
     */
    public UpdateEdgeFunctionsActionOptions build() {
      return new UpdateEdgeFunctionsActionOptions(this);
    }

    /**
     * Set the scriptName.
     *
     * @param scriptName the scriptName
     * @return the UpdateEdgeFunctionsActionOptions builder
     */
    public Builder scriptName(String scriptName) {
      this.scriptName = scriptName;
      return this;
    }

    /**
     * Set the edgeFunctionsAction.
     *
     * @param edgeFunctionsAction the edgeFunctionsAction
     * @return the UpdateEdgeFunctionsActionOptions builder
     */
    public Builder edgeFunctionsAction(InputStream edgeFunctionsAction) {
      this.edgeFunctionsAction = edgeFunctionsAction;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the UpdateEdgeFunctionsActionOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }

    /**
     * Set the edgeFunctionsAction.
     *
     * @param edgeFunctionsAction the edgeFunctionsAction
     * @return the UpdateEdgeFunctionsActionOptions builder
     *
     * @throws FileNotFoundException if the file could not be found
     */
    public Builder edgeFunctionsAction(File edgeFunctionsAction) throws FileNotFoundException {
      this.edgeFunctionsAction = new FileInputStream(edgeFunctionsAction);
      return this;
    }
  }

  protected UpdateEdgeFunctionsActionOptions() { }

  protected UpdateEdgeFunctionsActionOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.scriptName,
      "scriptName cannot be empty");
    scriptName = builder.scriptName;
    edgeFunctionsAction = builder.edgeFunctionsAction;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a UpdateEdgeFunctionsActionOptions builder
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
   * Gets the edgeFunctionsAction.
   *
   * upload or replace an edge functions action.
   *
   * @return the edgeFunctionsAction
   */
  public InputStream edgeFunctionsAction() {
    return edgeFunctionsAction;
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

