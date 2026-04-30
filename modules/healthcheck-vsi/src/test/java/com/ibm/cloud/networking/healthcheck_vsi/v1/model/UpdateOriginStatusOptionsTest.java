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

import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateOriginStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the UpdateOriginStatusOptions model.
 */
public class UpdateOriginStatusOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testUpdateOriginStatusOptions() throws Throwable {
    UpdateOriginStatusOptions updateOriginStatusOptionsModel = new UpdateOriginStatusOptions.Builder()
      .vsiDocId("testString")
      .originDocId("testString")
      .status("UP")
      .healthFailureReason("SUCCESS")
      .xCorrelationId("testString")
      .build();
    assertEquals(updateOriginStatusOptionsModel.vsiDocId(), "testString");
    assertEquals(updateOriginStatusOptionsModel.originDocId(), "testString");
    assertEquals(updateOriginStatusOptionsModel.status(), "UP");
    assertEquals(updateOriginStatusOptionsModel.healthFailureReason(), "SUCCESS");
    assertEquals(updateOriginStatusOptionsModel.xCorrelationId(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateOriginStatusOptionsError() throws Throwable {
    new UpdateOriginStatusOptions.Builder().build();
  }

}