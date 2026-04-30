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

import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the UpdateEdgeFunctionsActionOptions model.
 */
public class UpdateEdgeFunctionsActionOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testUpdateEdgeFunctionsActionOptions() throws Throwable {
    UpdateEdgeFunctionsActionOptions updateEdgeFunctionsActionOptionsModel = new UpdateEdgeFunctionsActionOptions.Builder()
      .scriptName("testString")
      .edgeFunctionsAction(TestUtilities.createMockStream("This is a mock file."))
      .xCorrelationId("testString")
      .build();
    assertEquals(updateEdgeFunctionsActionOptionsModel.scriptName(), "testString");
    assertEquals(IOUtils.toString(updateEdgeFunctionsActionOptionsModel.edgeFunctionsAction()), IOUtils.toString(TestUtilities.createMockStream("This is a mock file.")));
    assertEquals(updateEdgeFunctionsActionOptionsModel.xCorrelationId(), "testString");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateEdgeFunctionsActionOptionsError() throws Throwable {
    new UpdateEdgeFunctionsActionOptions.Builder().build();
  }

}