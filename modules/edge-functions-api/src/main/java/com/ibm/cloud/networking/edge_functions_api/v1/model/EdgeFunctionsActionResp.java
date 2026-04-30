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

import java.util.Date;
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * edge function script.
 */
public class EdgeFunctionsActionResp extends GenericModel {

  protected String script;
  protected String etag;
  protected List<String> handlers;
  @SerializedName("modified_on")
  protected Date modifiedOn;
  @SerializedName("created_on")
  protected Date createdOn;
  protected List<EdgeFunctionsTriggerResp> routes;

  protected EdgeFunctionsActionResp() { }

  /**
   * Gets the script.
   *
   * Raw script content, as a string.
   *
   * @return the script
   */
  public String getScript() {
    return script;
  }

  /**
   * Gets the etag.
   *
   * Hashed script content, can be used in a If-None-Match header when updating.
   *
   * @return the etag
   */
  public String getEtag() {
    return etag;
  }

  /**
   * Gets the handlers.
   *
   * handlers.
   *
   * @return the handlers
   */
  public List<String> getHandlers() {
    return handlers;
  }

  /**
   * Gets the modifiedOn.
   *
   * The time when the script was last modified.
   *
   * @return the modifiedOn
   */
  public Date getModifiedOn() {
    return modifiedOn;
  }

  /**
   * Gets the createdOn.
   *
   * The time when the script was last created.
   *
   * @return the createdOn
   */
  public Date getCreatedOn() {
    return createdOn;
  }

  /**
   * Gets the routes.
   *
   * An array with items in the list response.
   *
   * @return the routes
   */
  public List<EdgeFunctionsTriggerResp> getRoutes() {
    return routes;
  }
}

