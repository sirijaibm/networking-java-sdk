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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * certificate pack.
 */
public class HostnameCertificatePack extends GenericModel {

  protected String id;
  protected String certificate;
  protected String issuer;
  protected String signature;
  @SerializedName("serial_number")
  protected String serialNumber;
  protected String status;
  @SerializedName("expires_on")
  protected String expiresOn;
  @SerializedName("uploaded_on")
  protected String uploadedOn;

  protected HostnameCertificatePack() { }

  /**
   * Gets the id.
   *
   * certificate identifier tag.
   *
   * @return the id
   */
  public String getId() {
    return id;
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
   * Gets the expiresOn.
   *
   * when the certificate from the authority expires.
   *
   * @return the expiresOn
   */
  public String getExpiresOn() {
    return expiresOn;
  }

  /**
   * Gets the uploadedOn.
   *
   * the time the certificate was uploaded.
   *
   * @return the uploadedOn
   */
  public String getUploadedOn() {
    return uploadedOn;
  }
}

