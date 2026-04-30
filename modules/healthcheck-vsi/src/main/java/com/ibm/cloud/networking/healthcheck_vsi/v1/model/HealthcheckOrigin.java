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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Origin healthy status.
 */
public class HealthcheckOrigin extends GenericModel {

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

  protected String status;
  @SerializedName("health_failure_reason")
  protected String healthFailureReason;

  protected HealthcheckOrigin() { }

  /**
   * Gets the status.
   *
   * healthcheck status.
   *
   * @return the status
   */
  public String getStatus() {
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
  public String getHealthFailureReason() {
    return healthFailureReason;
  }
}

