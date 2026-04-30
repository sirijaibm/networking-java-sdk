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

import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameOriginPullSettings;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the HostnameOriginPullSettings model.
 */
public class HostnameOriginPullSettingsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testHostnameOriginPullSettings() throws Throwable {
    HostnameOriginPullSettings hostnameOriginPullSettingsModel = new HostnameOriginPullSettings.Builder()
      .hostname("app.example.com")
      .certId("2458ce5a-0c35-4c7f-82c7-8e9487d3ff60")
      .enabled(true)
      .build();
    assertEquals(hostnameOriginPullSettingsModel.hostname(), "app.example.com");
    assertEquals(hostnameOriginPullSettingsModel.certId(), "2458ce5a-0c35-4c7f-82c7-8e9487d3ff60");
    assertEquals(hostnameOriginPullSettingsModel.enabled(), Boolean.valueOf(true));

    String json = TestUtilities.serialize(hostnameOriginPullSettingsModel);

    HostnameOriginPullSettings hostnameOriginPullSettingsModelNew = TestUtilities.deserialize(json, HostnameOriginPullSettings.class);
    assertTrue(hostnameOriginPullSettingsModelNew instanceof HostnameOriginPullSettings);
    assertEquals(hostnameOriginPullSettingsModelNew.hostname(), "app.example.com");
    assertEquals(hostnameOriginPullSettingsModelNew.certId(), "2458ce5a-0c35-4c7f-82c7-8e9487d3ff60");
    assertEquals(hostnameOriginPullSettingsModelNew.enabled(), Boolean.valueOf(true));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testHostnameOriginPullSettingsError() throws Throwable {
    new HostnameOriginPullSettings.Builder().build();
  }

}