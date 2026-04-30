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

import java.util.ArrayList;
import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The editHealtcheckVsi options.
 */
public class EditHealtcheckVsiOptions extends GenericModel {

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

  protected String vsiDocId;
  protected String vsiId;
  protected String state;
  protected String managementAddress;
  protected String managementSubnet;
  protected String name;
  protected String loginCredentials;
  protected String region;
  protected String az;
  protected List<CustomNetwork> customerNetworks;
  protected String performanceProfile;
  protected String xCorrelationId;

  /**
   * Builder.
   */
  public static class Builder {
    private String vsiDocId;
    private String vsiId;
    private String state;
    private String managementAddress;
    private String managementSubnet;
    private String name;
    private String loginCredentials;
    private String region;
    private String az;
    private List<CustomNetwork> customerNetworks;
    private String performanceProfile;
    private String xCorrelationId;

    /**
     * Instantiates a new Builder from an existing EditHealtcheckVsiOptions instance.
     *
     * @param editHealtcheckVsiOptions the instance to initialize the Builder with
     */
    private Builder(EditHealtcheckVsiOptions editHealtcheckVsiOptions) {
      this.vsiDocId = editHealtcheckVsiOptions.vsiDocId;
      this.vsiId = editHealtcheckVsiOptions.vsiId;
      this.state = editHealtcheckVsiOptions.state;
      this.managementAddress = editHealtcheckVsiOptions.managementAddress;
      this.managementSubnet = editHealtcheckVsiOptions.managementSubnet;
      this.name = editHealtcheckVsiOptions.name;
      this.loginCredentials = editHealtcheckVsiOptions.loginCredentials;
      this.region = editHealtcheckVsiOptions.region;
      this.az = editHealtcheckVsiOptions.az;
      this.customerNetworks = editHealtcheckVsiOptions.customerNetworks;
      this.performanceProfile = editHealtcheckVsiOptions.performanceProfile;
      this.xCorrelationId = editHealtcheckVsiOptions.xCorrelationId;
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
     */
    public Builder(String vsiDocId) {
      this.vsiDocId = vsiDocId;
    }

    /**
     * Builds a EditHealtcheckVsiOptions.
     *
     * @return the new EditHealtcheckVsiOptions instance
     */
    public EditHealtcheckVsiOptions build() {
      return new EditHealtcheckVsiOptions(this);
    }

    /**
     * Adds a new element to customerNetworks.
     *
     * @param customerNetworks the new element to be added
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder addCustomerNetworks(CustomNetwork customerNetworks) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(customerNetworks,
        "customerNetworks cannot be null");
      if (this.customerNetworks == null) {
        this.customerNetworks = new ArrayList<CustomNetwork>();
      }
      this.customerNetworks.add(customerNetworks);
      return this;
    }

    /**
     * Set the vsiDocId.
     *
     * @param vsiDocId the vsiDocId
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder vsiDocId(String vsiDocId) {
      this.vsiDocId = vsiDocId;
      return this;
    }

    /**
     * Set the vsiId.
     *
     * @param vsiId the vsiId
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder vsiId(String vsiId) {
      this.vsiId = vsiId;
      return this;
    }

    /**
     * Set the state.
     *
     * @param state the state
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder state(String state) {
      this.state = state;
      return this;
    }

    /**
     * Set the managementAddress.
     *
     * @param managementAddress the managementAddress
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder managementAddress(String managementAddress) {
      this.managementAddress = managementAddress;
      return this;
    }

    /**
     * Set the managementSubnet.
     *
     * @param managementSubnet the managementSubnet
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder managementSubnet(String managementSubnet) {
      this.managementSubnet = managementSubnet;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the loginCredentials.
     *
     * @param loginCredentials the loginCredentials
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder loginCredentials(String loginCredentials) {
      this.loginCredentials = loginCredentials;
      return this;
    }

    /**
     * Set the region.
     *
     * @param region the region
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder region(String region) {
      this.region = region;
      return this;
    }

    /**
     * Set the az.
     *
     * @param az the az
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder az(String az) {
      this.az = az;
      return this;
    }

    /**
     * Set the customerNetworks.
     * Existing customerNetworks will be replaced.
     *
     * @param customerNetworks the customerNetworks
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder customerNetworks(List<CustomNetwork> customerNetworks) {
      this.customerNetworks = customerNetworks;
      return this;
    }

    /**
     * Set the performanceProfile.
     *
     * @param performanceProfile the performanceProfile
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder performanceProfile(String performanceProfile) {
      this.performanceProfile = performanceProfile;
      return this;
    }

    /**
     * Set the xCorrelationId.
     *
     * @param xCorrelationId the xCorrelationId
     * @return the EditHealtcheckVsiOptions builder
     */
    public Builder xCorrelationId(String xCorrelationId) {
      this.xCorrelationId = xCorrelationId;
      return this;
    }
  }

  protected EditHealtcheckVsiOptions() { }

  protected EditHealtcheckVsiOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.vsiDocId,
      "vsiDocId cannot be empty");
    vsiDocId = builder.vsiDocId;
    vsiId = builder.vsiId;
    state = builder.state;
    managementAddress = builder.managementAddress;
    managementSubnet = builder.managementSubnet;
    name = builder.name;
    loginCredentials = builder.loginCredentials;
    region = builder.region;
    az = builder.az;
    customerNetworks = builder.customerNetworks;
    performanceProfile = builder.performanceProfile;
    xCorrelationId = builder.xCorrelationId;
  }

  /**
   * New builder.
   *
   * @return a EditHealtcheckVsiOptions builder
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
   * Gets the vsiId.
   *
   * RIAS VSI instance ID.
   *
   * @return the vsiId
   */
  public String vsiId() {
    return vsiId;
  }

  /**
   * Gets the state.
   *
   * State of the Healthcheck VSI.
   *
   * @return the state
   */
  public String state() {
    return state;
  }

  /**
   * Gets the managementAddress.
   *
   * Management address of the healthcheck VSI.
   *
   * @return the managementAddress
   */
  public String managementAddress() {
    return managementAddress;
  }

  /**
   * Gets the managementSubnet.
   *
   * RIAS subnet ID for the management address.
   *
   * @return the managementSubnet
   */
  public String managementSubnet() {
    return managementSubnet;
  }

  /**
   * Gets the name.
   *
   * RIAS VSI name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the loginCredentials.
   *
   * Login credential.
   *
   * @return the loginCredentials
   */
  public String loginCredentials() {
    return loginCredentials;
  }

  /**
   * Gets the region.
   *
   * VPC region.
   *
   * @return the region
   */
  public String region() {
    return region;
  }

  /**
   * Gets the az.
   *
   * VPC availability zone.
   *
   * @return the az
   */
  public String az() {
    return az;
  }

  /**
   * Gets the customerNetworks.
   *
   * List of customer networks attached to the Healthcheck VSI.
   *
   * @return the customerNetworks
   */
  public List<CustomNetwork> customerNetworks() {
    return customerNetworks;
  }

  /**
   * Gets the performanceProfile.
   *
   * The performance profile name of VSI.
   *
   * @return the performanceProfile
   */
  public String performanceProfile() {
    return performanceProfile;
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

