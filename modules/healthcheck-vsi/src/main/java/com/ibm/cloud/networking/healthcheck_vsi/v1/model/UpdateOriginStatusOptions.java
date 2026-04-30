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

package com.ibm.cloud.networking.healthcheck_vsi.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateOriginStatus options.
 */
public class UpdateOriginStatusOptions extends GenericModel {

  /**
   * healthcheck status.
   */
  public interface Status {
    /** UP. */
    String UP = "UP";
    /** DOWN. */
    String DOWN = "DOWN";
  }

  /**
   * healthcheck failure reason code (TODO - may add other codes in future), 'SUCCESS' is the only reason code
   * applicable to status 'UP'.
   */
  public interface HealthFailureReason {
    /** SUCCESS. */
    String SUCCESS = "SUCCESS";
    /** L3_UNREACHABLE. */
    String L3_UNREACHABLE = "L3_UNREACHABLE";
    /** TCP_CONNECTION_TIMEOUT. */
    String TCP_CONNECTION_TIMEOUT = "TCP_CONNECTION_TIMEOUT";
    /** TCP_CONNECTION_RESET. */
    String TCP_CONNECTION_RESET = "TCP_CONNECTION_RESET";
    /** HTTP_RESPONSE_CODE_MISMATCH. */
    String HTTP_RESPONSE_CODE_MISMATCH = "HTTP_RESPONSE_CODE_MISMATCH";
    /** HTTP_RESPONSE_BODY_UNEXPECTED. */
    String HTTP_RESPONSE_BODY_UNEXPECTED = "HTTP_RESPONSE_BODY_UNEXPECTED";
    /** HTTP_REDIRECTION_FAILURE. */
    String HTTP_REDIRECTION_FAILURE = "HTTP_REDIRECTION_FAILURE";
    /** HTTP_REQUEST_TIMEOUT. */
    String HTTP_REQUEST_TIMEOUT = "HTTP_REQUEST_TIMEOUT";
    /** HTTPS_INSECURE_SSL. */
    String HTTPS_INSECURE_SSL = "HTTPS_INSECURE_SSL";
  }

  protected String vsiDocId;
  protected String originDocId;
  protected String status;
  protected String healthFailureReason;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String vsiDocId;
    private String originDocId;
    private String status;
    private String healthFailureReason;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing UpdateOriginStatusOptions instance.
     *
     * @param updateOriginStatusOptions the instance to initialize the Builder with
     */
    private Builder(UpdateOriginStatusOptions updateOriginStatusOptions) {
      this.vsiDocId = updateOriginStatusOptions.vsiDocId;
      this.originDocId = updateOriginStatusOptions.originDocId;
      this.status = updateOriginStatusOptions.status;
      this.healthFailureReason = updateOriginStatusOptions.healthFailureReason;
      this.xCorrelationId = updateOriginStatusOptions.xCorrelationId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param vsiDocId the vsiDocId
     * @param originDocId the originDocId
     */
    public Builder(String vsiDocId, String originDocId) {
      this.vsiDocId = vsiDocId;
      this.originDocId = originDocId;
    }

    /**
     * Builds a UpdateOriginStatusOptions.
     *
     * @return the new UpdateOriginStatusOptions instance
     */
    public UpdateOriginStatusOptions build() {
      return new UpdateOriginStatusOptions(this);
    }

    /**
     * Set the vsiDocId.
     *
     * @param vsiDocId the vsiDocId
     * @return the UpdateOriginStatusOptions builder
     */
    public Builder vsiDocId(String vsiDocId) {
      this.vsiDocId = vsiDocId;
      return this;
    }

    /**
     * Set the originDocId.
     *
     * @param originDocId the originDocId
     * @return the UpdateOriginStatusOptions builder
     */
    public Builder originDocId(String originDocId) {
      this.originDocId = originDocId;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the UpdateOriginStatusOptions builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the healthFailureReason.
     *
     * @param healthFailureReason the healthFailureReason
     * @return the UpdateOriginStatusOptions builder
     */
    public Builder healthFailureReason(String healthFailureReason) {
      this.healthFailureReason = healthFailureReason;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the UpdateOriginStatusOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected UpdateOriginStatusOptions() { }

  protected UpdateOriginStatusOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.vsiDocId,
      "vsiDocId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.originDocId,
      "originDocId cannot be empty");
    vsiDocId = builder.vsiDocId;
    originDocId = builder.originDocId;
    status = builder.status;
    healthFailureReason = builder.healthFailureReason;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a UpdateOriginStatusOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the vsiDocId.
   *
   * The healthcheck VSI document ID.
   *
   * @return the vsiDocId
   */
  public String vsiDocId() {
    return vsiDocId;
  }

  /**
   * Gets the originDocId.
   *
   * Origin document ID.
   *
   * @return the originDocId
   */
  public String originDocId() {
    return originDocId;
  }

  /**
   * Gets the status.
   *
   * healthcheck status.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the healthFailureReason.
   *
   * healthcheck failure reason code (TODO - may add other codes in future), 'SUCCESS' is the only reason code
   * applicable to status 'UP'.
   *
   * @return the healthFailureReason
   */
  public String healthFailureReason() {
    return healthFailureReason;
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

