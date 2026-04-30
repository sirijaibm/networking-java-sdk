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
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the CustomNetwork model.
 */
public class CustomNetworkTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testCustomNetwork() throws Throwable {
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

    String json = TestUtilities.serialize(customNetworkModel);

    CustomNetwork customNetworkModelNew = TestUtilities.deserialize(json, CustomNetwork.class);
    assertTrue(customNetworkModelNew instanceof CustomNetwork);
    assertEquals(customNetworkModelNew.vpc(), "crn:v1:bluemix:public:is:us-south:a/bcf1865e99742d38d2d5fc3fb80a5496::vpc:r0006-6e6cc326-04d1-4c99-a289-efb3ae4193d6");
    assertEquals(customNetworkModelNew.id(), "6e6cc326-04d1-4c99-a289-efb3ae4193d6");
    assertEquals(customNetworkModelNew.ipv4CidrBlock(), "10.10.1.1/24");
    assertEquals(customNetworkModelNew.ipv4Address(), "10.10.1.1");
  }
}