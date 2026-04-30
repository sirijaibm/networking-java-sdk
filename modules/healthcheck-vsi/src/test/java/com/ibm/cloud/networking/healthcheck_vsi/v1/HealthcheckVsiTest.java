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

package com.ibm.cloud.networking.healthcheck_vsi.v1;

import com.ibm.cloud.networking.healthcheck_vsi.v1.HealthcheckVsi;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.AppStatus;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.CustomNetwork;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.EditHealtcheckVsiOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckOrigin;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckVsi;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateAppStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateOriginStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;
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
 * Unit test class for the HealthcheckVsi service.
 */
public class HealthcheckVsiTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected HealthcheckVsi healthcheckVsiService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    new HealthcheckVsi(serviceName, null);
  }

  // Test the editHealtcheckVsi operation with a valid options model parameter
  @Test
  public void testEditHealtcheckVsiWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"id\": \"2d0f862b-67cc-41f3-b6a2-59860d0aa90e\", \"created_on\": \"2019-01-01T05:20:00.123Z\", \"modified_on\": \"2019-01-01T05:20:00.123Z\", \"vsi_id\": \"1407a753-a93f-4bb0-9784-bcfc269ee1b3\", \"state\": \"PROVISIONING\", \"management_address\": \"10.10.1.1\", \"management_subnet\": \"1407a753-a93f-4bb0-9784-bcfc269ee1b3\", \"name\": \"healthcheck-vsi-us-south-0001\", \"login_credentials\": \"credential\", \"region\": \"us-south\", \"az\": \"us-south-1\", \"customer_networks\": [{\"vpc\": \"crn:v1:bluemix:public:is:us-south:a/bcf1865e99742d38d2d5fc3fb80a5496::vpc:r0006-6e6cc326-04d1-4c99-a289-efb3ae4193d6\", \"id\": \"6e6cc326-04d1-4c99-a289-efb3ae4193d6\", \"ipv4_cidr_block\": \"10.10.1.1/24\", \"ipv4_address\": \"10.10.1.1\"}], \"performance_profile\": \"bx2-2x8\"}";
    String editHealtcheckVsiPath = "/healthcheck/vsi/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the CustomNetwork model
    CustomNetwork customNetworkModel = new CustomNetwork.Builder()
      .vpc("crn:v1:bluemix:public:is:us-south:a/bcf1865e99742d38d2d5fc3fb80a5496::vpc:r0006-6e6cc326-04d1-4c99-a289-efb3ae4193d6")
      .id("6e6cc326-04d1-4c99-a289-efb3ae4193d6")
      .ipv4CidrBlock("10.10.1.1/24")
      .ipv4Address("10.10.1.1")
      .build();

    // Construct an instance of the EditHealtcheckVsiOptions model
    EditHealtcheckVsiOptions editHealtcheckVsiOptionsModel = new EditHealtcheckVsiOptions.Builder()
      .vsiDocId("testString")
      .vsiId("1407a753-a93f-4bb0-9784-bcfc269ee1b3")
      .state("PROVISIONING")
      .managementAddress("10.10.1.1")
      .managementSubnet("1407a753-a93f-4bb0-9784-bcfc269ee1b3")
      .name("healthcheck-vsi-us-south-0001")
      .loginCredentials("credential")
      .region("us-south")
      .az("us-south-1")
      .customerNetworks(java.util.Arrays.asList(customNetworkModel))
      .performanceProfile("bx2-2x8")
      .xCorrelationId("testString")
      .build();

    // Invoke editHealtcheckVsi() with a valid options model and verify the result
    Response<HealthcheckVsi> response = healthcheckVsiService.editHealtcheckVsi(editHealtcheckVsiOptionsModel).execute();
    assertNotNull(response);
    HealthcheckVsi responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, editHealtcheckVsiPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the editHealtcheckVsi operation with and without retries enabled
  @Test
  public void testEditHealtcheckVsiWRetries() throws Throwable {
    healthcheckVsiService.enableRetries(4, 30);
    testEditHealtcheckVsiWOptions();

    healthcheckVsiService.disableRetries();
    testEditHealtcheckVsiWOptions();
  }

  // Test the editHealtcheckVsi operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testEditHealtcheckVsiNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    healthcheckVsiService.editHealtcheckVsi(null).execute();
  }

  // Test the updateOriginStatus operation with a valid options model parameter
  @Test
  public void testUpdateOriginStatusWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"status\": \"UP\", \"health_failure_reason\": \"SUCCESS\"}";
    String updateOriginStatusPath = "/healthcheck/vsi/testString/origins/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateOriginStatusOptions model
    UpdateOriginStatusOptions updateOriginStatusOptionsModel = new UpdateOriginStatusOptions.Builder()
      .vsiDocId("testString")
      .originDocId("testString")
      .status("UP")
      .healthFailureReason("SUCCESS")
      .xCorrelationId("testString")
      .build();

    // Invoke updateOriginStatus() with a valid options model and verify the result
    Response<HealthcheckOrigin> response = healthcheckVsiService.updateOriginStatus(updateOriginStatusOptionsModel).execute();
    assertNotNull(response);
    HealthcheckOrigin responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateOriginStatusPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateOriginStatus operation with and without retries enabled
  @Test
  public void testUpdateOriginStatusWRetries() throws Throwable {
    healthcheckVsiService.enableRetries(4, 30);
    testUpdateOriginStatusWOptions();

    healthcheckVsiService.disableRetries();
    testUpdateOriginStatusWOptions();
  }

  // Test the updateOriginStatus operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateOriginStatusNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    healthcheckVsiService.updateOriginStatus(null).execute();
  }

  // Test the updateAppStatus operation with a valid options model parameter
  @Test
  public void testUpdateAppStatusWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"application\": \"custom-resolver\", \"health\": true, \"subnet_crn\": \"crn:v1:staging:public:is:us-south-3:a/bcf1865e99742d38d2d5fc3fb80a5496::subnet:0736-a700f01d-179d-4cfe-be26-56b4ff64f0f5\"}";
    String updateAppStatusPath = "/healthcheck/vsi/testString/application";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UpdateAppStatusOptions model
    UpdateAppStatusOptions updateAppStatusOptionsModel = new UpdateAppStatusOptions.Builder()
      .vsiDocId("testString")
      .application("custom-resolver")
      .health(true)
      .subnetCrn("crn:v1:staging:public:is:us-south-3:a/bcf1865e99742d38d2d5fc3fb80a5496::subnet:0736-a700f01d-179d-4cfe-be26-56b4ff64f0f5")
      .xCorrelationId("testString")
      .build();

    // Invoke updateAppStatus() with a valid options model and verify the result
    Response<AppStatus> response = healthcheckVsiService.updateAppStatus(updateAppStatusOptionsModel).execute();
    assertNotNull(response);
    AppStatus responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PATCH");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, updateAppStatusPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the updateAppStatus operation with and without retries enabled
  @Test
  public void testUpdateAppStatusWRetries() throws Throwable {
    healthcheckVsiService.enableRetries(4, 30);
    testUpdateAppStatusWOptions();

    healthcheckVsiService.disableRetries();
    testUpdateAppStatusWOptions();
  }

  // Test the updateAppStatus operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdateAppStatusNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    healthcheckVsiService.updateAppStatus(null).execute();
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
    healthcheckVsiService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";

    healthcheckVsiService = HealthcheckVsi.newInstance(serviceName);
    String url = server.url("/").toString();
    healthcheckVsiService.setServiceUrl(url);
  }
}