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

package com.ibm.cloud.networking.custom_pages.v1;

import com.ibm.cloud.networking.custom_pages.v1.CustomPages;
import com.ibm.cloud.networking.custom_pages.v1.model.CustomPageObject;
import com.ibm.cloud.networking.custom_pages.v1.model.CustomPageSpecificResp;
import com.ibm.cloud.networking.custom_pages.v1.model.GetInstanceCustomPageOptions;
import com.ibm.cloud.networking.custom_pages.v1.model.GetZoneCustomPageOptions;
import com.ibm.cloud.networking.custom_pages.v1.model.ListCustomPagesResp;
import com.ibm.cloud.networking.custom_pages.v1.model.ListCustomPagesRespResultInfo;
import com.ibm.cloud.networking.custom_pages.v1.model.ListInstanceCustomPagesOptions;
import com.ibm.cloud.networking.custom_pages.v1.model.ListZoneCustomPagesOptions;
import com.ibm.cloud.networking.custom_pages.v1.model.UpdateInstanceCustomPageOptions;
import com.ibm.cloud.networking.custom_pages.v1.model.UpdateZoneCustomPageOptions;
import com.ibm.cloud.networking.custom_pages.v1.utils.TestUtilities;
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
 * Unit test class for the CustomPages service.
 */
public class CustomPagesTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected CustomPages customPagesService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new CustomPages(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(customPagesService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(customPagesService.getZoneIdentifier(), "testString");
  }

  // Test the listInstanceCustomPages operation with a valid options model parameter
  @Test
  public void testListInstanceCustomPagesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": [{\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}], \"result_info\": {\"page\": 1, \"per_page\": 20, \"total_pages\": 1, \"count\": 10, \"total_count\": 10}}";
    String listInstanceCustomPagesPath = "/v1/testString/custom_pages";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListInstanceCustomPagesOptions model
    ListInstanceCustomPagesOptions listInstanceCustomPagesOptionsModel = new ListInstanceCustomPagesOptions();

    // Invoke listInstanceCustomPages() with a valid options model and verify the result
    Response<ListCustomPagesResp> response = customPagesService.listInstanceCustomPages(listInstanceCustomPagesOptionsModel).execute();
    assertNotNull(response);
    ListCustomPagesResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listInstanceCustomPagesPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listInstanceCustomPages operation with and without retries enabled
  @Test
  public void testListInstanceCustomPagesWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testListInstanceCustomPagesWOptions();

    customPagesService.disableRetries();
    testListInstanceCustomPagesWOptions();
  }

  // Test the getInstanceCustomPage operation with a valid options model parameter
  @Test
  public void testGetInstanceCustomPageWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}}";
    String getInstanceCustomPagePath = "/v1/testString/custom_pages/basic_challenge";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetInstanceCustomPageOptions model
    GetInstanceCustomPageOptions getInstanceCustomPageOptionsModel = new GetInstanceCustomPageOptions.Builder()
      .pageIdentifier("basic_challenge")
      .build();

    // Invoke getInstanceCustomPage() with a valid options model and verify the result
    Response<CustomPageSpecificResp> response = customPagesService.getInstanceCustomPage(getInstanceCustomPageOptionsModel).execute();
    assertNotNull(response);
    CustomPageSpecificResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getInstanceCustomPagePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getInstanceCustomPage operation with and without retries enabled
  @Test
  public void testGetInstanceCustomPageWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testGetInstanceCustomPageWOptions();

    customPagesService.disableRetries();
    testGetInstanceCustomPageWOptions();
  }

  // Test the getInstanceCustomPage operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetInstanceCustomPageNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    customPagesService.getInstanceCustomPage(null).execute();
  }

  // Test the updateInstanceCustomPage operation with a valid options model parameter
  @Test
  public void testUpdateInstanceCustomPageWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}}";
    String updateInstanceCustomPagePath = "/v1/testString/custom_pages/basic_challenge";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateInstanceCustomPageOptions model
    UpdateInstanceCustomPageOptions updateInstanceCustomPageOptionsModel = new UpdateInstanceCustomPageOptions.Builder()
      .pageIdentifier("basic_challenge")
      .url("https://www.example.com/basic_challenge_error.html")
      .state("customized")
      .build();

    // Invoke updateInstanceCustomPage() with a valid options model and verify the result
    Response<CustomPageSpecificResp> response = customPagesService.updateInstanceCustomPage(updateInstanceCustomPageOptionsModel).execute();
    assertNotNull(response);
    CustomPageSpecificResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateInstanceCustomPagePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateInstanceCustomPage operation with and without retries enabled
  @Test
  public void testUpdateInstanceCustomPageWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testUpdateInstanceCustomPageWOptions();

    customPagesService.disableRetries();
    testUpdateInstanceCustomPageWOptions();
  }

  // Test the updateInstanceCustomPage operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateInstanceCustomPageNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    customPagesService.updateInstanceCustomPage(null).execute();
  }

  // Test the listZoneCustomPages operation with a valid options model parameter
  @Test
  public void testListZoneCustomPagesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": [{\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}], \"result_info\": {\"page\": 1, \"per_page\": 20, \"total_pages\": 1, \"count\": 10, \"total_count\": 10}}";
    String listZoneCustomPagesPath = "/v1/testString/zones/testString/custom_pages";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListZoneCustomPagesOptions model
    ListZoneCustomPagesOptions listZoneCustomPagesOptionsModel = new ListZoneCustomPagesOptions();

    // Invoke listZoneCustomPages() with a valid options model and verify the result
    Response<ListCustomPagesResp> response = customPagesService.listZoneCustomPages(listZoneCustomPagesOptionsModel).execute();
    assertNotNull(response);
    ListCustomPagesResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listZoneCustomPagesPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listZoneCustomPages operation with and without retries enabled
  @Test
  public void testListZoneCustomPagesWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testListZoneCustomPagesWOptions();

    customPagesService.disableRetries();
    testListZoneCustomPagesWOptions();
  }

  // Test the getZoneCustomPage operation with a valid options model parameter
  @Test
  public void testGetZoneCustomPageWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}}";
    String getZoneCustomPagePath = "/v1/testString/zones/testString/custom_pages/basic_challenge";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetZoneCustomPageOptions model
    GetZoneCustomPageOptions getZoneCustomPageOptionsModel = new GetZoneCustomPageOptions.Builder()
      .pageIdentifier("basic_challenge")
      .build();

    // Invoke getZoneCustomPage() with a valid options model and verify the result
    Response<CustomPageSpecificResp> response = customPagesService.getZoneCustomPage(getZoneCustomPageOptionsModel).execute();
    assertNotNull(response);
    CustomPageSpecificResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getZoneCustomPagePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getZoneCustomPage operation with and without retries enabled
  @Test
  public void testGetZoneCustomPageWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testGetZoneCustomPageWOptions();

    customPagesService.disableRetries();
    testGetZoneCustomPageWOptions();
  }

  // Test the getZoneCustomPage operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetZoneCustomPageNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    customPagesService.getZoneCustomPage(null).execute();
  }

  // Test the updateZoneCustomPage operation with a valid options model parameter
  @Test
  public void testUpdateZoneCustomPageWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]], \"result\": {\"id\": \"basic_challenge\", \"description\": \"Basic Challenge\", \"required_tokens\": [\"::CAPTCHA_BOX::\"], \"preview_target\": \"block:basic-sec-captcha\", \"created_on\": \"2019-03-28T02:39:06.656Z\", \"modified_on\": \"2019-04-01T07:17:18.358Z\", \"url\": \"https://www.example.com/basic_challenge_error.html\", \"state\": \"customized\"}}";
    String updateZoneCustomPagePath = "/v1/testString/zones/testString/custom_pages/basic_challenge";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateZoneCustomPageOptions model
    UpdateZoneCustomPageOptions updateZoneCustomPageOptionsModel = new UpdateZoneCustomPageOptions.Builder()
      .pageIdentifier("basic_challenge")
      .url("https://www.example.com/basic_challenge_error.html")
      .state("customized")
      .build();

    // Invoke updateZoneCustomPage() with a valid options model and verify the result
    Response<CustomPageSpecificResp> response = customPagesService.updateZoneCustomPage(updateZoneCustomPageOptionsModel).execute();
    assertNotNull(response);
    CustomPageSpecificResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateZoneCustomPagePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateZoneCustomPage operation with and without retries enabled
  @Test
  public void testUpdateZoneCustomPageWRetries() throws Throwable {
    customPagesService.enableRetries(4, 30);
    testUpdateZoneCustomPageWOptions();

    customPagesService.disableRetries();
    testUpdateZoneCustomPageWOptions();
  }

  // Test the updateZoneCustomPage operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateZoneCustomPageNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    customPagesService.updateZoneCustomPage(null).execute();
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
    customPagesService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    customPagesService = CustomPages.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    customPagesService.setServiceUrl(url);
  }
}