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

import com.ibm.cloud.networking.bot_management.v1.BotManagement;
import com.ibm.cloud.networking.bot_management.v1.model.BotMgtResp;
import com.ibm.cloud.networking.bot_management.v1.model.BotMgtRespResult;
import com.ibm.cloud.networking.bot_management.v1.model.GetBotManagementOptions;
import com.ibm.cloud.networking.bot_management.v1.model.UpdateBotManagementOptions;
import com.ibm.cloud.networking.bot_management.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.security.Authenticator;
import com.ibm.cloud.sdk.core.security.NoAuthAuthenticator;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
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
 * Unit test class for the BotManagement service.
 */
public class BotManagementTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected BotManagement botManagementService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new BotManagement(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(botManagementService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(botManagementService.getZoneIdentifier(), "testString");
  }

  // Test the getBotManagement operation with a valid options model parameter
  @Test
  public void testGetBotManagementWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"fight_mode\": false, \"session_score\": false, \"enable_js\": false, \"auth_id_logging\": false, \"use_latest_model\": false}}";
    String getBotManagementPath = "/v1/testString/zones/testString/bot_management";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetBotManagementOptions model
    GetBotManagementOptions getBotManagementOptionsModel = new GetBotManagementOptions();

    // Invoke getBotManagement() with a valid options model and verify the result
    Response<BotMgtResp> response = botManagementService.getBotManagement(getBotManagementOptionsModel).execute();
    assertNotNull(response);
    BotMgtResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getBotManagementPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getBotManagement operation with and without retries enabled
  @Test
  public void testGetBotManagementWRetries() throws Throwable {
    botManagementService.enableRetries(4, 30);
    testGetBotManagementWOptions();

    botManagementService.disableRetries();
    testGetBotManagementWOptions();
  }

  // Test the updateBotManagement operation with a valid options model parameter
  @Test
  public void testUpdateBotManagementWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"fight_mode\": false, \"session_score\": false, \"enable_js\": false, \"auth_id_logging\": false, \"use_latest_model\": false}}";
    String updateBotManagementPath = "/v1/testString/zones/testString/bot_management";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateBotManagementOptions model
    UpdateBotManagementOptions updateBotManagementOptionsModel = new UpdateBotManagementOptions.Builder()
      .fightMode(false)
      .sessionScore(false)
      .enableJs(false)
      .authIdLogging(false)
      .useLatestModel(false)
      .build();

    // Invoke updateBotManagement() with a valid options model and verify the result
    Response<BotMgtResp> response = botManagementService.updateBotManagement(updateBotManagementOptionsModel).execute();
    assertNotNull(response);
    BotMgtResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateBotManagementPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateBotManagement operation with and without retries enabled
  @Test
  public void testUpdateBotManagementWRetries() throws Throwable {
    botManagementService.enableRetries(4, 30);
    testUpdateBotManagementWOptions();

    botManagementService.disableRetries();
    testUpdateBotManagementWOptions();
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
    botManagementService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    botManagementService = BotManagement.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    botManagementService.setServiceUrl(url);
  }
}