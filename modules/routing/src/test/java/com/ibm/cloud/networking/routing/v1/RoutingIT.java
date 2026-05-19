/*
 * (C) Copyright IBM Corp. 2020.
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

import com.ibm.cloud.networking.routing.v1.model.GetSmartRoutingOptions;
import com.ibm.cloud.networking.routing.v1.model.SmartRoutingResp;
import com.ibm.cloud.networking.routing.v1.model.SmartRoutingRespResult;
import com.ibm.cloud.networking.routing.v1.model.UpdateSmartRoutingOptions;
import com.ibm.cloud.networking.routing.v1.utils.TestUtilities;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.CredentialUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingLatencyColosOptions;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingLatencyOptions;
import com.ibm.cloud.networking.routing.v1.model.GetRoutingTieredCachingOptions;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyColosRespResult;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingLatencyRespResult;
import com.ibm.cloud.networking.routing.v1.model.RoutingTieredCachingResp;
import com.ibm.cloud.networking.routing.v1.model.RoutingTieredCachingRespResult;
import com.ibm.cloud.networking.routing.v1.model.UpdateRoutingTieredCachingOptions;

/**
 * Integration test class for the Routing service.
 */
public class RoutingIT extends SdkIntegrationTestBase {
  public Routing service = null;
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
      service = Routing.newInstance(crn, zoneIdentifier, serviceName);
    } catch (Exception e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
    System.out.println("Setup complete.");
  }

  @Test
  public void testGetSmartRouting() throws Exception {
    try {
      GetSmartRoutingOptions getSmartRoutingOptions = new GetSmartRoutingOptions();

      // Invoke operation
      Response<SmartRoutingResp> response = service.getSmartRouting(getSmartRoutingOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SmartRoutingResp smartRoutingRespResult = response.getResult();

      assertNotNull(smartRoutingRespResult);
    } catch (ServiceResponseException e) {
        fail(String.format("Service returned status code %d: %s\nError details: %s",
          e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test
  public void testUpdateSmartRouting() throws Exception {
    try {
      UpdateSmartRoutingOptions updateSmartRoutingOptions = new UpdateSmartRoutingOptions.Builder()
      .value("on")
      .build();

      // Invoke operation
      Response<SmartRoutingResp> response = service.updateSmartRouting(updateSmartRoutingOptions).execute();
      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      SmartRoutingResp smartRoutingRespResult = response.getResult();

      assertNotNull(smartRoutingRespResult);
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

  @Test
    public void testGetRoutingLatency() throws Exception {
      try {
        GetRoutingLatencyOptions getRoutingLatencyOptions = new GetRoutingLatencyOptions.Builder()
          .bins(Long.valueOf("50"))
          .build();

        // Invoke operation
        Response<RoutingLatencyResp> response = service.getRoutingLatency(getRoutingLatencyOptions).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        RoutingLatencyResp routingLatencyRespResult = response.getResult();
        RoutingLatencyRespResult result = routingLatencyRespResult.getResult();

        assertNotNull(routingLatencyRespResult);
        assertNotNull(result);
        assertNotNull(result.getBins());
        assertNotNull(result.getRange());
        assertNotNull(result.getTimeRange());
        assertNotNull(result.getData());
      } catch (ServiceResponseException e) {
          fail(String.format("Service returned status code %d: %s\nError details: %s",
            e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }

    @Test
    public void testGetRoutingLatencyColos() throws Exception {
      try {
        GetRoutingLatencyColosOptions getRoutingLatencyColosOptions = new GetRoutingLatencyColosOptions();

        // Invoke operation
        Response<RoutingLatencyColosResp> response = service.getRoutingLatencyColos(getRoutingLatencyColosOptions).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        RoutingLatencyColosResp routingLatencyColosRespResult = response.getResult();
        RoutingLatencyColosRespResult result = routingLatencyColosRespResult.getResult();

        assertNotNull(routingLatencyColosRespResult);
        assertNotNull(result);
        assertNotNull(result.getType());
        assertNotNull(result.getFeatures());
      } catch (ServiceResponseException e) {
          fail(String.format("Service returned status code %d: %s\nError details: %s",
            e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }

    @Test
    public void testGetRoutingTieredCaching() throws Exception {
      try {
        GetRoutingTieredCachingOptions getRoutingTieredCachingOptions = new GetRoutingTieredCachingOptions();

        // Invoke operation
        Response<RoutingTieredCachingResp> response = service.getRoutingTieredCaching(getRoutingTieredCachingOptions).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        RoutingTieredCachingResp routingTieredCachingRespResult = response.getResult();
        RoutingTieredCachingRespResult result = routingTieredCachingRespResult.getResult();

        assertNotNull(routingTieredCachingRespResult);
        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getValue());
        assertNotNull(result.isEditable());
        assertNotNull(result.getModifiedOn());
      } catch (ServiceResponseException e) {
          fail(String.format("Service returned status code %d: %s\nError details: %s",
            e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }

    @Test
    public void testUpdateRoutingTieredCaching() throws Exception {
      try {
        UpdateRoutingTieredCachingOptions updateRoutingTieredCachingOptions = new UpdateRoutingTieredCachingOptions.Builder()
          .value("on")
          .build();

        // Invoke operation
        Response<RoutingTieredCachingResp> response = service.updateRoutingTieredCaching(updateRoutingTieredCachingOptions).execute();
        // Validate response
        assertNotNull(response);
        assertEquals(response.getStatusCode(), 200);

        RoutingTieredCachingResp routingTieredCachingRespResult = response.getResult();
        RoutingTieredCachingRespResult result = routingTieredCachingRespResult.getResult();

        assertNotNull(routingTieredCachingRespResult);
        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getValue());
        assertNotNull(result.isEditable());
        assertNotNull(result.getModifiedOn());
      } catch (ServiceResponseException e) {
          fail(String.format("Service returned status code %d: %s\nError details: %s",
            e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
      }
    }
 }