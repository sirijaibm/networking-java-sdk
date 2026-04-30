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

package com.ibm.cloud.networking.edge_functions_api.v1.model;

import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetEdgeFunctionsTriggerOptions model.
 */
public class GetEdgeFunctionsTriggerOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetEdgeFunctionsTriggerOptions() throws Throwable {
    GetEdgeFunctionsTriggerOptions getEdgeFunctionsTriggerOptionsModel = new GetEdgeFunctionsTriggerOptions.Builder()
      .routeId("testString")
      .xCorrelationId("testString")
      .build();
    assertEquals(getEdgeFunctionsTriggerOptionsModel.routeId(), "testString");
    assertEquals(getEdgeFunctionsTriggerOptionsModel.xCorrelationId(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetEdgeFunctionsTriggerOptionsError() throws Throwable {
    new GetEdgeFunctionsTriggerOptions.Builder().build();
  }

}