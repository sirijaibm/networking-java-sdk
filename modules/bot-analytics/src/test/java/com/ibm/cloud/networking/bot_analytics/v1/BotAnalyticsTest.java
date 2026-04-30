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

import com.ibm.cloud.networking.bot_analytics.v1.BotAnalytics;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreRespResultItem;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreRespResultItemBotScoreItem;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreRespResultItemBotScoreItemAvg;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotScoreRespResultItemBotScoreItemDimensions;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTimeseriesResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTimeseriesRespResultItem;
import com.ibm.cloud.networking.bot_analytics.v1.model.BotTopnsResp;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotScoreOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTimeseriesOptions;
import com.ibm.cloud.networking.bot_analytics.v1.model.GetBotTopnsOptions;
import com.ibm.cloud.networking.bot_analytics.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.NoAuthAuthenticator;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the BotAnalytics service.
 */
public class BotAnalyticsTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected BotAnalytics botAnalyticsService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new BotAnalytics(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(botAnalyticsService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(botAnalyticsService.getZoneIdentifier(), "testString");
  }

  // Test the getBotScore operation with a valid options model parameter
  @Test
  public void testGetBotScoreWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": [{\"botScore\": [{\"avg\": {\"sampleInterval\": 14}, \"count\": 5, \"dimensions\": {\"botScoreSrcName\": \"botScoreSrcName\"}}]}]}";
    String getBotScorePath = "/v1/testString/zones/testString/bot_analytics/score_source";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetBotScoreOptions model
    GetBotScoreOptions getBotScoreOptionsModel = new GetBotScoreOptions.Builder()
      .since(DateUtils.parseAsDateTime("{"value":"2021-06-10T00:00:00Z","summmary":"Example of since parameter"}"))
      .until(DateUtils.parseAsDateTime("{"value":"2021-06-11T00:00:00Z","summmary":"Example of until parameter"}"))
      .build();

    // Invoke getBotScore() with a valid options model and verify the result
    Response<BotScoreResp> response = botAnalyticsService.getBotScore(getBotScoreOptionsModel).execute();
    assertNotNull(response);
    BotScoreResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getBotScorePath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
  }

  // Test the getBotScore operation with and without retries enabled
  @Test
  public void testGetBotScoreWRetries() throws Throwable {
    botAnalyticsService.enableRetries(4, 30);
    testGetBotScoreWOptions();

    botAnalyticsService.disableRetries();
    testGetBotScoreWOptions();
  }

  // Test the getBotScore operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetBotScoreNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    botAnalyticsService.getBotScore(null).execute();
  }

  // Test the getBotTimeseries operation with a valid options model parameter
  @Test
  public void testGetBotTimeseriesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": [{\"botScore\": [{\"anyKey\": \"anyValue\"}]}]}";
    String getBotTimeseriesPath = "/v1/testString/zones/testString/bot_analytics/timeseries";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetBotTimeseriesOptions model
    GetBotTimeseriesOptions getBotTimeseriesOptionsModel = new GetBotTimeseriesOptions.Builder()
      .since(DateUtils.parseAsDateTime("{"value":"2021-06-10T00:00:00Z","summmary":"Example of since parameter"}"))
      .until(DateUtils.parseAsDateTime("{"value":"2021-06-11T00:00:00Z","summmary":"Example of until parameter"}"))
      .build();

    // Invoke getBotTimeseries() with a valid options model and verify the result
    Response<BotTimeseriesResp> response = botAnalyticsService.getBotTimeseries(getBotTimeseriesOptionsModel).execute();
    assertNotNull(response);
    BotTimeseriesResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getBotTimeseriesPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
  }

  // Test the getBotTimeseries operation with and without retries enabled
  @Test
  public void testGetBotTimeseriesWRetries() throws Throwable {
    botAnalyticsService.enableRetries(4, 30);
    testGetBotTimeseriesWOptions();

    botAnalyticsService.disableRetries();
    testGetBotTimeseriesWOptions();
  }

  // Test the getBotTimeseries operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetBotTimeseriesNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    botAnalyticsService.getBotTimeseries(null).execute();
  }

  // Test the getBotTopns operation with a valid options model parameter
  @Test
  public void testGetBotTopnsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": [{\"anyKey\": \"anyValue\"}]}";
    String getBotTopnsPath = "/v1/testString/zones/testString/bot_analytics/top_ns";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetBotTopnsOptions model
    GetBotTopnsOptions getBotTopnsOptionsModel = new GetBotTopnsOptions.Builder()
      .since(DateUtils.parseAsDateTime("{"value":"2021-06-10T00:00:00Z","summmary":"Example of since parameter"}"))
      .until(DateUtils.parseAsDateTime("{"value":"2021-06-11T00:00:00Z","summmary":"Example of until parameter"}"))
      .build();

    // Invoke getBotTopns() with a valid options model and verify the result
    Response<BotTopnsResp> response = botAnalyticsService.getBotTopns(getBotTopnsOptionsModel).execute();
    assertNotNull(response);
    BotTopnsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getBotTopnsPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
  }

  // Test the getBotTopns operation with and without retries enabled
  @Test
  public void testGetBotTopnsWRetries() throws Throwable {
    botAnalyticsService.enableRetries(4, 30);
    testGetBotTopnsWOptions();

    botAnalyticsService.disableRetries();
    testGetBotTopnsWOptions();
  }

  // Test the getBotTopns operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetBotTopnsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    botAnalyticsService.getBotTopns(null).execute();
  }

  // Perform setup needed before each test method
  @BeforeMethod
  public void beforeEachTest() {
    // Start the mock server.
    try {
      server = new MockWebServer();
      server.start();
    } catch (IOException err) {
      fail("Failed to instantiate mock web server");
    }

    // Construct an instance of the service
    constructClientService();
  }

  // Perform tear down after each test method
  @AfterMethod
  public void afterEachTest() throws IOException {
    server.shutdown();
    botAnalyticsService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    botAnalyticsService = BotAnalytics.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    botAnalyticsService.setServiceUrl(url);
  }
}