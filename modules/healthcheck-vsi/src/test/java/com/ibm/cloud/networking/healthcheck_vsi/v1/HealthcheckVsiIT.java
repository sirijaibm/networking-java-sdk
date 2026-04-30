package com.ibm.cloud.networking.healthcheck_vsi.v1;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.healthcheck_vsi.v1.model.AppStatus;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.CustomNetwork;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.EditHealtcheckVsiOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckOrigin;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateAppStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.model.UpdateOriginStatusOptions;
import com.ibm.cloud.networking.healthcheck_vsi.v1.utils.TestUtilities;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class HealthcheckVsiIT extends SdkIntegrationTestBase {
    public HealthcheckVsi healthcheckVsiService = null;
    public static Map&lt;String, String&gt; config = null;
    final HashMap&lt;String, InputStream&gt; mockStreamMap = TestUtilities.createMockStreamMap();
    final List&lt;FileWithMetadata&gt; mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

    String vsiDocId = null;
    String originDocId = null;
    String subnetCrn = null;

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

      final String serviceName = "healthcheck_vsi";

      // Load up the config properties for this service.
      config = CredentialUtils.getServiceProperties(serviceName);

      // Load Config
      vsiDocId = config.get("VSI_DOC_ID");
      originDocId = config.get("ORIGIN_DOC_ID");
      subnetCrn = config.get("SUBNET_CRN");

      // set mock values for global params
      try {
        healthcheckVsiService = HealthcheckVsi.newInstance(serviceName);
      } catch (Exception e) {
        e.printStackTrace();
      }
      System.out.println("Setup complete.");
    }

  @Test
  public void testEditHealtcheckVsiWOptions() throws Exception {
    try {
      CustomNetwork customNetworkModel = new CustomNetwork.Builder()
        .subnetCrn(subnetCrn)
        .build();

      EditHealtcheckVsiOptions editHealtcheckVsiOptionsModel = new EditHealtcheckVsiOptions.Builder(vsiDocId)
        .vsiId("r006-test-vsi-id")
        .state(EditHealtcheckVsiOptions.State.UP)
        .managementAddress("10.0.0.5")
        .managementSubnet("r006-test-subnet-id")
        .name("integration-test-healthcheck-vsi")
        .loginCredentials("integration-test-credentials")
        .region("us-south")
        .az("us-south-1")
        .customerNetworks(new java.util.ArrayList&lt;CustomNetwork&gt;(java.util.Arrays.asList(customNetworkModel)))
        .performanceProfile(EditHealtcheckVsiOptions.PerformanceProfile.BX2_2X8)
        .xCorrelationId("test-edit-healthcheck-vsi-correlation-id")
        .build();

      // Invoke operation
      Response&lt;com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckVsi&gt; response =
        healthcheckVsiService.editHealtcheckVsi(editHealtcheckVsiOptionsModel).execute();

      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      com.ibm.cloud.networking.healthcheck_vsi.v1.model.HealthcheckVsi healthcheckVsiResponse = response.getResult();

      assertNotNull(healthcheckVsiResponse);
    } catch (ServiceResponseException e) {
      fail(String.format("Service returned status code %d: %s\nError details: %s",
        e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test
  public void testUpdateOriginStatusWOptions() throws Exception {
    try {
      UpdateOriginStatusOptions updateOriginStatusOptionsModel = new UpdateOriginStatusOptions.Builder(vsiDocId, originDocId)
        .status(UpdateOriginStatusOptions.Status.UP)
        .healthFailureReason(UpdateOriginStatusOptions.HealthFailureReason.SUCCESS)
        .xCorrelationId("test-update-origin-status-correlation-id")
        .build();

      // Invoke operation
      Response&lt;HealthcheckOrigin&gt; response =
        healthcheckVsiService.updateOriginStatus(updateOriginStatusOptionsModel).execute();

      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      HealthcheckOrigin healthcheckOriginResponse = response.getResult();

      assertNotNull(healthcheckOriginResponse);
    } catch (ServiceResponseException e) {
      fail(String.format("Service returned status code %d: %s\nError details: %s",
        e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
    }
  }

  @Test
  public void testUpdateAppStatusWOptions() throws Exception {
    try {
      UpdateAppStatusOptions updateAppStatusOptionsModel = new UpdateAppStatusOptions.Builder(vsiDocId)
        .application(UpdateAppStatusOptions.Application.CUSTOM_RESOLVER)
        .health(Boolean.TRUE)
        .subnetCrn(subnetCrn)
        .xCorrelationId("test-update-app-status-correlation-id")
        .build();

      // Invoke operation
      Response&lt;AppStatus&gt; response =
        healthcheckVsiService.updateAppStatus(updateAppStatusOptionsModel).execute();

      // Validate response
      assertNotNull(response);
      assertEquals(response.getStatusCode(), 200);

      AppStatus appStatusResponse = response.getResult();

      assertNotNull(appStatusResponse);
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
