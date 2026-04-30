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

import java.util.Date;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * hostname level authenticated origin pull settings response.
 */
public class HostnameSettingsResp extends GenericModel {

  protected String hostname;
  @SerializedName("cert_id")
  protected String certId;
  protected Boolean enabled;
  protected String status;
  @SerializedName("created_at")
  protected Date createdAt;
  @SerializedName("updated_at")
  protected Date updatedAt;
  @SerializedName("cert_status")
  protected String certStatus;
  protected String issuer;
  protected String signature;
  @SerializedName("serial_number")
  protected String serialNumber;
  protected String certificate;
  @SerializedName("cert_uploaded_on")
  protected Date certUploadedOn;
  @SerializedName("cert_updated_at")
  protected Date certUpdatedAt;
  @SerializedName("expires_on")
  protected Date expiresOn;

  protected HostnameSettingsResp() { }

  /**
   * Gets the hostname.
   *
   * the hostname on the origin for which the client certificate uploaded will be used.
   *
   * @return the hostname
   */
  public String getHostname() {
    return hostname;
  }

  /**
   * Gets the certId.
   *
   * certificate identifier tag.
   *
   * @return the certId
   */
  public String getCertId() {
    return certId;
  }

  /**
   * Gets the enabled.
   *
   * enabled.
   *
   * @return the enabled
   */
  public Boolean isEnabled() {
    return enabled;
  }

  /**
   * Gets the status.
   *
   * status of the certificate activation.
   *
   * @return the status
   */
  public String getStatus() {
    return status;
  }

  /**
   * Gets the createdAt.
   *
   * the time when the certificate was created.
   *
   * @return the createdAt
   */
  public Date getCreatedAt() {
    return createdAt;
  }

  /**
   * Gets the updatedAt.
   *
   * the time when the certificate was updated.
   *
   * @return the updatedAt
   */
  public Date getUpdatedAt() {
    return updatedAt;
  }

  /**
   * Gets the certStatus.
   *
   * status of the certificate or the association.
   *
   * @return the certStatus
   */
  public String getCertStatus() {
    return certStatus;
  }

  /**
   * Gets the issuer.
   *
   * the certificate authority that issued the certificate.
   *
   * @return the issuer
   */
  public String getIssuer() {
    return issuer;
  }

  /**
   * Gets the signature.
   *
   * the type of hash used for the certificate.
   *
   * @return the signature
   */
  public String getSignature() {
    return signature;
  }

  /**
   * Gets the serialNumber.
   *
   * the serial number on the uploaded certificate.
   *
   * @return the serialNumber
   */
  public String getSerialNumber() {
    return serialNumber;
  }

  /**
   * Gets the certificate.
   *
   * the zone's leaf certificate.
   *
   * @return the certificate
   */
  public String getCertificate() {
    return certificate;
  }

  /**
   * Gets the certUploadedOn.
   *
   * the time the certificate was uploaded.
   *
   * @return the certUploadedOn
   */
  public Date getCertUploadedOn() {
    return certUploadedOn;
  }

  /**
   * Gets the certUpdatedAt.
   *
   * the time when the certificate was updated.
   *
   * @return the certUpdatedAt
   */
  public Date getCertUpdatedAt() {
    return certUpdatedAt;
  }

  /**
   * Gets the expiresOn.
   *
   * the date when the certificate expires.
   *
   * @return the expiresOn
   */
  public Date getExpiresOn() {
    return expiresOn;
  }
}

