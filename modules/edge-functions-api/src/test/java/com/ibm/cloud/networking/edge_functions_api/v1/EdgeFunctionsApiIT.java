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

import com.ibm.cloud.sdk.core.http.Response;
import com.ibm.cloud.sdk.core.service.exception.ServiceResponseException;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.networking.test.SdkIntegrationTestBase;
import com.ibm.cloud.sdk.core.util.CredentialUtils;

import com.ibm.cloud.networking.edge_functions_api.v1.EdgeFunctionsApi;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.CreateEdgeFunctionsTriggerResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionOptions;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsActionResp;
import com.ibm.cloud.networking.edge_functions_api.v1.model.DeleteEdgeFunctionsTriggerOptions;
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

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class EdgeFunctionsApiIT extends SdkIntegrationTestBase {
    public EdgeFunctionsApi edgeFunctionsService = null;
    public static Map<String, String> config = null;
    final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
    final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

    String crn = null;
    String zoneIdentifier = null;
    String scriptName = null;
    String routeId = null;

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
            edgeFunctionsService = EdgeFunctionsApi.newInstance(crn, zoneIdentifier, serviceName);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Setup complete.");
    }

    @Test
    public void testUpdateEdgeFunctionsActionWOptions() throws Exception {
        try {
            scriptName = "test-script";
            String scriptContent = "addEventListener('fetch', event => { event.respondWith(handleRequest(event.request)) }); async function handleRequest(request) { return new Response('Hello World!', { status: 200 }) }";

            UpdateEdgeFunctionsActionOptions updateEdgeFunctionsActionOptionsModel = new UpdateEdgeFunctionsActionOptions.Builder()
                .scriptName(scriptName)
                .edgeFunctionsAction(scriptContent)
                .build();

            // Invoke operation
            Response<GetEdgeFunctionsActionResp> response = edgeFunctionsService.updateEdgeFunctionsAction(updateEdgeFunctionsActionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetEdgeFunctionsActionResp actionRespResult = response.getResult();

            assertNotNull(actionRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListEdgeFunctionsActionsWOptions() throws Exception {
        try {
            ListEdgeFunctionsActionsOptions listEdgeFunctionsActionsOptionsModel = new ListEdgeFunctionsActionsOptions();

            // Invoke operation
            Response<ListEdgeFunctionsActionsResp> response = edgeFunctionsService.listEdgeFunctionsActions(listEdgeFunctionsActionsOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListEdgeFunctionsActionsResp listRespResult = response.getResult();

            assertNotNull(listRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetEdgeFunctionsActionWOptions() throws Exception {
        try {
            GetEdgeFunctionsActionOptions getEdgeFunctionsActionOptionsModel = new GetEdgeFunctionsActionOptions.Builder()
                .scriptName(scriptName)
                .build();

            // Invoke operation
            Response<InputStream> response = edgeFunctionsService.getEdgeFunctionsAction(getEdgeFunctionsActionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            InputStream actionResult = response.getResult();

            assertNotNull(actionResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testCreateEdgeFunctionsTriggerWOptions() throws Exception {
        try {
            CreateEdgeFunctionsTriggerOptions createEdgeFunctionsTriggerOptionsModel = new CreateEdgeFunctionsTriggerOptions.Builder()
                .pattern("example.com/*")
                .script(scriptName)
                .build();

            // Invoke operation
            Response<CreateEdgeFunctionsTriggerResp> response = edgeFunctionsService.createEdgeFunctionsTrigger(createEdgeFunctionsTriggerOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            CreateEdgeFunctionsTriggerResp triggerRespResult = response.getResult();
            routeId = triggerRespResult.getResult().getId();

            assertNotNull(triggerRespResult);
            assertNotNull(routeId);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testListEdgeFunctionsTriggersWOptions() throws Exception {
        try {
            ListEdgeFunctionsTriggersOptions listEdgeFunctionsTriggersOptionsModel = new ListEdgeFunctionsTriggersOptions();

            // Invoke operation
            Response<ListEdgeFunctionsTriggersResp> response = edgeFunctionsService.listEdgeFunctionsTriggers(listEdgeFunctionsTriggersOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            ListEdgeFunctionsTriggersResp listRespResult = response.getResult();

            assertNotNull(listRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testGetEdgeFunctionsTriggerWOptions() throws Exception {
        try {
            GetEdgeFunctionsTriggerOptions getEdgeFunctionsTriggerOptionsModel = new GetEdgeFunctionsTriggerOptions.Builder()
                .routeId(routeId)
                .build();

            // Invoke operation
            Response<GetEdgeFunctionsTriggerResp> response = edgeFunctionsService.getEdgeFunctionsTrigger(getEdgeFunctionsTriggerOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetEdgeFunctionsTriggerResp getTriggerRespResult = response.getResult();

            assertNotNull(getTriggerRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testUpdateEdgeFunctionsTriggerWOptions() throws Exception {
        try {
            UpdateEdgeFunctionsTriggerOptions updateEdgeFunctionsTriggerOptionsModel = new UpdateEdgeFunctionsTriggerOptions.Builder()
                .routeId(routeId)
                .pattern("example.com/updated/*")
                .script(scriptName)
                .build();

            // Invoke operation
            Response<GetEdgeFunctionsTriggerResp> response = edgeFunctionsService.updateEdgeFunctionsTrigger(updateEdgeFunctionsTriggerOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            GetEdgeFunctionsTriggerResp updateTriggerRespResult = response.getResult();

            assertNotNull(updateTriggerRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteEdgeFunctionsTriggerWOptions() throws Exception {
        try {
            DeleteEdgeFunctionsTriggerOptions deleteEdgeFunctionsTriggerOptionsModel = new DeleteEdgeFunctionsTriggerOptions.Builder()
                .routeId(routeId)
                .build();

            // Invoke operation
            Response<CreateEdgeFunctionsTriggerResp> response = edgeFunctionsService.deleteEdgeFunctionsTrigger(deleteEdgeFunctionsTriggerOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            CreateEdgeFunctionsTriggerResp deleteTriggerRespResult = response.getResult();

            assertNotNull(deleteTriggerRespResult);
        } catch (ServiceResponseException e) {
            fail(String.format("Service returned status code %d: %s\nError details: %s",
                e.getStatusCode(), e.getMessage(), e.getDebuggingInfo()));
        }
    }

    @Test
    public void testDeleteEdgeFunctionsActionWOptions() throws Exception {
        try {
            DeleteEdgeFunctionsActionOptions deleteEdgeFunctionsActionOptionsModel = new DeleteEdgeFunctionsActionOptions.Builder()
                .scriptName(scriptName)
                .build();

            // Invoke operation
            Response<DeleteEdgeFunctionsActionResp> response = edgeFunctionsService.deleteEdgeFunctionsAction(deleteEdgeFunctionsActionOptionsModel).execute();
            // Validate response
            assertNotNull(response);
            assertEquals(response.getStatusCode(), 200);

            DeleteEdgeFunctionsActionResp deleteActionRespResult = response.getResult();

            assertNotNull(deleteActionRespResult);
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
