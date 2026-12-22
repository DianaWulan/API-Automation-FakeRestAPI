package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AllPage;

public class AllStep {
    private AllPage activityPage = new AllPage();

    @Given("the FakeRestAPI base URL is configured")
    public void theFakeRestApiBaseUrlIsConfigured() {
        activityPage.toBaseUrlFromConfig();
    }

    @Given("the basefakerest URL is {string}")
    public void theBasefakerestURLIs(String url) {
        activityPage.toBaseUrl(url);
    }

    @When("I send a {} request to {} with body {}")
    public void iSendARequestToWithBody(String methodeAPI, String endpoint, String body) {
        activityPage.caseMethode(methodeAPI, endpoint, body);
    }

    @Then("the response status code is {int}")
    public void theResponseStatusCodeIs(Integer statusCode) {
        activityPage.validateStatusCode(statusCode);
    }

    @And("the response output should contain {} is {}")
    public void theResponseOutputShouldContainIs(String key, String value) {
        activityPage.validateKeyValueResponse(key, value);
    }

    @And("I save response field {string} as {string}")
    public void iSaveResponseFieldAs(String jsonPath, String variableName) {
        activityPage.saveFieldFromResponse(jsonPath, variableName);
    }

    @When("^I chain a \"([^\"]*)\" request to \"([^\"]*)\" with body (.*)$")
    public void iSendAChainedRequestToWithBody(String method, String endpointTemplate, String body) {
        String cleanBody = "\"\"".equals(body.trim()) ? "" : body;
        activityPage.sendChainedRequest(method, endpointTemplate, cleanBody);
    }

    @And("the response matches JSON schema {string}")
    public void theResponseMatchesJsonSchema(String schemaFileName) {
        activityPage.validateJsonSchema(schemaFileName);
    }

    @And("the response time is less than {long} ms")
    public void theResponseTimeIsLessThanMs(long maxMs) {
        activityPage.validateResponseTimeLessThan(maxMs);
    }

    @And("the response header {string} contains {string}")
    public void theResponseHeaderContains(String headerName, String expectedSubstring) {
        activityPage.validateHeaderContains(headerName, expectedSubstring);
    }
}
