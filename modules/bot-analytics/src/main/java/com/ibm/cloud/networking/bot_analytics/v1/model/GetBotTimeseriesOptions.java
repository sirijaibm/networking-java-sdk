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

import java.util.Date;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The getBotTimeseries options.
 */
public class GetBotTimeseriesOptions extends GenericModel {

  protected Date since;
  protected Date until;

  /**
   * Builder.
   */
  public static class Builder {
    private Date since;
    private Date until;

    /**
     * Instantiates a new Builder from an existing GetBotTimeseriesOptions instance.
     *
     * @param getBotTimeseriesOptions the instance to initialize the Builder with
     */
    private Builder(GetBotTimeseriesOptions getBotTimeseriesOptions) {
      this.since = getBotTimeseriesOptions.since;
      this.until = getBotTimeseriesOptions.until;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param since the since
     * @param until the until
     */
    public Builder(Date since, Date until) {
      this.since = since;
      this.until = until;
    }

    /**
     * Builds a GetBotTimeseriesOptions.
     *
     * @return the new GetBotTimeseriesOptions instance
     */
    public GetBotTimeseriesOptions build() {
      return new GetBotTimeseriesOptions(this);
    }

    /**
     * Set the since.
     *
     * @param since the since
     * @return the GetBotTimeseriesOptions builder
     */
    public Builder since(Date since) {
      this.since = since;
      return this;
    }

    /**
     * Set the until.
     *
     * @param until the until
     * @return the GetBotTimeseriesOptions builder
     */
    public Builder until(Date until) {
      this.until = until;
      return this;
    }
  }

  protected GetBotTimeseriesOptions() { }

  protected GetBotTimeseriesOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.since,
      "since cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.until,
      "until cannot be null");
    since = builder.since;
    until = builder.until;
  }

  /**
   * New builder.
   *
   * @return a GetBotTimeseriesOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the since.
   *
   * UTC datetime for start of query.
   *
   * @return the since
   */
  public Date since() {
    return since;
  }

  /**
   * Gets the until.
   *
   * UTC datetime for end of query.
   *
   * @return the until
   */
  public Date until() {
    return until;
  }
}

