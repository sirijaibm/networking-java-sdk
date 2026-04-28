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

package com.ibm.cloud.networking.zones_settings.v1;

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.zones_settings.v1.ZonesSettings;
import com.ibm.cloud.networking.zones_settings.v1.model.*;
import com.ibm.cloud.networking.zones_settings.v1.utils.TestUtilities;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ZonesSettingsIT extends SdkIntegrationTestBase {
    public ZonesSettings zonesSettingsService = null;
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
            zonesSettingsService = ZonesSettings.newInstance(crn, zoneIdentifier, serviceName);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Setup complete.");
    }

    @Test
    public void testGetZoneDnssecWOptions() throws Exception {
        try {
            GetZoneDnssecOptions getZoneDnssecOptionsModel = new GetZoneDnssecOptions();

            // Invoke operation
            Response<ZonesDnssecResp> response = zonesSettingsService.getZoneDnssec(getZoneDnssecOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ZonesDnssecResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetOriginMaxHttpVersionWOptions() throws Exception {
        try {
            GetOriginMaxHttpVersionOptions getOriginMaxHttpVersionOptionsModel = new GetOriginMaxHttpVersionOptions();

            // Invoke operation
            Response<OriginMaxHttpVersionResp> response = zonesSettingsService.getOriginMaxHttpVersion(getOriginMaxHttpVersionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            OriginMaxHttpVersionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetOriginPostQuantumEncryptionWOptions() throws Exception {
        try {
            GetOriginPostQuantumEncryptionOptions getOriginPostQuantumEncryptionOptionsModel = new GetOriginPostQuantumEncryptionOptions();

            // Invoke operation
            Response<OriginPostQuantumEncryptionResp> response = zonesSettingsService.getOriginPostQuantumEncryption(getOriginPostQuantumEncryptionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            OriginPostQuantumEncryptionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetLogRetentionWOptions() throws Exception {
        try {
            GetLogRetentionOptions getLogRetentionOptionsModel = new GetLogRetentionOptions.Builder()
                    .crn(crn)
                    .zoneIdentifier(zoneIdentifier)
                    .build();

            // Invoke operation
            Response<LogRetentionResp> response = zonesSettingsService.getLogRetention(getLogRetentionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            LogRetentionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetBotManagementWOptions() throws Exception {
        try {
            GetBotManagementOptions getBotManagementOptionsModel = new GetBotManagementOptions();

            // Invoke operation
            Response<BotMgtResp> response = zonesSettingsService.getBotManagement(getBotManagementOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BotMgtResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetReplaceInsecureJsWOptions() throws Exception {
        try {
            GetReplaceInsecureJsOptions getReplaceInsecureJsOptionsModel = new GetReplaceInsecureJsOptions();

            // Invoke operation
            Response<ReplaceInsecureJsResp> response = zonesSettingsService.getReplaceInsecureJs(getReplaceInsecureJsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ReplaceInsecureJsResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetEmailObfuscationWOptions() throws Exception {
        try {
            GetEmailObfuscationOptions getEmailObfuscationOptionsModel = new GetEmailObfuscationOptions();

            // Invoke operation
            Response<EmailObfuscationResp> response = zonesSettingsService.getEmailObfuscation(getEmailObfuscationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            EmailObfuscationResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetSecurityLevelWOptions() throws Exception {
        try {
            GetSecurityLevelOptions getSecurityLevelOptionsModel = new GetSecurityLevelOptions();

            // Invoke operation
            Response<SecurityLevelResp> response = zonesSettingsService.getSecurityLevel(getSecurityLevelOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            SecurityLevelResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetZoneCnameFlatteningWOptions() throws Exception {
        try {
            GetZoneCnameFlatteningOptions getZoneCnameFlatteningOptionsModel = new GetZoneCnameFlatteningOptions();

            // Invoke operation
            Response<ZonesCnameFlatteningResp> response = zonesSettingsService.getZoneCnameFlattening(getZoneCnameFlatteningOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ZonesCnameFlatteningResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetOpportunisticEncryptionWOptions() throws Exception {
        try {
            GetOpportunisticEncryptionOptions getOpportunisticEncryptionOptionsModel = new GetOpportunisticEncryptionOptions();

            // Invoke operation
            Response<OpportunisticEncryptionResp> response = zonesSettingsService.getOpportunisticEncryption(getOpportunisticEncryptionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            OpportunisticEncryptionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetOpportunisticOnionWOptions() throws Exception {
        try {
            GetOpportunisticOnionOptions getOpportunisticOnionOptionsModel = new GetOpportunisticOnionOptions();

            // Invoke operation
            Response<OpportunisticOnionResp> response = zonesSettingsService.getOpportunisticOnion(getOpportunisticOnionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            OpportunisticOnionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetChallengeTtlWOptions() throws Exception {
        try {
            GetChallengeTtlOptions getChallengeTtlOptionsModel = new GetChallengeTtlOptions();

            // Invoke operation
            Response<ChallengeTtlResp> response = zonesSettingsService.getChallengeTtl(getChallengeTtlOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ChallengeTtlResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAutomaticHttpsRewritesWOptions() throws Exception {
        try {
            GetAutomaticHttpsRewritesOptions getAutomaticHttpsRewritesOptionsModel = new GetAutomaticHttpsRewritesOptions();

            // Invoke operation
            Response<AutomaticHttpsRewritesResp> response = zonesSettingsService.getAutomaticHttpsRewrites(getAutomaticHttpsRewritesOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AutomaticHttpsRewritesResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetTrueClientIpWOptions() throws Exception {
        try {
            GetTrueClientIpOptions getTrueClientIpOptionsModel = new GetTrueClientIpOptions();

            // Invoke operation
            Response<TrueClientIpResp> response = zonesSettingsService.getTrueClientIp(getTrueClientIpOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            TrueClientIpResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetAlwaysUseHttpsWOptions() throws Exception {
        try {
            GetAlwaysUseHttpsOptions getAlwaysUseHttpsOptionsModel = new GetAlwaysUseHttpsOptions();

            // Invoke operation
            Response<AlwaysUseHttpsResp> response = zonesSettingsService.getAlwaysUseHttps(getAlwaysUseHttpsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            AlwaysUseHttpsResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetImageSizeOptimizationWOptions() throws Exception {
        try {
            GetImageSizeOptimizationOptions getImageSizeOptimizationOptionsModel = new GetImageSizeOptimizationOptions();

            // Invoke operation
            Response<ImageSizeOptimizationResp> response = zonesSettingsService.getImageSizeOptimization(getImageSizeOptimizationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ImageSizeOptimizationResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetScriptLoadOptimizationWOptions() throws Exception {
        try {
            GetScriptLoadOptimizationOptions getScriptLoadOptimizationOptionsModel = new GetScriptLoadOptimizationOptions();

            // Invoke operation
            Response<ScriptLoadOptimizationResp> response = zonesSettingsService.getScriptLoadOptimization(getScriptLoadOptimizationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ScriptLoadOptimizationResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetImageLoadOptimizationWOptions() throws Exception {
        try {
            GetImageLoadOptimizationOptions getImageLoadOptimizationOptionsModel = new GetImageLoadOptimizationOptions();

            // Invoke operation
            Response<ImageLoadOptimizationResp> response = zonesSettingsService.getImageLoadOptimization(getImageLoadOptimizationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ImageLoadOptimizationResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetMinifyWOptions() throws Exception {
        try {
            GetMinifyOptions getMinifyOptionsModel = new GetMinifyOptions();

            // Invoke operation
            Response<MinifyResp> response = zonesSettingsService.getMinify(getMinifyOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            MinifyResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetMinTlsVersionWOptions() throws Exception {
        try {
            GetMinTlsVersionOptions getMinTlsVersionOptionsModel = new GetMinTlsVersionOptions();

            // Invoke operation
            Response<MinTlsVersionResp> response = zonesSettingsService.getMinTlsVersion(getMinTlsVersionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            MinTlsVersionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetIpGeolocationWOptions() throws Exception {
        try {
            GetIpGeolocationOptions getIpGeolocationOptionsModel = new GetIpGeolocationOptions();

            // Invoke operation
            Response<IpGeolocationResp> response = zonesSettingsService.getIpGeolocation(getIpGeolocationOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            IpGeolocationResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetServerSideExcludeWOptions() throws Exception {
        try {
            GetServerSideExcludeOptions getServerSideExcludeOptionsModel = new GetServerSideExcludeOptions();

            // Invoke operation
            Response<ServerSideExcludeResp> response = zonesSettingsService.getServerSideExclude(getServerSideExcludeOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ServerSideExcludeResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetSecurityHeaderWOptions() throws Exception {
        try {
            GetSecurityHeaderOptions getSecurityHeaderOptionsModel = new GetSecurityHeaderOptions();

            // Invoke operation
            Response<SecurityHeaderResp> response = zonesSettingsService.getSecurityHeader(getSecurityHeaderOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            SecurityHeaderResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetMobileRedirectWOptions() throws Exception {
        try {
            GetMobileRedirectOptions getMobileRedirectOptionsModel = new GetMobileRedirectOptions();

            // Invoke operation
            Response<MobileRedirectResp> response = zonesSettingsService.getMobileRedirect(getMobileRedirectOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            MobileRedirectResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetPrefetchPreloadWOptions() throws Exception {
        try {
            GetPrefetchPreloadOptions getPrefetchPreloadOptionsModel = new GetPrefetchPreloadOptions();

            // Invoke operation
            Response<PrefetchPreloadResp> response = zonesSettingsService.getPrefetchPreload(getPrefetchPreloadOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            PrefetchPreloadResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetHttp2WOptions() throws Exception {
        try {
            GetHttp2Options getHttp2OptionsModel = new GetHttp2Options();

            // Invoke operation
            Response<Http2Resp> response = zonesSettingsService.getHttp2(getHttp2OptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            Http2Resp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetHttp3WOptions() throws Exception {
        try {
            GetHttp3Options getHttp3OptionsModel = new GetHttp3Options();

            // Invoke operation
            Response<Http3Resp> response = zonesSettingsService.getHttp3(getHttp3OptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            Http3Resp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetIpv6WOptions() throws Exception {
        try {
            GetIpv6Options getIpv6OptionsModel = new GetIpv6Options();

            // Invoke operation
            Response<Ipv6Resp> response = zonesSettingsService.getIpv6(getIpv6OptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            Ipv6Resp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetWebSocketsWOptions() throws Exception {
        try {
            GetWebSocketsOptions getWebSocketsOptionsModel = new GetWebSocketsOptions();

            // Invoke operation
            Response<WebsocketsResp> response = zonesSettingsService.getWebSockets(getWebSocketsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            WebsocketsResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetPseudoIpv4WOptions() throws Exception {
        try {
            GetPseudoIpv4Options getPseudoIpv4OptionsModel = new GetPseudoIpv4Options();

            // Invoke operation
            Response<PseudoIpv4Resp> response = zonesSettingsService.getPseudoIpv4(getPseudoIpv4OptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            PseudoIpv4Resp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetResponseBufferingWOptions() throws Exception {
        try {
            GetResponseBufferingOptions getResponseBufferingOptionsModel = new GetResponseBufferingOptions();

            // Invoke operation
            Response<ResponseBufferingResp> response = zonesSettingsService.getResponseBuffering(getResponseBufferingOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ResponseBufferingResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetHotlinkProtectionWOptions() throws Exception {
        try {
            GetHotlinkProtectionOptions getHotlinkProtectionOptionsModel = new GetHotlinkProtectionOptions();

            // Invoke operation
            Response<HotlinkProtectionResp> response = zonesSettingsService.getHotlinkProtection(getHotlinkProtectionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            HotlinkProtectionResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetMaxUploadWOptions() throws Exception {
        try {
            GetMaxUploadOptions getMaxUploadOptionsModel = new GetMaxUploadOptions();

            // Invoke operation
            Response<MaxUploadResp> response = zonesSettingsService.getMaxUpload(getMaxUploadOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            MaxUploadResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetTlsClientAuthWOptions() throws Exception {
        try {
            GetTlsClientAuthOptions getTlsClientAuthOptionsModel = new GetTlsClientAuthOptions();

            // Invoke operation
            Response<TlsClientAuthResp> response = zonesSettingsService.getTlsClientAuth(getTlsClientAuthOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            TlsClientAuthResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetBrotliWOptions() throws Exception {
        try {
            GetBrotliOptions getBrotliOptionsModel = new GetBrotliOptions();

            // Invoke operation
            Response<BrotliResp> response = zonesSettingsService.getBrotli(getBrotliOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BrotliResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetProxyReadTimeoutWOptions() throws Exception {
        try {
            GetProxyReadTimeoutOptions getProxyReadTimeoutOptionsModel = new GetProxyReadTimeoutOptions();

            // Invoke operation
            Response<ProxyReadTimeoutResp> response = zonesSettingsService.getProxyReadTimeout(getProxyReadTimeoutOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ProxyReadTimeoutResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetBrowserCheckWOptions() throws Exception {
        try {
            GetBrowserCheckOptions getBrowserCheckOptionsModel = new GetBrowserCheckOptions();

            // Invoke operation
            Response<BrowserCheckResp> response = zonesSettingsService.getBrowserCheck(getBrowserCheckOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            BrowserCheckResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetEnableErrorPagesOnWOptions() throws Exception {
        try {
            GetEnableErrorPagesOnOptions getEnableErrorPagesOnOptionsModel = new GetEnableErrorPagesOnOptions();

            // Invoke operation
            Response<OriginErrorPagePassThruResp> response = zonesSettingsService.getEnableErrorPagesOn(getEnableErrorPagesOnOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            OriginErrorPagePassThruResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetWebApplicationFirewallWOptions() throws Exception {
        try {
            GetWebApplicationFirewallOptions getWebApplicationFirewallOptionsModel = new GetWebApplicationFirewallOptions();

            // Invoke operation
            Response<WafResp> response = zonesSettingsService.getWebApplicationFirewall(getWebApplicationFirewallOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            WafResp responseObj = response.getResult();
            assertNotNull(responseObj);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                    e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetCiphersWOptions() throws Exception {
        try {
            GetCiphersOptions getCiphersOptionsModel = new GetCiphersOptions();

            // Invoke operation
            Response<CiphersResp> response = zonesSettingsService.getCiphers(getCiphersOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            CiphersResp responseObj = response.getResult();
            assertNotNull(responseObj);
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