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

import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the HostnameSettingsResp model.
 */
public class HostnameSettingsRespTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testHostnameSettingsResp() throws Throwable {
    HostnameSettingsResp hostnameSettingsRespModel = new HostnameSettingsResp();
    assertNull(hostnameSettingsRespModel.getHostname());
    assertNull(hostnameSettingsRespModel.getCertId());
    assertNull(hostnameSettingsRespModel.isEnabled());
    assertNull(hostnameSettingsRespModel.getStatus());
    assertNull(hostnameSettingsRespModel.getCreatedAt());
    assertNull(hostnameSettingsRespModel.getUpdatedAt());
    assertNull(hostnameSettingsRespModel.getCertStatus());
    assertNull(hostnameSettingsRespModel.getIssuer());
    assertNull(hostnameSettingsRespModel.getSignature());
    assertNull(hostnameSettingsRespModel.getSerialNumber());
    assertNull(hostnameSettingsRespModel.getCertificate());
    assertNull(hostnameSettingsRespModel.getCertUploadedOn());
    assertNull(hostnameSettingsRespModel.getCertUpdatedAt());
    assertNull(hostnameSettingsRespModel.getExpiresOn());
  }
}