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

package com.ibm.cloud.networking.bot_management.v1;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.bot_management.v1.BotManagement;
import com.ibm.cloud.networking.bot_management.v1.model.BotMgtResp;
import com.ibm.cloud.networking.bot_management.v1.model.BotMgtRespResult;
import com.ibm.cloud.networking.bot_management.v1.model.GetBotManagementOptions;
import com.ibm.cloud.networking.bot_management.v1.model.UpdateBotManagementOptions;
import com.ibm.cloud.networking.bot_management.v1.utils.TestUtilities;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BotManagementIT extends SdkIntegrationTestBase {
    public BotManagement botManagementService = null;
    public static Map&lt;String, String&gt; config = null;
    final HashMap&lt;String, InputStream&gt; mockStreamMap = TestUtilities.createMockStreamMap();

    String crn = null;
    String zoneIdentifier = null;

    /**
     * This method provides our config filename to the base class.
     */
    public String getConfigFilename() {
      return "../../cloud_internet_services.env";
    }

    @BeforeClass
    public void constructService() {
      // Ask super if we should skip the tests.
      if (skipTests()) {
        return;
      }

      final String serviceName = "cloud_internet_services";

      // Load up the config properties for this service.
      config = CredentialUtils.getServiceProperties(serviceName);

      // Load Config
      crn = config.get("CRN");
      zoneIdentifier = config.get("ZONE_ID");

      // set mock values for global params
      try {
        botManagementService = BotManagement.newInstance(crn, zoneIdentifier, serviceName);
      } catch (Exception e) {
        e.printStackTrace();
      }
      System.out.println("Setup complete.");
    }

    @Test
    public void testGetBotManagementWOptions() throws Exception {
      try {
        GetBotManagementOptions getBotManagementOptionsModel = new GetBotManagementOptions();

        // Invoke operation
        Response&lt;BotMgtResp&gt; response = botManagementService.getBotManagement(getBotManagementOptionsModel).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        BotMgtResp botMgtResp = response.getResult();
        BotMgtRespResult botMgtRespResult = botMgtResp.getResult();

        assertNotNull(botMgtResp);
        assertNotNull(botMgtRespResult);
      } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s\nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }

    @Test
    public void testUpdateBotManagementWOptions() throws Exception {
      try {
        UpdateBotManagementOptions updateBotManagementOptionsModel = new UpdateBotManagementOptions.Builder()
          .fightMode(true)
          .sessionScore(true)
          .enableJs(true)
          .authIdLogging(true)
          .useLatestModel(true)
          .build();

        // Invoke operation
        Response&lt;BotMgtResp&gt; response = botManagementService.updateBotManagement(updateBotManagementOptionsModel).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        BotMgtResp botMgtResp = response.getResult();
        BotMgtRespResult botMgtRespResult = botMgtResp.getResult();

        assertNotNull(botMgtResp);
        assertNotNull(botMgtRespResult);
      } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s\nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }

    @AfterClass
    public void tearDown() {
      // Add any clean up logic here
      System.out.println("Clean up complete.");
    }
}