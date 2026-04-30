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
 * The listAllPerHostnameAuthenticatedOriginPullCertificates options.
 */
public class ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions extends GenericModel {

  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions instance.
     *
     * @param listAllPerHostnameAuthenticatedOriginPullCertificatesOptions the instance to initialize the Builder with
     */
    private Builder(ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions listAllPerHostnameAuthenticatedOriginPullCertificatesOptions) {
      this.xCorrelationId = listAllPerHostnameAuthenticatedOriginPullCertificatesOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions.
     *
     * @return the new ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions instance
     */
    public ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions build() {
      return new ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions(this);
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions() { }

  protected ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions(Builder builder) {
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions builder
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

