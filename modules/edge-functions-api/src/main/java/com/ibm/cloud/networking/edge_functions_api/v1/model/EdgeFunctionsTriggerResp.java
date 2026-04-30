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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * edge function trigger id.
 */
public class EdgeFunctionsTriggerResp extends GenericModel {

  protected String id;
  protected String pattern;
  protected String script;
  @SerializedName("request_limit_fail_open")
  protected Boolean requestLimitFailOpen;

  protected EdgeFunctionsTriggerResp() { }

  /**
   * Gets the id.
   *
   * edge functions trigger identifier tag.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the pattern.
   *
   * a string pattern.
   *
   * @return the pattern
   */
  public String getPattern() {
    return pattern;
  }

  /**
   * Gets the script.
   *
   * Name of the script to apply when the route is matched. The route is skipped when this is blank/missing.
   *
   * @return the script
   */
  public String getScript() {
    return script;
  }

  /**
   * Gets the requestLimitFailOpen.
   *
   * request limit fail open or not.
   *
   * @return the requestLimitFailOpen
   */
  public Boolean isRequestLimitFailOpen() {
    return requestLimitFailOpen;
  }
}

