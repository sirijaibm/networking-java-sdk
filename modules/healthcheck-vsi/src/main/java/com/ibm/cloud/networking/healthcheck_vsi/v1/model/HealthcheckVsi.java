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

import java.util.Date;
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Healthcheck VSI details.
 */
public class HealthcheckVsi extends GenericModel {

  /**
   * State of the Healthcheck VSI.
   */
  public interface State {
    /** UP. */
    String UP = "UP";
    /** DOWN. */
    String DOWN = "DOWN";
    /** PROVISIONING. */
    String PROVISIONING = "PROVISIONING";
    /** DEPROVISIONING. */
    String DEPROVISIONING = "DEPROVISIONING";
    /** INIT. */
    String INIT = "INIT";
    /** DELETED. */
    String DELETED = "DELETED";
  }

  /**
   * The performance profile name of VSI.
   */
  public interface PerformanceProfile {
    /** bx2-2x8. */
    String BX2_2X8 = "bx2-2x8";
    /** bx2-8x32. */
    String BX2_8X32 = "bx2-8x32";
    /** bx2-16x64. */
    String BX2_16X64 = "bx2-16x64";
  }

  protected String id;
  @SerializedName("created_on")
  protected Date createdOn;
  @SerializedName("modified_on")
  protected Date modifiedOn;
  @SerializedName("vsi_id")
  protected String vsiId;
  protected String state;
  @SerializedName("management_address")
  protected String managementAddress;
  @SerializedName("management_subnet")
  protected String managementSubnet;
  protected String name;
  @SerializedName("login_credentials")
  protected String loginCredentials;
  protected String region;
  protected String az;
  @SerializedName("customer_networks")
  protected List<CustomNetwork> customerNetworks;
  @SerializedName("performance_profile")
  protected String performanceProfile;

  protected HealthcheckVsi() { }

  /**
   * Gets the id.
   *
   * Unique identifier of a healthcheck VSI document in cloudant.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the createdOn.
   *
   * the time when a DNS zone is created.
   *
   * @return the createdOn
   */
  public Date getCreatedOn() {
    return createdOn;
  }

  /**
   * Gets the modifiedOn.
   *
   * the recent time when a DNS zone is modified.
   *
   * @return the modifiedOn
   */
  public Date getModifiedOn() {
    return modifiedOn;
  }

  /**
   * Gets the vsiId.
   *
   * RIAS VSI instance ID.
   *
   * @return the vsiId
   */
  public String getVsiId() {
    return vsiId;
  }

  /**
   * Gets the state.
   *
   * State of the Healthcheck VSI.
   *
   * @return the state
   */
  public String getState() {
    return state;
  }

  /**
   * Gets the managementAddress.
   *
   * Management address of the healthcheck VSI.
   *
   * @return the managementAddress
   */
  public String getManagementAddress() {
    return managementAddress;
  }

  /**
   * Gets the managementSubnet.
   *
   * RIAS subnet ID for the management address.
   *
   * @return the managementSubnet
   */
  public String getManagementSubnet() {
    return managementSubnet;
  }

  /**
   * Gets the name.
   *
   * RIAS VSI name.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the loginCredentials.
   *
   * Login credential.
   *
   * @return the loginCredentials
   */
  public String getLoginCredentials() {
    return loginCredentials;
  }

  /**
   * Gets the region.
   *
   * VPC region.
   *
   * @return the region
   */
  public String getRegion() {
    return region;
  }

  /**
   * Gets the az.
   *
   * VPC availability zone.
   *
   * @return the az
   */
  public String getAz() {
    return az;
  }

  /**
   * Gets the customerNetworks.
   *
   * List of customer networks attached to the Healthcheck VSI.
   *
   * @return the customerNetworks
   */
  public List<CustomNetwork> getCustomerNetworks() {
    return customerNetworks;
  }

  /**
   * Gets the performanceProfile.
   *
   * The performance profile name of VSI.
   *
   * @return the performanceProfile
   */
  public String getPerformanceProfile() {
    return performanceProfile;
  }
}

