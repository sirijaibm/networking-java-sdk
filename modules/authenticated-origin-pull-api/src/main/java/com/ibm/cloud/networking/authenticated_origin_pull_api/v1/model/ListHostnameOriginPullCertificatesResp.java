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

import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * array of hostname level authenticated origin pull settings response.
 */
public class ListHostnameOriginPullCertificatesResp extends GenericModel {

  protected List<HostnameCertificatePack> result;
  protected Boolean success;
  protected List<String> errors;
  protected List<String> messages;

  protected ListHostnameOriginPullCertificatesResp() { }

  /**
   * Gets the result.
   *
   * array of hostname certificates response.
   *
   * @return the result
   */
  public List<HostnameCertificatePack> getResult() {
    return result;
  }

  /**
   * Gets the success.
   *
   * success.
   *
   * @return the success
   */
  public Boolean isSuccess() {
    return success;
  }

  /**
   * Gets the errors.
   *
   * @return the errors
   */
  public List<String> getErrors() {
    return errors;
  }

  /**
   * Gets the messages.
   *
   * @return the messages
   */
  public List<String> getMessages() {
    return messages;
  }
}

