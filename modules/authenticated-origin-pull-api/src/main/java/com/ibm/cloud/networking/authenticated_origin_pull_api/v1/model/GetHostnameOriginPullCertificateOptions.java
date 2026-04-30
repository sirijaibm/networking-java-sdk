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
 * The getHostnameOriginPullCertificate options.
 */
public class GetHostnameOriginPullCertificateOptions extends GenericModel {

  protected String certIdentifier;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String certIdentifier;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing GetHostnameOriginPullCertificateOptions instance.
     *
     * @param getHostnameOriginPullCertificateOptions the instance to initialize the Builder with
     */
    private Builder(GetHostnameOriginPullCertificateOptions getHostnameOriginPullCertificateOptions) {
      this.certIdentifier = getHostnameOriginPullCertificateOptions.certIdentifier;
      this.xCorrelationId = getHostnameOriginPullCertificateOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param certIdentifier the certIdentifier
     */
    public Builder(String certIdentifier) {
      this.certIdentifier = certIdentifier;
    }

    /**
     * Builds a GetHostnameOriginPullCertificateOptions.
     *
     * @return the new GetHostnameOriginPullCertificateOptions instance
     */
    public GetHostnameOriginPullCertificateOptions build() {
      return new GetHostnameOriginPullCertificateOptions(this);
    }

    /**
     * Set the certIdentifier.
     *
     * @param certIdentifier the certIdentifier
     * @return the GetHostnameOriginPullCertificateOptions builder
     */
    public Builder certIdentifier(String certIdentifier) {
      this.certIdentifier = certIdentifier;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the GetHostnameOriginPullCertificateOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected GetHostnameOriginPullCertificateOptions() { }

  protected GetHostnameOriginPullCertificateOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.certIdentifier,
      "certIdentifier cannot be empty");
    certIdentifier = builder.certIdentifier;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a GetHostnameOriginPullCertificateOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the certIdentifier.
   *
   * cedrtificate identifier.
   *
   * @return the certIdentifier
   */
  public String certIdentifier() {
    return certIdentifier;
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

