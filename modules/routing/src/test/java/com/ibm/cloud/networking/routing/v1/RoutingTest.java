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

package com.ibm.cloud.networking.routing.v1;

import com.ibm.cloud.networking.routing.v1.Routing;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingLatencyColosOptions;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingLatencyOptions;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingTieredCachingOptions;
import com.ibm.cloud.networking.routing.v1.model.GetSmartRoutingOptions;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosRespResult;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosRespResultFeaturesItem;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosRespResultFeaturesItemGeometry;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyRespResult;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyRespResultData;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyRespResultRange;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyRespResultTimeRange;
import com.ibm.cloud.networking.routing.v1.model.RoutingTieredCachingResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingTieredCachingRespResult;
import com.ibm.cloud.networking.routing.v1.model.SmartRoutingResp;
import com.ibm.cloud.networking.routing.v1.model.SmartRoutingRespResult;
import com.ibm.cloud.networking.routing.v1.model.UpdateRoutingTieredCachingOptions;
import com.ibm.cloud.networking.routing.v1.model.UpdateSmartRoutingOptions;
import com.ibm.cloud.networking.routing.v1.utils.TestUtilities;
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
 * Unit test class for the Routing service.
 */
public class RoutingTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected Routing routingService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new Routing(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(routingService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(routingService.getZoneIdentifier(), "testString");
  }

  // Test the getSmartRouting operation with a valid options model parameter
  @Test
  public void testGetSmartRoutingWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"smart_routing\", \"value\": \"off\", \"editable\": true, \"modified_on\": \"2019-01-01T12:00:00.000Z\"}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String getSmartRoutingPath = "/v1/testString/zones/testString/routing/smart_routing";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetSmartRoutingOptions model
    GetSmartRoutingOptions getSmartRoutingOptionsModel = new GetSmartRoutingOptions();

    // Invoke getSmartRouting() with a valid options model and verify the result
    Response<SmartRoutingResp> response = routingService.getSmartRouting(getSmartRoutingOptionsModel).execute();
    assertNotNull(response);
    SmartRoutingResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getSmartRoutingPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getSmartRouting operation with and without retries enabled
  @Test
  public void testGetSmartRoutingWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testGetSmartRoutingWOptions();

    routingService.disableRetries();
    testGetSmartRoutingWOptions();
  }

  // Test the updateSmartRouting operation with a valid options model parameter
  @Test
  public void testUpdateSmartRoutingWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"smart_routing\", \"value\": \"off\", \"editable\": true, \"modified_on\": \"2019-01-01T12:00:00.000Z\"}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String updateSmartRoutingPath = "/v1/testString/zones/testString/routing/smart_routing";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateSmartRoutingOptions model
    UpdateSmartRoutingOptions updateSmartRoutingOptionsModel = new UpdateSmartRoutingOptions.Builder()
      .value("off")
      .build();

    // Invoke updateSmartRouting() with a valid options model and verify the result
    Response<SmartRoutingResp> response = routingService.updateSmartRouting(updateSmartRoutingOptionsModel).execute();
    assertNotNull(response);
    SmartRoutingResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateSmartRoutingPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateSmartRouting operation with and without retries enabled
  @Test
  public void testUpdateSmartRoutingWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testUpdateSmartRoutingWOptions();

    routingService.disableRetries();
    testUpdateSmartRoutingWOptions();
  }

  // Test the getRoutingTieredCaching operation with a valid options model parameter
  @Test
  public void testGetRoutingTieredCachingWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"tiered_caching\", \"value\": \"on\", \"editable\": true, \"modified_on\": \"2019-01-01T12:00:00.000Z\"}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String getRoutingTieredCachingPath = "/v1/testString/zones/testString/routing/tiered_caching";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetRoutingTieredCachingOptions model
    GetRoutingTieredCachingOptions getRoutingTieredCachingOptionsModel = new GetRoutingTieredCachingOptions();

    // Invoke getRoutingTieredCaching() with a valid options model and verify the result
    Response<RoutingTieredCachingResp> response = routingService.getRoutingTieredCaching(getRoutingTieredCachingOptionsModel).execute();
    assertNotNull(response);
    RoutingTieredCachingResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getRoutingTieredCachingPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getRoutingTieredCaching operation with and without retries enabled
  @Test
  public void testGetRoutingTieredCachingWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testGetRoutingTieredCachingWOptions();

    routingService.disableRetries();
    testGetRoutingTieredCachingWOptions();
  }

  // Test the updateRoutingTieredCaching operation with a valid options model parameter
  @Test
  public void testUpdateRoutingTieredCachingWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"tiered_caching\", \"value\": \"on\", \"editable\": true, \"modified_on\": \"2019-01-01T12:00:00.000Z\"}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String updateRoutingTieredCachingPath = "/v1/testString/zones/testString/routing/tiered_caching";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateRoutingTieredCachingOptions model
    UpdateRoutingTieredCachingOptions updateRoutingTieredCachingOptionsModel = new UpdateRoutingTieredCachingOptions.Builder()
      .value("on")
      .build();

    // Invoke updateRoutingTieredCaching() with a valid options model and verify the result
    Response<RoutingTieredCachingResp> response = routingService.updateRoutingTieredCaching(updateRoutingTieredCachingOptionsModel).execute();
    assertNotNull(response);
    RoutingTieredCachingResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateRoutingTieredCachingPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateRoutingTieredCaching operation with and without retries enabled
  @Test
  public void testUpdateRoutingTieredCachingWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testUpdateRoutingTieredCachingWOptions();

    routingService.disableRetries();
    testUpdateRoutingTieredCachingWOptions();
  }

  // Test the getRoutingLatency operation with a valid options model parameter
  @Test
  public void testGetRoutingLatencyWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"percent_smart_routed\": 63.4, \"bins\": 10, \"range\": {\"min\": 0, \"max\": 1500}, \"time_range\": {\"min\": \"2019-01-01T12:00:00.000Z\", \"max\": \"2019-01-01T12:00:00.000Z\"}, \"data\": {\"lable\": [\"lable\"], \"counts\": [6], \"averages\": [8]}}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String getRoutingLatencyPath = "/v1/testString/zones/testString/routing/latency";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetRoutingLatencyOptions model
    GetRoutingLatencyOptions getRoutingLatencyOptionsModel = new GetRoutingLatencyOptions.Builder()
      .bins(Long.valueOf("50"))
      .build();

    // Invoke getRoutingLatency() with a valid options model and verify the result
    Response<RoutingLatencyResp> response = routingService.getRoutingLatency(getRoutingLatencyOptionsModel).execute();
    assertNotNull(response);
    RoutingLatencyResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getRoutingLatencyPath);
    // Verify query params
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNotNull(query);
    assertEquals(Long.valueOf(query.get("bins")), Long.valueOf("50"));
  }

  // Test the getRoutingLatency operation with and without retries enabled
  @Test
  public void testGetRoutingLatencyWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testGetRoutingLatencyWOptions();

    routingService.disableRetries();
    testGetRoutingLatencyWOptions();
  }

  // Test the getRoutingLatencyColos operation with a valid options model parameter
  @Test
  public void testGetRoutingLatencyColosWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"type\": \"FeatureCollection\", \"features\": [{\"code\": \"EWR\", \"smart_routing_req_count\": 6696990, \"pct_avg_change\": 0.06003951841343536, \"no_smart_routing_avg\": 651.7771493198342, \"smart_routing_avg\": 690.9095354778789, \"geometry\": {\"coordinates\": [11], \"type\": \"Point\"}}]}, \"success\": true, \"errors\": [[\"errors\"]], \"messages\": [[\"messages\"]]}";
    String getRoutingLatencyColosPath = "/v1/testString/zones/testString/routing/latency/colos";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetRoutingLatencyColosOptions model
    GetRoutingLatencyColosOptions getRoutingLatencyColosOptionsModel = new GetRoutingLatencyColosOptions();

    // Invoke getRoutingLatencyColos() with a valid options model and verify the result
    Response<RoutingLatencyColosResp> response = routingService.getRoutingLatencyColos(getRoutingLatencyColosOptionsModel).execute();
    assertNotNull(response);
    RoutingLatencyColosResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getRoutingLatencyColosPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getRoutingLatencyColos operation with and without retries enabled
  @Test
  public void testGetRoutingLatencyColosWRetries() throws Throwable {
    routingService.enableRetries(4, 30);
    testGetRoutingLatencyColosWOptions();

    routingService.disableRetries();
    testGetRoutingLatencyColosWOptions();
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
    routingService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    routingService = Routing.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    routingService.setServiceUrl(url);
  }
}