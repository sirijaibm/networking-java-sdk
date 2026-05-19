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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The getRoutingLatency options.
 */
public class GetRoutingLatencyOptions extends GenericModel {

  protected Long bins;

  /**
   * Builder.
   */
  public static class Builder {
    private Long bins;

    /**
     * Instantiates a new Builder from an existing GetRoutingLatencyOptions instance.
     *
     * @param getRoutingLatencyOptions the instance to initialize the Builder with
     */
    private Builder(GetRoutingLatencyOptions getRoutingLatencyOptions) {
      this.bins = getRoutingLatencyOptions.bins;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a GetRoutingLatencyOptions.
     *
     * @return the new GetRoutingLatencyOptions instance
     */
    public GetRoutingLatencyOptions build() {
      return new GetRoutingLatencyOptions(this);
    }

    /**
     * Set the bins.
     *
     * @param bins the bins
     * @return the GetRoutingLatencyOptions builder
     */
    public Builder bins(long bins) {
      this.bins = bins;
      return this;
    }
  }

  protected GetRoutingLatencyOptions() { }

  protected GetRoutingLatencyOptions(Builder builder) {
    bins = builder.bins;
  }

  /**
   * New builder.
   *
   * @return a GetRoutingLatencyOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the bins.
   *
   * the number of bins.
   *
   * @return the bins
   */
  public Long bins() {
    return bins;
  }
}

