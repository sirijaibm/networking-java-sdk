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

package com.ibm.cloud.networking.bot_analytics.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * BotScoreRespResultItemBotScoreItem.
 */
public class BotScoreRespResultItemBotScoreItem extends GenericModel {

  protected BotScoreRespResultItemBotScoreItemAvg avg;
  protected Double count;
  protected BotScoreRespResultItemBotScoreItemDimensions dimensions;

  protected BotScoreRespResultItemBotScoreItem() { }

  /**
   * Gets the avg.
   *
   * @return the avg
   */
  public BotScoreRespResultItemBotScoreItemAvg getAvg() {
    return avg;
  }

  /**
   * Gets the count.
   *
   * @return the count
   */
  public Double getCount() {
    return count;
  }

  /**
   * Gets the dimensions.
   *
   * @return the dimensions
   */
  public BotScoreRespResultItemBotScoreItemDimensions getDimensions() {
    return dimensions;
  }
}

