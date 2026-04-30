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

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.AuthenticatedOriginPullApi;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.DeleteZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetHostnameOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullCertificateOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsOptions;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.GetZoneOriginPullSettingsResp;
import com.ibm.cloud.networking.authenticated_origin_pull_api.v1.model.HostnameOriginPullCertificateResp;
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

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class AuthenticatedOriginPullApiIT extends SdkIntegrationTestBase {
    public AuthenticatedOriginPullApi service = null;
    public static Map<String, String> config = null;
    final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
    final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

    String crn = null;
    String zoneIdentifier = null;
    String zoneCertIdentifier = null;
    String hostnameCertIdentifier = null;
    String testHostname = null;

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
        testHostname = config.get("TEST_HOSTNAME");

        // set mock values for global params
        try {
            service = AuthenticatedOriginPullApi.newInstance(crn, zoneIdentifier, serviceName);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Setup complete.");
    }

    @Test
    public void testGetZoneOriginPullSettingsWOptions() throws Exception {
        try {
            GetZoneOriginPullSettingsOptions getZoneOriginPullSettingsOptionsModel = new GetZoneOriginPullSettingsOptions.Builder()
                .build();

            // Invoke operation
            Response<GetZoneOriginPullSettingsResp> response = service.getZoneOriginPullSettings(getZoneOriginPullSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetZoneOriginPullSettingsResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testSetZoneOriginPullSettingsWOptions() throws Exception {
        try {
            SetZoneOriginPullSettingsOptions setZoneOriginPullSettingsOptionsModel = new SetZoneOriginPullSettingsOptions.Builder()
                .enabled(true)
                .build();

            // Invoke operation
            Response<GetZoneOriginPullSettingsResp> response = service.setZoneOriginPullSettings(setZoneOriginPullSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetZoneOriginPullSettingsResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListZoneOriginPullCertificatesWOptions() throws Exception {
        try {
            ListZoneOriginPullCertificatesOptions listZoneOriginPullCertificatesOptionsModel = new ListZoneOriginPullCertificatesOptions.Builder()
                .build();

            // Invoke operation
            Response<ListZoneOriginPullCertificatesResp> response = service.listZoneOriginPullCertificates(listZoneOriginPullCertificatesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListZoneOriginPullCertificatesResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUploadZoneOriginPullCertificateWOptions() throws Exception {
        try {
            UploadZoneOriginPullCertificateOptions uploadZoneOriginPullCertificateOptionsModel = new UploadZoneOriginPullCertificateOptions.Builder()
                .certificate("-----BEGIN CERTIFICATE-----\nMIIBkTCB+wIJALoepnlA...")
                .privateKey("-----BEGIN PRIVATE KEY-----\nMIGHAgEAMBMGByqGSM49...")
                .build();

            // Invoke operation
            Response<ZoneOriginPullCertificateResp> response = service.uploadZoneOriginPullCertificate(uploadZoneOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ZoneOriginPullCertificateResp respResult = response.getResult();
            if (respResult.getResult() != null) {
                zoneCertIdentifier = respResult.getResult().getId();
            }

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetZoneOriginPullCertificateWOptions() throws Exception {
        try {
            if (zoneCertIdentifier == null) {
                // Skip if no certificate was uploaded
                return;
            }

            GetZoneOriginPullCertificateOptions getZoneOriginPullCertificateOptionsModel = new GetZoneOriginPullCertificateOptions.Builder()
                .certIdentifier(zoneCertIdentifier)
                .build();

            // Invoke operation
            Response<ZoneOriginPullCertificateResp> response = service.getZoneOriginPullCertificate(getZoneOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ZoneOriginPullCertificateResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteZoneOriginPullCertificateWOptions() throws Exception {
        try {
            if (zoneCertIdentifier == null) {
                // Skip if no certificate was uploaded
                return;
            }

            DeleteZoneOriginPullCertificateOptions deleteZoneOriginPullCertificateOptionsModel = new DeleteZoneOriginPullCertificateOptions.Builder()
                .certIdentifier(zoneCertIdentifier)
                .build();

            // Invoke operation
            Response<ZoneOriginPullCertificateResp> response = service.deleteZoneOriginPullCertificate(deleteZoneOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ZoneOriginPullCertificateResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListAllPerHostnameAuthenticatedOriginPullSettingsWOptions() throws Exception {
        try {
            ListAllPerHostnameAuthenticatedOriginPullSettingsOptions listAllPerHostnameAuthenticatedOriginPullSettingsOptionsModel = new ListAllPerHostnameAuthenticatedOriginPullSettingsOptions.Builder()
                .build();

            // Invoke operation
            Response<ListHostnameOriginPullSettingsResp> response = service.listAllPerHostnameAuthenticatedOriginPullSettings(listAllPerHostnameAuthenticatedOriginPullSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListHostnameOriginPullSettingsResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testSetHostnameOriginPullSettingsWOptions() throws Exception {
        try {
            SetHostnameOriginPullSettingsOptions setHostnameOriginPullSettingsOptionsModel = new SetHostnameOriginPullSettingsOptions.Builder()
                .build();

            // Invoke operation
            Response<ListHostnameOriginPullSettingsResp> response = service.setHostnameOriginPullSettings(setHostnameOriginPullSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListHostnameOriginPullSettingsResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetHostnameOriginPullSettingsWOptions() throws Exception {
        try {
            if (testHostname == null) {
                // Skip if no test hostname configured
                return;
            }

            GetHostnameOriginPullSettingsOptions getHostnameOriginPullSettingsOptionsModel = new GetHostnameOriginPullSettingsOptions.Builder()
                .hostname(testHostname)
                .build();

            // Invoke operation
            Response<GetHostnameOriginPullSettingsResp> response = service.getHostnameOriginPullSettings(getHostnameOriginPullSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetHostnameOriginPullSettingsResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListAllPerHostnameAuthenticatedOriginPullCertificatesWOptions() throws Exception {
        try {
            ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions listAllPerHostnameAuthenticatedOriginPullCertificatesOptionsModel = new ListAllPerHostnameAuthenticatedOriginPullCertificatesOptions.Builder()
                .build();

            // Invoke operation
            Response<ListHostnameOriginPullCertificatesResp> response = service.listAllPerHostnameAuthenticatedOriginPullCertificates(listAllPerHostnameAuthenticatedOriginPullCertificatesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListHostnameOriginPullCertificatesResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUploadHostnameOriginPullCertificateWOptions() throws Exception {
        try {
            UploadHostnameOriginPullCertificateOptions uploadHostnameOriginPullCertificateOptionsModel = new UploadHostnameOriginPullCertificateOptions.Builder()
                .certificate("-----BEGIN CERTIFICATE-----\nMIIBkTCB+wIJALoepnlA...")
                .privateKey("-----BEGIN PRIVATE KEY-----\nMIGHAgEAMBMGByqGSM49...")
                .build();

            // Invoke operation
            Response<HostnameOriginPullCertificateResp> response = service.uploadHostnameOriginPullCertificate(uploadHostnameOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            HostnameOriginPullCertificateResp respResult = response.getResult();
            if (respResult.getResult() != null) {
                hostnameCertIdentifier = respResult.getResult().getId();
            }

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetHostnameOriginPullCertificateWOptions() throws Exception {
        try {
            if (hostnameCertIdentifier == null) {
                // Skip if no certificate was uploaded
                return;
            }

            GetHostnameOriginPullCertificateOptions getHostnameOriginPullCertificateOptionsModel = new GetHostnameOriginPullCertificateOptions.Builder()
                .certIdentifier(hostnameCertIdentifier)
                .build();

            // Invoke operation
            Response<HostnameOriginPullCertificateResp> response = service.getHostnameOriginPullCertificate(getHostnameOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            HostnameOriginPullCertificateResp respResult = response.getResult();

            assertNotNull(respResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteHostnameOriginPullCertificateWOptions() throws Exception {
        try {
            if (hostnameCertIdentifier == null) {
                // Skip if no certificate was uploaded
                return;
            }

            DeleteHostnameOriginPullCertificateOptions deleteHostnameOriginPullCertificateOptionsModel = new DeleteHostnameOriginPullCertificateOptions.Builder()
                .certIdentifier(hostnameCertIdentifier)
                .build();

            // Invoke operation
            Response<HostnameOriginPullCertificateResp> response = service.deleteHostnameOriginPullCertificate(deleteHostnameOriginPullCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            HostnameOriginPullCertificateResp respResult = response.getResult();

            assertNotNull(respResult);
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
