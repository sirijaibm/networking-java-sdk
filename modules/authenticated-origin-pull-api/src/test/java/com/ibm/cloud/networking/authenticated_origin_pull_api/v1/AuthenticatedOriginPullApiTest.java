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

package com.ibm.cloud.networking.authenticated_origin_pull_api.v1;

import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.AuthenticatedOriginPullApi;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.CertificatePack;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsRespResult;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameCertificatePack;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameOriginPullCertificateResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameOriginPullSettings;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListAllPerHostnameAuthenticatedOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListHostnameOriginPullCertificatesResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListHostnameOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListZoneOriginPullCertificatesOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ListZoneOriginPullCertificatesResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.SetHostnameOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.SetZoneOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.UploadHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.UploadZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.ZoneOriginPullCertificateResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.utils.TestUtilities;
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
 * Unit test class for the AuthenticatedOriginPullApi service.
 */
public class AuthenticatedOriginPullApiTest {

  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  protected MockWebServer server;
  protected AuthenticatedOriginPullApi authenticatedOriginPullApiService;

  // Construct the service with a null authenticator (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testConstructorWithNullAuthenticator() throws Throwable {
    final String serviceName = "testService";
    // Set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";
    new AuthenticatedOriginPullApi(crn, zoneIdentifier, serviceName, null);
  }


  // Test the getter for the crn global parameter
  @Test
  public void testGetCrn() throws Throwable {
    assertEquals(authenticatedOriginPullApiService.getCrn(), "testString");
  }


  // Test the getter for the zoneIdentifier global parameter
  @Test
  public void testGetZoneIdentifier() throws Throwable {
    assertEquals(authenticatedOriginPullApiService.getZoneIdentifier(), "testString");
  }

  // Test the getZoneOriginPullSettings operation with a valid options model parameter
  @Test
  public void testGetZoneOriginPullSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"enabled\": true}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String getZoneOriginPullSettingsPath = "/v1/testString/zones/testString/origin_tls_client_auth/settings";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetZoneOriginPullSettingsOptions model
    GetZoneOriginPullSettingsOptions getZoneOriginPullSettingsOptionsModel = new GetZoneOriginPullSettingsOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke getZoneOriginPullSettings() with a valid options model and verify the result
    Response<GetZoneOriginPullSettingsResp> response = authenticatedOriginPullApiService.getZoneOriginPullSettings(getZoneOriginPullSettingsOptionsModel).execute();
    assertNotNull(response);
    GetZoneOriginPullSettingsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getZoneOriginPullSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getZoneOriginPullSettings operation with and without retries enabled
  @Test
  public void testGetZoneOriginPullSettingsWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testGetZoneOriginPullSettingsWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testGetZoneOriginPullSettingsWOptions();
  }

  // Test the setZoneOriginPullSettings operation with a valid options model parameter
  @Test
  public void testSetZoneOriginPullSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"enabled\": true}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String setZoneOriginPullSettingsPath = "/v1/testString/zones/testString/origin_tls_client_auth/settings";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the SetZoneOriginPullSettingsOptions model
    SetZoneOriginPullSettingsOptions setZoneOriginPullSettingsOptionsModel = new SetZoneOriginPullSettingsOptions.Builder()
      .enabled(true)
      .xCorrelationId("testString")
      .build();

    // Invoke setZoneOriginPullSettings() with a valid options model and verify the result
    Response<GetZoneOriginPullSettingsResp> response = authenticatedOriginPullApiService.setZoneOriginPullSettings(setZoneOriginPullSettingsOptionsModel).execute();
    assertNotNull(response);
    GetZoneOriginPullSettingsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, setZoneOriginPullSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the setZoneOriginPullSettings operation with and without retries enabled
  @Test
  public void testSetZoneOriginPullSettingsWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testSetZoneOriginPullSettingsWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testSetZoneOriginPullSettingsWOptions();
  }

  // Test the listZoneOriginPullCertificates operation with a valid options model parameter
  @Test
  public void testListZoneOriginPullCertificatesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String listZoneOriginPullCertificatesPath = "/v1/testString/zones/testString/origin_tls_client_auth";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListZoneOriginPullCertificatesOptions model
    ListZoneOriginPullCertificatesOptions listZoneOriginPullCertificatesOptionsModel = new ListZoneOriginPullCertificatesOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke listZoneOriginPullCertificates() with a valid options model and verify the result
    Response<ListZoneOriginPullCertificatesResp> response = authenticatedOriginPullApiService.listZoneOriginPullCertificates(listZoneOriginPullCertificatesOptionsModel).execute();
    assertNotNull(response);
    ListZoneOriginPullCertificatesResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listZoneOriginPullCertificatesPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listZoneOriginPullCertificates operation with and without retries enabled
  @Test
  public void testListZoneOriginPullCertificatesWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testListZoneOriginPullCertificatesWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testListZoneOriginPullCertificatesWOptions();
  }

  // Test the uploadZoneOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testUploadZoneOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String uploadZoneOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UploadZoneOriginPullCertificateOptions model
    UploadZoneOriginPullCertificateOptions uploadZoneOriginPullCertificateOptionsModel = new UploadZoneOriginPullCertificateOptions.Builder()
      .certificate("-----BEGIN CERTIFICATE-----\\n......\\n-----END CERTIFICATE-----\\n")
      .privateKey("-----BEGIN RSA PRIVATE KEY-----\\n......\\n-----END RSA PRIVATE KEY-----\\n")
      .xCorrelationId("testString")
      .build();

    // Invoke uploadZoneOriginPullCertificate() with a valid options model and verify the result
    Response<ZoneOriginPullCertificateResp> response = authenticatedOriginPullApiService.uploadZoneOriginPullCertificate(uploadZoneOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    ZoneOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, uploadZoneOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the uploadZoneOriginPullCertificate operation with and without retries enabled
  @Test
  public void testUploadZoneOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testUploadZoneOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testUploadZoneOriginPullCertificateWOptions();
  }

  // Test the getZoneOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testGetZoneOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String getZoneOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetZoneOriginPullCertificateOptions model
    GetZoneOriginPullCertificateOptions getZoneOriginPullCertificateOptionsModel = new GetZoneOriginPullCertificateOptions.Builder()
      .certIdentifier("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke getZoneOriginPullCertificate() with a valid options model and verify the result
    Response<ZoneOriginPullCertificateResp> response = authenticatedOriginPullApiService.getZoneOriginPullCertificate(getZoneOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    ZoneOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getZoneOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getZoneOriginPullCertificate operation with and without retries enabled
  @Test
  public void testGetZoneOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testGetZoneOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testGetZoneOriginPullCertificateWOptions();
  }

  // Test the getZoneOriginPullCertificate operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetZoneOriginPullCertificateNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    authenticatedOriginPullApiService.getZoneOriginPullCertificate(null).execute();
  }

  // Test the deleteZoneOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testDeleteZoneOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String deleteZoneOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteZoneOriginPullCertificateOptions model
    DeleteZoneOriginPullCertificateOptions deleteZoneOriginPullCertificateOptionsModel = new DeleteZoneOriginPullCertificateOptions.Builder()
      .certIdentifier("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke deleteZoneOriginPullCertificate() with a valid options model and verify the result
    Response<ZoneOriginPullCertificateResp> response = authenticatedOriginPullApiService.deleteZoneOriginPullCertificate(deleteZoneOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    ZoneOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteZoneOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteZoneOriginPullCertificate operation with and without retries enabled
  @Test
  public void testDeleteZoneOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testDeleteZoneOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testDeleteZoneOriginPullCertificateWOptions();
  }

  // Test the deleteZoneOriginPullCertificate operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteZoneOriginPullCertificateNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    authenticatedOriginPullApiService.deleteZoneOriginPullCertificate(null).execute();
  }

  // Test the listAllPerHostnameAuthenticatedOriginPullSettings operation with a valid options model parameter
  @Test
  public void testListAllPerHostnameAuthenticatedOriginPullSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"hostname\": \"app.example.com\", \"cert_id\": \"2458ce5a-0c35-4c7f-82c7-8e9487d3ff60\", \"enabled\": true, \"status\": \"active\", \"created_at\": \"2100-01-01T05:20:00.000Z\", \"updated_at\": \"2100-01-01T05:20:00.000Z\", \"cert_status\": \"active\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"cert_uploaded_on\": \"2019-10-28T18:11:23.374Z\", \"cert_updated_at\": \"2100-01-01T05:20:00.000Z\", \"expires_on\": \"2100-01-01T05:20:00.000Z\"}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String listAllPerHostnameAuthenticatedOriginPullSettingsPath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListAllPerHostnameAuthenticatedOriginPullSettingsOptions model
    ListAllPerHostnameAuthenticatedOriginPullSettingsOptions listAllPerHostnameAuthenticatedOriginPullSettingsOptionsModel = new ListAllPerHostnameAuthenticatedOriginPullSettingsOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke listAllPerHostnameAuthenticatedOriginPullSettings() with a valid options model and verify the result
    Response<ListHostnameOriginPullSettingsResp> response = authenticatedOriginPullApiService.listAllPerHostnameAuthenticatedOriginPullSettings(listAllPerHostnameAuthenticatedOriginPullSettingsOptionsModel).execute();
    assertNotNull(response);
    ListHostnameOriginPullSettingsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listAllPerHostnameAuthenticatedOriginPullSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listAllPerHostnameAuthenticatedOriginPullSettings operation with and without retries enabled
  @Test
  public void testListAllPerHostnameAuthenticatedOriginPullSettingsWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testListAllPerHostnameAuthenticatedOriginPullSettingsWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testListAllPerHostnameAuthenticatedOriginPullSettingsWOptions();
  }

  // Test the setHostnameOriginPullSettings operation with a valid options model parameter
  @Test
  public void testSetHostnameOriginPullSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"hostname\": \"app.example.com\", \"cert_id\": \"2458ce5a-0c35-4c7f-82c7-8e9487d3ff60\", \"enabled\": true, \"status\": \"active\", \"created_at\": \"2100-01-01T05:20:00.000Z\", \"updated_at\": \"2100-01-01T05:20:00.000Z\", \"cert_status\": \"active\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"cert_uploaded_on\": \"2019-10-28T18:11:23.374Z\", \"cert_updated_at\": \"2100-01-01T05:20:00.000Z\", \"expires_on\": \"2100-01-01T05:20:00.000Z\"}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String setHostnameOriginPullSettingsPath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the HostnameOriginPullSettings model
    HostnameOriginPullSettings hostnameOriginPullSettingsModel = new HostnameOriginPullSettings.Builder()
      .hostname("app.example.com")
      .certId("2458ce5a-0c35-4c7f-82c7-8e9487d3ff60")
      .enabled(true)
      .build();

    // Construct an instance of the SetHostnameOriginPullSettingsOptions model
    SetHostnameOriginPullSettingsOptions setHostnameOriginPullSettingsOptionsModel = new SetHostnameOriginPullSettingsOptions.Builder()
      .config(java.util.Arrays.asList(hostnameOriginPullSettingsModel))
      .xCorrelationId("testString")
      .build();

    // Invoke setHostnameOriginPullSettings() with a valid options model and verify the result
    Response<ListHostnameOriginPullSettingsResp> response = authenticatedOriginPullApiService.setHostnameOriginPullSettings(setHostnameOriginPullSettingsOptionsModel).execute();
    assertNotNull(response);
    ListHostnameOriginPullSettingsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "PUT");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, setHostnameOriginPullSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the setHostnameOriginPullSettings operation with and without retries enabled
  @Test
  public void testSetHostnameOriginPullSettingsWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testSetHostnameOriginPullSettingsWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testSetHostnameOriginPullSettingsWOptions();
  }

  // Test the getHostnameOriginPullSettings operation with a valid options model parameter
  @Test
  public void testGetHostnameOriginPullSettingsWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"hostname\": \"app.example.com\", \"cert_id\": \"2458ce5a-0c35-4c7f-82c7-8e9487d3ff60\", \"enabled\": true, \"status\": \"active\", \"created_at\": \"2100-01-01T05:20:00.000Z\", \"updated_at\": \"2100-01-01T05:20:00.000Z\", \"cert_status\": \"active\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"cert_uploaded_on\": \"2019-10-28T18:11:23.374Z\", \"cert_updated_at\": \"2100-01-01T05:20:00.000Z\", \"expires_on\": \"2100-01-01T05:20:00.000Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String getHostnameOriginPullSettingsPath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetHostnameOriginPullSettingsOptions model
    GetHostnameOriginPullSettingsOptions getHostnameOriginPullSettingsOptionsModel = new GetHostnameOriginPullSettingsOptions.Builder()
      .hostname("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke getHostnameOriginPullSettings() with a valid options model and verify the result
    Response<GetHostnameOriginPullSettingsResp> response = authenticatedOriginPullApiService.getHostnameOriginPullSettings(getHostnameOriginPullSettingsOptionsModel).execute();
    assertNotNull(response);
    GetHostnameOriginPullSettingsResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getHostnameOriginPullSettingsPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getHostnameOriginPullSettings operation with and without retries enabled
  @Test
  public void testGetHostnameOriginPullSettingsWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testGetHostnameOriginPullSettingsWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testGetHostnameOriginPullSettingsWOptions();
  }

  // Test the getHostnameOriginPullSettings operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetHostnameOriginPullSettingsNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    authenticatedOriginPullApiService.getHostnameOriginPullSettings(null).execute();
  }

  // Test the listAllPerHostnameAuthenticatedOriginPullCertificates operation with a valid options model parameter
  @Test
  public void testListAllPerHostnameAuthenticatedOriginPullCertificatesWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": [{\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}], \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String listAllPerHostnameAuthenticatedOriginPullCertificatesPath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames/certificates";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions model
    ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions listAllPerHostnameAuthenticatedOriginPullCertificatesOptionsModel = new ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions.Builder()
      .xCorrelationId("testString")
      .build();

    // Invoke listAllPerHostnameAuthenticatedOriginPullCertificates() with a valid options model and verify the result
    Response<ListHostnameOriginPullCertificatesResp> response = authenticatedOriginPullApiService.listAllPerHostnameAuthenticatedOriginPullCertificates(listAllPerHostnameAuthenticatedOriginPullCertificatesOptionsModel).execute();
    assertNotNull(response);
    ListHostnameOriginPullCertificatesResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, listAllPerHostnameAuthenticatedOriginPullCertificatesPath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the listAllPerHostnameAuthenticatedOriginPullCertificates operation with and without retries enabled
  @Test
  public void testListAllPerHostnameAuthenticatedOriginPullCertificatesWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testListAllPerHostnameAuthenticatedOriginPullCertificatesWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testListAllPerHostnameAuthenticatedOriginPullCertificatesWOptions();
  }

  // Test the uploadHostnameOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testUploadHostnameOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String uploadHostnameOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames/certificates";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the UploadHostnameOriginPullCertificateOptions model
    UploadHostnameOriginPullCertificateOptions uploadHostnameOriginPullCertificateOptionsModel = new UploadHostnameOriginPullCertificateOptions.Builder()
      .certificate("-----BEGIN CERTIFICATE-----\\n......\\n-----END CERTIFICATE-----\\n")
      .privateKey("-----BEGIN RSA PRIVATE KEY-----\\n......\\n-----END RSA PRIVATE KEY-----\\n")
      .xCorrelationId("testString")
      .build();

    // Invoke uploadHostnameOriginPullCertificate() with a valid options model and verify the result
    Response<HostnameOriginPullCertificateResp> response = authenticatedOriginPullApiService.uploadHostnameOriginPullCertificate(uploadHostnameOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    HostnameOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "POST");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, uploadHostnameOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the uploadHostnameOriginPullCertificate operation with and without retries enabled
  @Test
  public void testUploadHostnameOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testUploadHostnameOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testUploadHostnameOriginPullCertificateWOptions();
  }

  // Test the getHostnameOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testGetHostnameOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String getHostnameOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames/certificates/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the GetHostnameOriginPullCertificateOptions model
    GetHostnameOriginPullCertificateOptions getHostnameOriginPullCertificateOptionsModel = new GetHostnameOriginPullCertificateOptions.Builder()
      .certIdentifier("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke getHostnameOriginPullCertificate() with a valid options model and verify the result
    Response<HostnameOriginPullCertificateResp> response = authenticatedOriginPullApiService.getHostnameOriginPullCertificate(getHostnameOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    HostnameOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "GET");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, getHostnameOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the getHostnameOriginPullCertificate operation with and without retries enabled
  @Test
  public void testGetHostnameOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testGetHostnameOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testGetHostnameOriginPullCertificateWOptions();
  }

  // Test the getHostnameOriginPullCertificate operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetHostnameOriginPullCertificateNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    authenticatedOriginPullApiService.getHostnameOriginPullCertificate(null).execute();
  }

  // Test the deleteHostnameOriginPullCertificate operation with a valid options model parameter
  @Test
  public void testDeleteHostnameOriginPullCertificateWOptions() throws Throwable {
    // Register a mock response
    String mockResponseBody = "{\"result\": {\"id\": \"0f405ba2-8c18-49eb-a30b-28b85427780f\", \"certificate\": \"-----BEGIN CERTIFICATE-----\n......\n-----END CERTIFICATE-----\n\", \"issuer\": \"GlobalSign\", \"signature\": \"SHA256WithRSA\", \"serial_number\": \"6743787633689793699141714808227354901\", \"status\": \"active\", \"expires_on\": \"2100-01-01T05:20:00Z\", \"uploaded_on\": \"2100-01-01T05:20:00Z\"}, \"success\": true, \"errors\": [\"errors\"], \"messages\": [\"messages\"]}";
    String deleteHostnameOriginPullCertificatePath = "/v1/testString/zones/testString/origin_tls_client_auth/hostnames/certificates/testString";
    server.enqueue(new MockResponse()
      .setHeader("Content-type", "application/json")
      .setResponseCode(200)
      .setBody(mockResponseBody));

    // Construct an instance of the DeleteHostnameOriginPullCertificateOptions model
    DeleteHostnameOriginPullCertificateOptions deleteHostnameOriginPullCertificateOptionsModel = new DeleteHostnameOriginPullCertificateOptions.Builder()
      .certIdentifier("testString")
      .xCorrelationId("testString")
      .build();

    // Invoke deleteHostnameOriginPullCertificate() with a valid options model and verify the result
    Response<HostnameOriginPullCertificateResp> response = authenticatedOriginPullApiService.deleteHostnameOriginPullCertificate(deleteHostnameOriginPullCertificateOptionsModel).execute();
    assertNotNull(response);
    HostnameOriginPullCertificateResp responseObj = response.getResult();
    assertNotNull(responseObj);

    // Verify the contents of the request sent to the mock server
    RecordedRequest request = server.takeRequest();
    assertNotNull(request);
    assertEquals(request.getMethod(), "DELETE");
    // Verify request path
    String parsedPath = TestUtilities.parseReqPath(request);
    assertEquals(parsedPath, deleteHostnameOriginPullCertificatePath);
    // Verify that there is no query string
    Map<String, String> query = TestUtilities.parseQueryString(request);
    assertNull(query);
  }

  // Test the deleteHostnameOriginPullCertificate operation with and without retries enabled
  @Test
  public void testDeleteHostnameOriginPullCertificateWRetries() throws Throwable {
    authenticatedOriginPullApiService.enableRetries(4, 30);
    testDeleteHostnameOriginPullCertificateWOptions();

    authenticatedOriginPullApiService.disableRetries();
    testDeleteHostnameOriginPullCertificateWOptions();
  }

  // Test the deleteHostnameOriginPullCertificate operation with a null options model (negative test)
  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testDeleteHostnameOriginPullCertificateNoOptions() throws Throwable {
    server.enqueue(new MockResponse());
    authenticatedOriginPullApiService.deleteHostnameOriginPullCertificate(null).execute();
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
    authenticatedOriginPullApiService = null;
  }

  // Constructs an instance of the service to be used by the tests
  public void constructClientService() {
    System.setProperty("TESTSERVICE_AUTH_TYPE", "noAuth");
    final String serviceName = "testService";
    // set mock values for global params
    String crn = "testString";
    String zoneIdentifier = "testString";

    authenticatedOriginPullApiService = AuthenticatedOriginPullApi.newInstance(crn, zoneIdentifier, serviceName);
    String url = server.url("/").toString();
    authenticatedOriginPullApiService.setServiceUrl(url);
  }
}