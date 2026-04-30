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

package com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The listZoneOriginPullCertificates options.
 */
public class ListZoneOriginPullCertificatesOptions extends GenericModel {

  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing ListZoneOriginPullCertificatesOptions instance.
     *
     * @param listZoneOriginPullCertificatesOptions the instance to initialize the Builder with
     */
    private Builder(ListZoneOriginPullCertificatesOptions listZoneOriginPullCertificatesOptions) {
      this.xCorrelationId = listZoneOriginPullCertificatesOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a ListZoneOriginPullCertificatesOptions.
     *
     * @return the new ListZoneOriginPullCertificatesOptions instance
     */
    public ListZoneOriginPullCertificatesOptions build() {
      return new ListZoneOriginPullCertificatesOptions(this);
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the ListZoneOriginPullCertificatesOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected ListZoneOriginPullCertificatesOptions() { }

  protected ListZoneOriginPullCertificatesOptions(Builder builder) {
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a ListZoneOriginPullCertificatesOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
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

