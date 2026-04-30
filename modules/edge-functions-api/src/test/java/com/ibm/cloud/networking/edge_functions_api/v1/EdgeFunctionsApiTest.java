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

package com.ibm.cloud.networking.edge_functions_api.v1;

import com.ibm.cloud.networking.edge_functions_api.v1.EdgeFunctionsApi;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.EdgeFunctionsActionId;
import com.ibm.cloud.networking.edge_functions_api.v1.model.EdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.EdgeFunctionsTriggerId;
import com.ibm.cloud.networking.edge_functions_api.v1.model.EdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.GetEdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsActionsOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsActionsResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsTriggersOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.ListEdgeFunctionsTriggersResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.UpdateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.utils.TestUtilities;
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
 * Unit test class for the EdgeFunctionsApi service.
 */
public class EdgeFunctionsApiTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected EdgeFunctionsApi edgeFunctionsApiService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new EdgeFunctionsApi(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(edgeFunctionsApiService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(edgeFunctionsApiService.getZoneIdentifier(), "testString");
  }

  // Test the listEdgeFunctionsActions operation with a valid options model parameter
  @Test
  public void testListEdgeFunctionsActionsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"script\": \"addEventListener('fetch', event => { event.respondWith(fetch(event.request)) })\", \"etag\": \"ea95132c15732412d22c1476fa83f27a\", \"handlers\": [\"fetch\"], \"modified_on\": \"2100-01-01T05:20:00.000Z\", \"created_on\": \"2100-01-01T05:20:00.000Z\", \"routes\": [{\"id\": \"9a7806061c88ada191ed06f989cc3dac\", \"pattern\": \"example.net/*\", \"script\": \"this-is_my_script-01\", \"request_limit_fail_open\": false}]}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String listEdgeFunctionsActionsPath = "/v1/testString/workers/scripts";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListEdgeFunctionsActionsOptions model
    ListEdgeFunctionsActionsOptions listEdgeFunctionsActionsOptionsModel = new ListEdgeFunctionsActionsOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke listEdgeFunctionsActions() with a valid options model and verify the result
    Response<ListEdgeFunctionsActionsResp> response = edgeFunctionsApiService.listEdgeFunctionsActions(listEdgeFunctionsActionsOptionsModel).execute();
    assertNotNull(response);
    ListEdgeFunctionsActionsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listEdgeFunctionsActionsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listEdgeFunctionsActions operation with and without retries enabled
  @Test
  public void testListEdgeFunctionsActionsWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testListEdgeFunctionsActionsWOptions();

    edgeFunctionsApiService.disableRetries();
    testListEdgeFunctionsActionsWOptions();
  }

  // Test the updateEdgeFunctionsAction operation with a valid options model parameter
  @Test
  public void testUpdateEdgeFunctionsActionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"script\": \"addEventListener('fetch', event => { event.respondWith(fetch(event.request)) })\", \"etag\": \"ea95132c15732412d22c1476fa83f27a\", \"handlers\": [\"fetch\"], \"modified_on\": \"2100-01-01T05:20:00.000Z\", \"created_on\": \"2100-01-01T05:20:00.000Z\", \"routes\": [{\"id\": \"9a7806061c88ada191ed06f989cc3dac\", \"pattern\": \"example.net/*\", \"script\": \"this-is_my_script-01\", \"request_limit_fail_open\": false}]}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String updateEdgeFunctionsActionPath = "/v1/testString/workers/scripts/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateEdgeFunctionsActionOptions model
    UpdateEdgeFunctionsActionOptions updateEdgeFunctionsActionOptionsModel = new UpdateEdgeFunctionsActionOptions.Builder()
      .scriptName("testString")
      .edgeFunctionsAction(TestUtilities.createMockStream("This is a mock file."))
      .xCorrelationId("testString")
      .build();

    // Invoke updateEdgeFunctionsAction() with a valid options model and verify the result
    Response<GetEdgeFunctionsActionResp> response = edgeFunctionsApiService.updateEdgeFunctionsAction(updateEdgeFunctionsActionOptionsModel).execute();
    assertNotNull(response);
    GetEdgeFunctionsActionResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateEdgeFunctionsActionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateEdgeFunctionsAction operation with and without retries enabled
  @Test
  public void testUpdateEdgeFunctionsActionWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testUpdateEdgeFunctionsActionWOptions();

    edgeFunctionsApiService.disableRetries();
    testUpdateEdgeFunctionsActionWOptions();
  }

  // Test the updateEdgeFunctionsAction operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateEdgeFunctionsActionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.updateEdgeFunctionsAction(null).execute();
  }

  // Test the getEdgeFunctionsAction operation with a valid options model parameter
  @Test
  public void testGetEdgeFunctionsActionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "This is a mock binary response.";
    String getEdgeFunctionsActionPath = "/v1/testString/workers/scripts/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/javascript")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetEdgeFunctionsActionOptions model
    GetEdgeFunctionsActionOptions getEdgeFunctionsActionOptionsModel = new GetEdgeFunctionsActionOptions.Builder()
      .scriptName("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke getEdgeFunctionsAction() with a valid options model and verify the result
    Response<InputStream> response = edgeFunctionsApiService.getEdgeFunctionsAction(getEdgeFunctionsActionOptionsModel).execute();
    assertNotNull(response);
    try (InputStream responseObj = response.getResult();) {
      assertNotNull(responseObj);
    }

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getEdgeFunctionsActionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getEdgeFunctionsAction operation with and without retries enabled
  @Test
  public void testGetEdgeFunctionsActionWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testGetEdgeFunctionsActionWOptions();

    edgeFunctionsApiService.disableRetries();
    testGetEdgeFunctionsActionWOptions();
  }

  // Test the getEdgeFunctionsAction operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetEdgeFunctionsActionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.getEdgeFunctionsAction(null).execute();
  }

  // Test the deleteEdgeFunctionsAction operation with a valid options model parameter
  @Test
  public void testDeleteEdgeFunctionsActionWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"9a7806061c88ada191ed06f989cc3dac\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String deleteEdgeFunctionsActionPath = "/v1/testString/workers/scripts/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteEdgeFunctionsActionOptions model
    DeleteEdgeFunctionsActionOptions deleteEdgeFunctionsActionOptionsModel = new DeleteEdgeFunctionsActionOptions.Builder()
      .scriptName("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke deleteEdgeFunctionsAction() with a valid options model and verify the result
    Response<DeleteEdgeFunctionsActionResp> response = edgeFunctionsApiService.deleteEdgeFunctionsAction(deleteEdgeFunctionsActionOptionsModel).execute();
    assertNotNull(response);
    DeleteEdgeFunctionsActionResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteEdgeFunctionsActionPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteEdgeFunctionsAction operation with and without retries enabled
  @Test
  public void testDeleteEdgeFunctionsActionWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testDeleteEdgeFunctionsActionWOptions();

    edgeFunctionsApiService.disableRetries();
    testDeleteEdgeFunctionsActionWOptions();
  }

  // Test the deleteEdgeFunctionsAction operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteEdgeFunctionsActionNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.deleteEdgeFunctionsAction(null).execute();
  }

  // Test the createEdgeFunctionsTrigger operation with a valid options model parameter
  @Test
  public void testCreateEdgeFunctionsTriggerWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"9a7806061c88ada191ed06f989cc3dac\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String createEdgeFunctionsTriggerPath = "/v1/testString/zones/testString/workers/routes";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the CreateEdgeFunctionsTriggerOptions model
    CreateEdgeFunctionsTriggerOptions createEdgeFunctionsTriggerOptionsModel = new CreateEdgeFunctionsTriggerOptions.Builder()
      .pattern("example.net/*")
      .script("this-is_my_script-01")
      .xCorrelationId("testString")
      .build();

    // Invoke createEdgeFunctionsTrigger() with a valid options model and verify the result
    Response<CreateEdgeFunctionsTriggerResp> response = edgeFunctionsApiService.createEdgeFunctionsTrigger(createEdgeFunctionsTriggerOptionsModel).execute();
    assertNotNull(response);
    CreateEdgeFunctionsTriggerResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, createEdgeFunctionsTriggerPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the createEdgeFunctionsTrigger operation with and without retries enabled
  @Test
  public void testCreateEdgeFunctionsTriggerWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testCreateEdgeFunctionsTriggerWOptions();

    edgeFunctionsApiService.disableRetries();
    testCreateEdgeFunctionsTriggerWOptions();
  }

  // Test the listEdgeFunctionsTriggers operation with a valid options model parameter
  @Test
  public void testListEdgeFunctionsTriggersWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"id\": \"9a7806061c88ada191ed06f989cc3dac\", \"pattern\": \"example.net/*\", \"script\": \"this-is_my_script-01\", \"request_limit_fail_open\": false}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String listEdgeFunctionsTriggersPath = "/v1/testString/zones/testString/workers/routes";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListEdgeFunctionsTriggersOptions model
    ListEdgeFunctionsTriggersOptions listEdgeFunctionsTriggersOptionsModel = new ListEdgeFunctionsTriggersOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke listEdgeFunctionsTriggers() with a valid options model and verify the result
    Response<ListEdgeFunctionsTriggersResp> response = edgeFunctionsApiService.listEdgeFunctionsTriggers(listEdgeFunctionsTriggersOptionsModel).execute();
    assertNotNull(response);
    ListEdgeFunctionsTriggersResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listEdgeFunctionsTriggersPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listEdgeFunctionsTriggers operation with and without retries enabled
  @Test
  public void testListEdgeFunctionsTriggersWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testListEdgeFunctionsTriggersWOptions();

    edgeFunctionsApiService.disableRetries();
    testListEdgeFunctionsTriggersWOptions();
  }

  // Test the getEdgeFunctionsTrigger operation with a valid options model parameter
  @Test
  public void testGetEdgeFunctionsTriggerWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"9a7806061c88ada191ed06f989cc3dac\", \"pattern\": \"example.net/*\", \"script\": \"this-is_my_script-01\", \"request_limit_fail_open\": false}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String getEdgeFunctionsTriggerPath = "/v1/testString/zones/testString/workers/routes/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetEdgeFunctionsTriggerOptions model
    GetEdgeFunctionsTriggerOptions getEdgeFunctionsTriggerOptionsModel = new GetEdgeFunctionsTriggerOptions.Builder()
      .routeId("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke getEdgeFunctionsTrigger() with a valid options model and verify the result
    Response<GetEdgeFunctionsTriggerResp> response = edgeFunctionsApiService.getEdgeFunctionsTrigger(getEdgeFunctionsTriggerOptionsModel).execute();
    assertNotNull(response);
    GetEdgeFunctionsTriggerResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getEdgeFunctionsTriggerPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getEdgeFunctionsTrigger operation with and without retries enabled
  @Test
  public void testGetEdgeFunctionsTriggerWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testGetEdgeFunctionsTriggerWOptions();

    edgeFunctionsApiService.disableRetries();
    testGetEdgeFunctionsTriggerWOptions();
  }

  // Test the getEdgeFunctionsTrigger operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetEdgeFunctionsTriggerNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.getEdgeFunctionsTrigger(null).execute();
  }

  // Test the updateEdgeFunctionsTrigger operation with a valid options model parameter
  @Test
  public void testUpdateEdgeFunctionsTriggerWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"9a7806061c88ada191ed06f989cc3dac\", \"pattern\": \"example.net/*\", \"script\": \"this-is_my_script-01\", \"request_limit_fail_open\": false}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String updateEdgeFunctionsTriggerPath = "/v1/testString/zones/testString/workers/routes/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateEdgeFunctionsTriggerOptions model
    UpdateEdgeFunctionsTriggerOptions updateEdgeFunctionsTriggerOptionsModel = new UpdateEdgeFunctionsTriggerOptions.Builder()
      .routeId("testString")
      .pattern("example.net/*")
      .script("this-is_my_script-01")
      .xCorrelationId("testString")
      .build();

    // Invoke updateEdgeFunctionsTrigger() with a valid options model and verify the result
    Response<GetEdgeFunctionsTriggerResp> response = edgeFunctionsApiService.updateEdgeFunctionsTrigger(updateEdgeFunctionsTriggerOptionsModel).execute();
    assertNotNull(response);
    GetEdgeFunctionsTriggerResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateEdgeFunctionsTriggerPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateEdgeFunctionsTrigger operation with and without retries enabled
  @Test
  public void testUpdateEdgeFunctionsTriggerWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testUpdateEdgeFunctionsTriggerWOptions();

    edgeFunctionsApiService.disableRetries();
    testUpdateEdgeFunctionsTriggerWOptions();
  }

  // Test the updateEdgeFunctionsTrigger operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateEdgeFunctionsTriggerNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.updateEdgeFunctionsTrigger(null).execute();
  }

  // Test the deleteEdgeFunctionsTrigger operation with a valid options model parameter
  @Test
  public void testDeleteEdgeFunctionsTriggerWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"9a7806061c88ada191ed06f989cc3dac\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String deleteEdgeFunctionsTriggerPath = "/v1/testString/zones/testString/workers/routes/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteEdgeFunctionsTriggerOptions model
    DeleteEdgeFunctionsTriggerOptions deleteEdgeFunctionsTriggerOptionsModel = new DeleteEdgeFunctionsTriggerOptions.Builder()
      .routeId("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke deleteEdgeFunctionsTrigger() with a valid options model and verify the result
    Response<CreateEdgeFunctionsTriggerResp> response = edgeFunctionsApiService.deleteEdgeFunctionsTrigger(deleteEdgeFunctionsTriggerOptionsModel).execute();
    assertNotNull(response);
    CreateEdgeFunctionsTriggerResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteEdgeFunctionsTriggerPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteEdgeFunctionsTrigger operation with and without retries enabled
  @Test
  public void testDeleteEdgeFunctionsTriggerWRetries() throws Throwable {
    edgeFunctionsApiService.enableRetries(4, 30);
    testDeleteEdgeFunctionsTriggerWOptions();

    edgeFunctionsApiService.disableRetries();
    testDeleteEdgeFunctionsTriggerWOptions();
  }

  // Test the deleteEdgeFunctionsTrigger operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteEdgeFunctionsTriggerNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    edgeFunctionsApiService.deleteEdgeFunctionsTrigger(null).execute();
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
    edgeFunctionsApiService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    edgeFunctionsApiService = EdgeFunctionsApi.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    edgeFunctionsApiService.setServiceUrl(url);
  }
}