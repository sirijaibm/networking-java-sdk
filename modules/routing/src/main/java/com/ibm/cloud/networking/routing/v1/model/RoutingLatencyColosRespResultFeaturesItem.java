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

package com.ibm.cloud.networking.routing.v1.model;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * RoutingLatencyColosRespResultFeaturesItem.
 */
public class RoutingLatencyColosRespResultFeaturesItem extends GenericModel {

  protected String code;
  @SerializedName("smart_routing_req_count")
  protected Long smartRoutingReqCount;
  @SerializedName("pct_avg_change")
  protected Double pctAvgChange;
  @SerializedName("no_smart_routing_avg")
  protected Double noSmartRoutingAvg;
  @SerializedName("smart_routing_avg")
  protected Double smartRoutingAvg;
  protected RoutingLatencyColosRespResultFeaturesItemGeometry geometry;

  protected RoutingLatencyColosRespResultFeaturesItem() { }

  /**
   * Gets the code.
   *
   * code.
   *
   * @return the code
   */
  public String getCode() {
    return code;
  }

  /**
   * Gets the smartRoutingReqCount.
   *
   * routing request count.
   *
   * @return the smartRoutingReqCount
   */
  public Long getSmartRoutingReqCount() {
    return smartRoutingReqCount;
  }

  /**
   * Gets the pctAvgChange.
   *
   * pct avg change.
   *
   * @return the pctAvgChange
   */
  public Double getPctAvgChange() {
    return pctAvgChange;
  }

  /**
   * Gets the noSmartRoutingAvg.
   *
   * no smart routing avg.
   *
   * @return the noSmartRoutingAvg
   */
  public Double getNoSmartRoutingAvg() {
    return noSmartRoutingAvg;
  }

  /**
   * Gets the smartRoutingAvg.
   *
   * no smart routing avg.
   *
   * @return the smartRoutingAvg
   */
  public Double getSmartRoutingAvg() {
    return smartRoutingAvg;
  }

  /**
   * Gets the geometry.
   *
   * geometry.
   *
   * @return the geometry
   */
  public RoutingLatencyColosRespResultFeaturesItemGeometry getGeometry() {
    return geometry;
  }
}

