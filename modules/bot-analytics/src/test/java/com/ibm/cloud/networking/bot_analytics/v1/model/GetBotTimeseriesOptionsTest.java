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

package com.ibm.cloud.networking.bot_analytics.v1.model;

import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTimeseriesOptions;
import com.ibm.cloud.networking.bot_analytics.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetBotTimeseriesOptions model.
 */
public class GetBotTimeseriesOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetBotTimeseriesOptions() throws Throwable {
    GetBotTimeseriesOptions getBotTimeseriesOptionsModel = new GetBotTimeseriesOptions.Builder()
      .since(DateUtils.parseAsDateTime("{"value":"2021-06-10T00:00:00Z","summmary":"Example of since parameter"}"))
      .until(DateUtils.parseAsDateTime("{"value":"2021-06-11T00:00:00Z","summmary":"Example of until parameter"}"))
      .build();
    assertEquals(getBotTimeseriesOptionsModel.since(), DateUtils.parseAsDateTime("{"value":"2021-06-10T00:00:00Z","summmary":"Example of since parameter"}"));
    assertEquals(getBotTimeseriesOptionsModel.until(), DateUtils.parseAsDateTime("{"value":"2021-06-11T00:00:00Z","summmary":"Example of until parameter"}"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetBotTimeseriesOptionsError() throws Throwable {
    new GetBotTimeseriesOptions.Builder().build();
  }

}