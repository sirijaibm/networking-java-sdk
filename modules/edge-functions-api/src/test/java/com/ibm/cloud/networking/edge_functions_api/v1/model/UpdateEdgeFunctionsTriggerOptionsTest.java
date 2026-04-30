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

import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the UpdateEdgeFunctionsTriggerOptions model.
 */
public class UpdateEdgeFunctionsTriggerOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testUpdateEdgeFunctionsTriggerOptions() throws Throwable {
    UpdateEdgeFunctionsTriggerOptions updateEdgeFunctionsTriggerOptionsModel = new UpdateEdgeFunctionsTriggerOptions.Builder()
      .routeId("testString")
      .pattern("example.net/*")
      .script("this-is_my_script-01")
      .xCorrelationId("testString")
      .build();
    assertEquals(updateEdgeFunctionsTriggerOptionsModel.routeId(), "testString");
    assertEquals(updateEdgeFunctionsTriggerOptionsModel.pattern(), "example.net/*");
    assertEquals(updateEdgeFunctionsTriggerOptionsModel.script(), "this-is_my_script-01");
    assertEquals(updateEdgeFunctionsTriggerOptionsModel.xCorrelationId(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateEdgeFunctionsTriggerOptionsError() throws Throwable {
    new UpdateEdgeFunctionsTriggerOptions.Builder().build();
  }

}