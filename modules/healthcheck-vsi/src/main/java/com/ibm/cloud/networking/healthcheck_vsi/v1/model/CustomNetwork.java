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
 * Customer network attached to a a healthcheck VSI.
 */
public class CustomNetwork extends GenericModel {

  protected String vpc;
  protected String id;
  @SerializedName("ipv4_cidr_block")
  protected String ipv4CidrBlock;
  @SerializedName("ipv4_address")
  protected String ipv4Address;

  /**
   * Builder.
   */
  public static class Builder {
    private String vpc;
    private String id;
    private String ipv4CidrBlock;
    private String ipv4Address;

    /**
     * Instantiates a new Builder from an existing CustomNetwork instance.
     *
     * @param customNetwork the instance to initialize the Builder with
     */
    private Builder(CustomNetwork customNetwork) {
      this.vpc = customNetwork.vpc;
      this.id = customNetwork.id;
      this.ipv4CidrBlock = customNetwork.ipv4CidrBlock;
      this.ipv4Address = customNetwork.ipv4Address;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a CustomNetwork.
     *
     * @return the new CustomNetwork instance
     */
    public CustomNetwork build() {
      return new CustomNetwork(this);
    }

    /**
     * Set the vpc.
     *
     * @param vpc the vpc
     * @return the CustomNetwork builder
     */
    public Builder vpc(String vpc) {
      this.vpc = vpc;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the CustomNetwork builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the ipv4CidrBlock.
     *
     * @param ipv4CidrBlock the ipv4CidrBlock
     * @return the CustomNetwork builder
     */
    public Builder ipv4CidrBlock(String ipv4CidrBlock) {
      this.ipv4CidrBlock = ipv4CidrBlock;
      return this;
    }

    /**
     * Set the ipv4Address.
     *
     * @param ipv4Address the ipv4Address
     * @return the CustomNetwork builder
     */
    public Builder ipv4Address(String ipv4Address) {
      this.ipv4Address = ipv4Address;
      return this;
    }
  }

  protected CustomNetwork() { }

  protected CustomNetwork(Builder builder) {
    vpc = builder.vpc;
    id = builder.id;
    ipv4CidrBlock = builder.ipv4CidrBlock;
    ipv4Address = builder.ipv4Address;
  }

  /**
   * New builder.
   *
   * @return a CustomNetwork builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the vpc.
   *
   * The VPC CRN that the customer network resides in.
   *
   * @return the vpc
   */
  public String vpc() {
    return vpc;
  }

  /**
   * Gets the id.
   *
   * RIAS subnet ID of the customer network.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the ipv4CidrBlock.
   *
   * IPv4 CIDR block allocated to the customer network.
   *
   * @return the ipv4CidrBlock
   */
  public String ipv4CidrBlock() {
    return ipv4CidrBlock;
  }

  /**
   * Gets the ipv4Address.
   *
   * The interface address attached to healthcheck VSI in the customer network.
   *
   * @return the ipv4Address
   */
  public String ipv4Address() {
    return ipv4Address;
  }
}

