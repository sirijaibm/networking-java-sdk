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

import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * date.
 */
public class RoutingLatencyRespResultData extends GenericModel {

  protected List<String> lable;
  protected List<Long> counts;
  protected List<Long> averages;

  protected RoutingLatencyRespResultData() { }

  /**
   * Gets the lable.
   *
   * lable.
   *
   * @return the lable
   */
  public List<String> getLable() {
    return lable;
  }

  /**
   * Gets the counts.
   *
   * counts.
   *
   * @return the counts
   */
  public List<Long> getCounts() {
    return counts;
  }

  /**
   * Gets the averages.
   *
   * averages.
   *
   * @return the averages
   */
  public List<Long> getAverages() {
    return averages;
  }
}

