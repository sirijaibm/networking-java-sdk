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

package com.ibm.cloud.networking.mtls.v1;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.mtls.v1.Mtls;
import com.ibm.cloud.networking.mtls.v1.model.AccessAppResp;
import com.ibm.cloud.networking.mtls.v1.model.AccessCertResp;
import com.ibm.cloud.networking.mtls.v1.model.AccessCertSettingsResp;
import com.ibm.cloud.networking.mtls.v1.model.AccessOrgResp;
import com.ibm.cloud.networking.mtls.v1.model.AccessPolicyResp;
import com.ibm.cloud.networking.mtls.v1.model.CreateAccessAppResp;
import com.ibm.cloud.networking.mtls.v1.model.CreateAccessApplicationOptions;
import com.ibm.cloud.networking.mtls.v1.model.CreateAccessCertificateOptions;
import com.ibm.cloud.networking.mtls.v1.model.CreateAccessOrganizationOptions;
import com.ibm.cloud.networking.mtls.v1.model.CreateAccessPolicyOptions;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessAppResp;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessApplicationOptions;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessCertResp;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessCertificateOptions;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessPolicyOptions;
import com.ibm.cloud.networking.mtls.v1.model.DeleteAccessPolicyResp;
import com.ibm.cloud.networking.mtls.v1.model.GetAccessApplicationOptions;
import com.ibm.cloud.networking.mtls.v1.model.GetAccessCertSettingsOptions;
import com.ibm.cloud.networking.mtls.v1.model.GetAccessCertificateOptions;
import com.ibm.cloud.networking.mtls.v1.model.GetAccessPolicyOptions;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessApplicationsOptions;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessAppsResp;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessCertificatesOptions;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessCertsResp;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessPoliciesOptions;
import com.ibm.cloud.networking.mtls.v1.model.ListAccessPoliciesResp;
import com.ibm.cloud.networking.mtls.v1.model.UpdateAccessApplicationOptions;
import com.ibm.cloud.networking.mtls.v1.model.UpdateAccessCertSettingsOptions;
import com.ibm.cloud.networking.mtls.v1.model.UpdateAccessCertificateOptions;
import com.ibm.cloud.networking.mtls.v1.model.UpdateAccessPolicyOptions;
import com.ibm.cloud.networking.mtls.v1.utils.TestUtilities;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class MtlsIT extends SdkIntegrationTestBase {
    public Mtls mtlsService = null;
    public static Map<String, String> config = null;
    final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
    final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

    String crn = null;
    String zoneIdentifier = null;
    String certId = null;
    String appId = null;
    String policyId = null;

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
            mtlsService = Mtls.newInstance(crn, serviceName);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Setup complete.");
    }

    @Test
    public void testCreateAccessOrganizationWOptions() throws Exception {
        try {
            CreateAccessOrganizationOptions createAccessOrganizationOptionsModel = new CreateAccessOrganizationOptions.Builder()
                .name("Test Organization")
                .authDomain("test-org.cloudflareaccess.com")
                .build();

            // Invoke operation
            Response<AccessOrgResp> response = mtlsService.createAccessOrganization(createAccessOrganizationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessOrgResp accessOrgRespResult = response.getResult();

            assertNotNull(accessOrgRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testCreateAccessCertificateWOptions() throws Exception {
        try {
            CreateAccessCertificateOptions createAccessCertificateOptionsModel = new CreateAccessCertificateOptions.Builder()
                .zoneId(zoneIdentifier)
                .name("Test Certificate")
                .certificate("-----BEGIN CERTIFICATE-----\nMIIBkTCB+wIJAIlDHg4+3ppKMA0GCSqGSIb3DQEBCwUAMBExDzANBgNVBAMMBnRlc3RjYTAeFw0xODA5MTkwMTU3MDFaFw0xOTA5MTkwMTU3MDFaMBExDzANBgNVBAMMBnRlc3RjYTCBnzANBgkqhkiG9w0BAQEFAAOBjQAwgYkCgYEAqCRJemRNfXlqPVBPqXHhxwJLEqJKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHnLpKKJvHn\n-----END CERTIFICATE-----")
                .associatedHostnames(new java.util.ArrayList<String>(java.util.Arrays.asList("test.example.com")))
                .build();

            // Invoke operation
            Response<AccessCertResp> response = mtlsService.createAccessCertificate(createAccessCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessCertResp accessCertRespResult = response.getResult();
            certId = accessCertRespResult.getResult().getId();

            assertNotNull(accessCertRespResult);
            assertNotNull(certId);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListAccessCertificatesWOptions() throws Exception {
        try {
            ListAccessCertificatesOptions listAccessCertificatesOptionsModel = new ListAccessCertificatesOptions.Builder()
                .zoneId(zoneIdentifier)
                .build();

            // Invoke operation
            Response<ListAccessCertsResp> response = mtlsService.listAccessCertificates(listAccessCertificatesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListAccessCertsResp listAccessCertsRespResult = response.getResult();

            assertNotNull(listAccessCertsRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAccessCertificateWOptions() throws Exception {
        try {
            GetAccessCertificateOptions getAccessCertificateOptionsModel = new GetAccessCertificateOptions.Builder()
                .zoneId(zoneIdentifier)
                .certId(certId)
                .build();

            // Invoke operation
            Response<AccessCertResp> response = mtlsService.getAccessCertificate(getAccessCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessCertResp accessCertRespResult = response.getResult();

            assertNotNull(accessCertRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUpdateAccessCertificateWOptions() throws Exception {
        try {
            UpdateAccessCertificateOptions updateAccessCertificateOptionsModel = new UpdateAccessCertificateOptions.Builder()
                .zoneId(zoneIdentifier)
                .certId(certId)
                .name("Updated Test Certificate")
                .associatedHostnames(new java.util.ArrayList<String>(java.util.Arrays.asList("updated.example.com")))
                .build();

            // Invoke operation
            Response<AccessCertResp> response = mtlsService.updateAccessCertificate(updateAccessCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessCertResp accessCertRespResult = response.getResult();

            assertNotNull(accessCertRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testCreateAccessApplicationWOptions() throws Exception {
        try {
            CreateAccessApplicationOptions createAccessApplicationOptionsModel = new CreateAccessApplicationOptions.Builder()
                .zoneId(zoneIdentifier)
                .name("Test Application")
                .domain("test-app.example.com")
                .sessionDuration("24h")
                .build();

            // Invoke operation
            Response<CreateAccessAppResp> response = mtlsService.createAccessApplication(createAccessApplicationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            CreateAccessAppResp createAccessAppRespResult = response.getResult();
            appId = createAccessAppRespResult.getResult().getId();

            assertNotNull(createAccessAppRespResult);
            assertNotNull(appId);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListAccessApplicationsWOptions() throws Exception {
        try {
            ListAccessApplicationsOptions listAccessApplicationsOptionsModel = new ListAccessApplicationsOptions.Builder()
                .zoneId(zoneIdentifier)
                .build();

            // Invoke operation
            Response<ListAccessAppsResp> response = mtlsService.listAccessApplications(listAccessApplicationsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListAccessAppsResp listAccessAppsRespResult = response.getResult();

            assertNotNull(listAccessAppsRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAccessApplicationWOptions() throws Exception {
        try {
            GetAccessApplicationOptions getAccessApplicationOptionsModel = new GetAccessApplicationOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .build();

            // Invoke operation
            Response<AccessAppResp> response = mtlsService.getAccessApplication(getAccessApplicationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessAppResp accessAppRespResult = response.getResult();

            assertNotNull(accessAppRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUpdateAccessApplicationWOptions() throws Exception {
        try {
            UpdateAccessApplicationOptions updateAccessApplicationOptionsModel = new UpdateAccessApplicationOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .name("Updated Test Application")
                .domain("updated-app.example.com")
                .sessionDuration("12h")
                .build();

            // Invoke operation
            Response<AccessAppResp> response = mtlsService.updateAccessApplication(updateAccessApplicationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessAppResp accessAppRespResult = response.getResult();

            assertNotNull(accessAppRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testCreateAccessPolicyWOptions() throws Exception {
        try {
            CreateAccessPolicyOptions createAccessPolicyOptionsModel = new CreateAccessPolicyOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .name("Test Policy")
                .decision("allow")
                .include(TestUtilities.createMockMap())
                .build();

            // Invoke operation
            Response<AccessPolicyResp> response = mtlsService.createAccessPolicy(createAccessPolicyOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessPolicyResp accessPolicyRespResult = response.getResult();
            policyId = accessPolicyRespResult.getResult().getId();

            assertNotNull(accessPolicyRespResult);
            assertNotNull(policyId);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListAccessPoliciesWOptions() throws Exception {
        try {
            ListAccessPoliciesOptions listAccessPoliciesOptionsModel = new ListAccessPoliciesOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .build();

            // Invoke operation
            Response<ListAccessPoliciesResp> response = mtlsService.listAccessPolicies(listAccessPoliciesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListAccessPoliciesResp listAccessPoliciesRespResult = response.getResult();

            assertNotNull(listAccessPoliciesRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAccessPolicyWOptions() throws Exception {
        try {
            GetAccessPolicyOptions getAccessPolicyOptionsModel = new GetAccessPolicyOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .policyId(policyId)
                .build();

            // Invoke operation
            Response<AccessPolicyResp> response = mtlsService.getAccessPolicy(getAccessPolicyOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessPolicyResp accessPolicyRespResult = response.getResult();

            assertNotNull(accessPolicyRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUpdateAccessPolicyWOptions() throws Exception {
        try {
            UpdateAccessPolicyOptions updateAccessPolicyOptionsModel = new UpdateAccessPolicyOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .policyId(policyId)
                .name("Updated Test Policy")
                .decision("deny")
                .include(TestUtilities.createMockMap())
                .build();

            // Invoke operation
            Response<AccessPolicyResp> response = mtlsService.updateAccessPolicy(updateAccessPolicyOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessPolicyResp accessPolicyRespResult = response.getResult();

            assertNotNull(accessPolicyRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAccessCertSettingsWOptions() throws Exception {
        try {
            GetAccessCertSettingsOptions getAccessCertSettingsOptionsModel = new GetAccessCertSettingsOptions.Builder()
                .zoneId(zoneIdentifier)
                .build();

            // Invoke operation
            Response<AccessCertSettingsResp> response = mtlsService.getAccessCertSettings(getAccessCertSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessCertSettingsResp accessCertSettingsRespResult = response.getResult();

            assertNotNull(accessCertSettingsRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUpdateAccessCertSettingsWOptions() throws Exception {
        try {
            UpdateAccessCertSettingsOptions updateAccessCertSettingsOptionsModel = new UpdateAccessCertSettingsOptions.Builder()
                .zoneId(zoneIdentifier)
                .settings(TestUtilities.createMockMap())
                .build();

            // Invoke operation
            Response<AccessCertSettingsResp> response = mtlsService.updateAccessCertSettings(updateAccessCertSettingsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AccessCertSettingsResp accessCertSettingsRespResult = response.getResult();

            assertNotNull(accessCertSettingsRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteAccessPolicyWOptions() throws Exception {
        try {
            DeleteAccessPolicyOptions deleteAccessPolicyOptionsModel = new DeleteAccessPolicyOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .policyId(policyId)
                .build();

            // Invoke operation
            Response<DeleteAccessPolicyResp> response = mtlsService.deleteAccessPolicy(deleteAccessPolicyOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            DeleteAccessPolicyResp deleteAccessPolicyRespResult = response.getResult();

            assertNotNull(deleteAccessPolicyRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteAccessApplicationWOptions() throws Exception {
        try {
            DeleteAccessApplicationOptions deleteAccessApplicationOptionsModel = new DeleteAccessApplicationOptions.Builder()
                .zoneId(zoneIdentifier)
                .appId(appId)
                .build();

            // Invoke operation
            Response<DeleteAccessAppResp> response = mtlsService.deleteAccessApplication(deleteAccessApplicationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            DeleteAccessAppResp deleteAccessAppRespResult = response.getResult();

            assertNotNull(deleteAccessAppRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteAccessCertificateWOptions() throws Exception {
        try {
            DeleteAccessCertificateOptions deleteAccessCertificateOptionsModel = new DeleteAccessCertificateOptions.Builder()
                .zoneId(zoneIdentifier)
                .certId(certId)
                .build();

            // Invoke operation
            Response<DeleteAccessCertResp> response = mtlsService.deleteAccessCertificate(deleteAccessCertificateOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            DeleteAccessCertResp deleteAccessCertRespResult = response.getResult();

            assertNotNull(deleteAccessCertRespResult);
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
