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

package com.ibm.cloud.networking.bot_management.v1.model;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Container for response information.
 */
public class BotMgtRespResult extends GenericModel {

  @SerializedName("fight_mode")
  protected Boolean fightMode;
  @SerializedName("session_score")
  protected Boolean sessionScore;
  @SerializedName("enable_js")
  protected Boolean enableJs;
  @SerializedName("auth_id_logging")
  protected Boolean authIdLogging;
  @SerializedName("use_latest_model")
  protected Boolean useLatestModel;

  protected BotMgtRespResult() { }

  /**
   * Gets the fightMode.
   *
   * @return the fightMode
   */
  public Boolean isFightMode() {
    return fightMode;
  }

  /**
   * Gets the sessionScore.
   *
   * @return the sessionScore
   */
  public Boolean isSessionScore() {
    return sessionScore;
  }

  /**
   * Gets the enableJs.
   *
   * @return the enableJs
   */
  public Boolean isEnableJs() {
    return enableJs;
  }

  /**
   * Gets the authIdLogging.
   *
   * @return the authIdLogging
   */
  public Boolean isAuthIdLogging() {
    return authIdLogging;
  }

  /**
   * Gets the useLatestModel.
   *
   * @return the useLatestModel
   */
  public Boolean isUseLatestModel() {
    return useLatestModel;
  }
}

