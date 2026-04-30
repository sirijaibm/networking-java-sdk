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

import com.ibm.cloud.networking.healthcheck_vsi.v1.model.AppStatus;
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the AppStatus model.
 */
public class AppStatusTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testAppStatus() throws Throwable {
    AppStatus appStatusModel = new AppStatus.Builder()
      .application("custom-resolver")
      .health(true)
      .subnetCrn("crn:v1:staging:public:is:us-south-3:a/bcf1865e99742d38d2d5fc3fb80a5496::subnet:0736-a700f01d-179d-4cfe-be26-56b4ff64f0f5")
      .build();
    assertEquals(appStatusModel.application(), "custom-resolver");
    assertEquals(appStatusModel.health(), Boolean.valueOf(true));
    assertEquals(appStatusModel.subnetCrn(), "crn:v1:staging:public:is:us-south-3:a/bcf1865e99742d38d2d5fc3fb80a5496::subnet:0736-a700f01d-179d-4cfe-be26-56b4ff64f0f5");

    String json = TestUtilities.serialize(appStatusModel);

    AppStatus appStatusModelNew = TestUtilities.deserialize(json, AppStatus.class);
    assertTrue(appStatusModelNew instanceof AppStatus);
    assertEquals(appStatusModelNew.application(), "custom-resolver");
    assertEquals(appStatusModelNew.health(), Boolean.valueOf(true));
    assertEquals(appStatusModelNew.subnetCrn(), "crn:v1:staging:public:is:us-south-3:a/bcf1865e99742d38d2d5fc3fb80a5496::subnet:0736-a700f01d-179d-4cfe-be26-56b4ff64f0f5");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testAppStatusError() throws Throwable {
    new AppStatus.Builder().build();
  }

}