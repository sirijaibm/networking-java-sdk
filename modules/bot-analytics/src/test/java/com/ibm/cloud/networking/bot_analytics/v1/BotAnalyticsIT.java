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

package com.ibm.cloud.networking.bot_analytics.v1;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.bot_analytics.v1.BotAnalytics;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTimeseriesResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTopnsResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotScoreOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTimeseriesOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTopnsOptions;
import com.ibm.cloud.networking.bot_analytics.v1.utils.TestUtilities;

import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BotAnalyticsIT extends SdkIntegrationTestBase {
    public BotAnalytics botAnalyticsService = null;
    public static Map<String, String> config = null;
    final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
    final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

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
            botAnalyticsService = BotAnalytics.newInstance(crn, zoneIdentifier, serviceName);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Setup complete.");
    }

    @Test
    public void testGetBotScoreWOptions() throws Exception {
        try {
            // Create date range for the last 24 hours
            Date until = new Date();
            Date since = new Date(until.getTime() - (24 * 60 * 60 * 1000));

            GetBotScoreOptions getBotScoreOptionsModel = new GetBotScoreOptions.Builder()
                .since(since)
                .until(until)
                .build();

            // Invoke operation
            Response<BotScoreResp> response = botAnalyticsService.getBotScore(getBotScoreOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BotScoreResp botScoreRespResult = response.getResult();

            assertNotNull(botScoreRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetBotTimeseriesWOptions() throws Exception {
        try {
            // Create date range for the last 24 hours
            Date until = new Date();
            Date since = new Date(until.getTime() - (24 * 60 * 60 * 1000));

            GetBotTimeseriesOptions getBotTimeseriesOptionsModel = new GetBotTimeseriesOptions.Builder()
                .since(since)
                .until(until)
                .build();

            // Invoke operation
            Response<BotTimeseriesResp> response = botAnalyticsService.getBotTimeseries(getBotTimeseriesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BotTimeseriesResp botTimeseriesRespResult = response.getResult();

            assertNotNull(botTimeseriesRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetBotTopnsWOptions() throws Exception {
        try {
            // Create date range for the last 24 hours
            Date until = new Date();
            Date since = new Date(until.getTime() - (24 * 60 * 60 * 1000));

            GetBotTopnsOptions getBotTopnsOptionsModel = new GetBotTopnsOptions.Builder()
                .since(since)
                .until(until)
                .build();

            // Invoke operation
            Response<BotTopnsResp> response = botAnalyticsService.getBotTopns(getBotTopnsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BotTopnsResp botTopnsRespResult = response.getResult();

            assertNotNull(botTopnsRespResult);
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
