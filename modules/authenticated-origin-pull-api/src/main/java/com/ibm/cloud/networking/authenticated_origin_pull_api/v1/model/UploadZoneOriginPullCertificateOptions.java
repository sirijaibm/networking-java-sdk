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
 * The uploadZoneOriginPullCertificate options.
 */
public class UploadZoneOriginPullCertificateOptions extends GenericModel {

  protected String certificate;
  protected String privateKey;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String certificate;
    private String privateKey;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing UploadZoneOriginPullCertificateOptions instance.
     *
     * @param uploadZoneOriginPullCertificateOptions the instance to initialize the Builder with
     */
    private Builder(UploadZoneOriginPullCertificateOptions uploadZoneOriginPullCertificateOptions) {
      this.certificate = uploadZoneOriginPullCertificateOptions.certificate;
      this.privateKey = uploadZoneOriginPullCertificateOptions.privateKey;
      this.xCorrelationId = uploadZoneOriginPullCertificateOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a UploadZoneOriginPullCertificateOptions.
     *
     * @return the new UploadZoneOriginPullCertificateOptions instance
     */
    public UploadZoneOriginPullCertificateOptions build() {
      return new UploadZoneOriginPullCertificateOptions(this);
    }

    /**
     * Set the certificate.
     *
     * @param certificate the certificate
     * @return the UploadZoneOriginPullCertificateOptions builder
     */
    public Builder certificate(String certificate) {
      this.certificate = certificate;
      return this;
    }

    /**
     * Set the privateKey.
     *
     * @param privateKey the privateKey
     * @return the UploadZoneOriginPullCertificateOptions builder
     */
    public Builder privateKey(String privateKey) {
      this.privateKey = privateKey;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the UploadZoneOriginPullCertificateOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected UploadZoneOriginPullCertificateOptions() { }

  protected UploadZoneOriginPullCertificateOptions(Builder builder) {
    certificate = builder.certificate;
    privateKey = builder.privateKey;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a UploadZoneOriginPullCertificateOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the certificate.
   *
   * the zone's leaf certificate.
   *
   * @return the certificate
   */
  public String certificate() {
    return certificate;
  }

  /**
   * Gets the privateKey.
   *
   * the zone's private key.
   *
   * @return the privateKey
   */
  public String privateKey() {
    return privateKey;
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

