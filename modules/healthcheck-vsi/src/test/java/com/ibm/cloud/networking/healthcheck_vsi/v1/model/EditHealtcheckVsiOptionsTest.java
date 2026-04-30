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

import com.ibm.cloud.networking.healthcheck_vsi.v1.model.CustomNetwork;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.EditHealtcheckVsiOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the EditHealtcheckVsiOptions model.
 */
public class EditHealtcheckVsiOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testEditHealtcheckVsiOptions() throws Throwable {
    CustomNetwork customNetworkModel = new CustomNetwork.Builder()
      .vpc("crn:v1:bluemix:public:is:us-south:a/bcf1865e99742d38d2d5fc3fb80a5496::vpc:r0006-6e6cc326-04d1-4c99-a289-efb3ae4193d6")
      .id("6e6cc326-04d1-4c99-a289-efb3ae4193d6")
      .ipv4CidrBlock("10.10.1.1/24")
      .ipv4Address("10.10.1.1")
      .build();
    assertEquals(customNetworkModel.vpc(), "crn:v1:bluemix:public:is:us-south:a/bcf1865e99742d38d2d5fc3fb80a5496::vpc:r0006-6e6cc326-04d1-4c99-a289-efb3ae4193d6");
    assertEquals(customNetworkModel.id(), "6e6cc326-04d1-4c99-a289-efb3ae4193d6");
    assertEquals(customNetworkModel.ipv4CidrBlock(), "10.10.1.1/24");
    assertEquals(customNetworkModel.ipv4Address(), "10.10.1.1");

    EditHealtcheckVsiOptions editHealtcheckVsiOptionsModel = new EditHealtcheckVsiOptions.Builder()
      .vsiDocId("testString")
      .vsiId("1407a753-a93f-4bb0-9784-bcfc269ee1b3")
      .state("PROVISIONING")
      .managementAddress("10.10.1.1")
      .managementSubnet("1407a753-a93f-4bb0-9784-bcfc269ee1b3")
      .name("healthcheck-vsi-us-south-0001")
      .loginCredentials("credential")
      .region("us-south")
      .az("us-south-1")
      .customerNetworks(java.util.Arrays.asList(customNetworkModel))
      .performanceProfile("bx2-2x8")
      .xCorrelationId("testString")
      .build();
    assertEquals(editHealtcheckVsiOptionsModel.vsiDocId(), "testString");
    assertEquals(editHealtcheckVsiOptionsModel.vsiId(), "1407a753-a93f-4bb0-9784-bcfc269ee1b3");
    assertEquals(editHealtcheckVsiOptionsModel.state(), "PROVISIONING");
    assertEquals(editHealtcheckVsiOptionsModel.managementAddress(), "10.10.1.1");
    assertEquals(editHealtcheckVsiOptionsModel.managementSubnet(), "1407a753-a93f-4bb0-9784-bcfc269ee1b3");
    assertEquals(editHealtcheckVsiOptionsModel.name(), "healthcheck-vsi-us-south-0001");
    assertEquals(editHealtcheckVsiOptionsModel.loginCredentials(), "credential");
    assertEquals(editHealtcheckVsiOptionsModel.region(), "us-south");
    assertEquals(editHealtcheckVsiOptionsModel.az(), "us-south-1");
    assertEquals(editHealtcheckVsiOptionsModel.customerNetworks(), java.util.Arrays.asList(customNetworkModel));
    assertEquals(editHealtcheckVsiOptionsModel.performanceProfile(), "bx2-2x8");
    assertEquals(editHealtcheckVsiOptionsModel.xCorrelationId(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testEditHealtcheckVsiOptionsError() throws Throwable {
    new EditHealtcheckVsiOptions.Builder().build();
  }

}