package stepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.Arrays;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.Location;
import pojo.PlaceDetails;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

import org.junit.jupiter.api.Assertions;

public class StepDefinitions extends Utils {

    RequestSpecification req_spec,req;
    ResponseSpecification res_spec;
    Response res;
    TestDataBuild data=new TestDataBuild();
    static String place_id;

    @Given("Add Place Payload with {double}, {double}, {int}, {string}, {string}, {string}, {string}, {string}")
    public void add_place_payload_with(Double lat, Double lng, Integer accuracy,
            String name, String phone, String address,
            String website, String language) throws IOException {
        // Write code here that turns the phrase above into concrete actions
    	req = given().spec(requestSpecification()).body(data.addPlacePayload(lat,lng,accuracy,name,phone,address,website,language)).log().all();
    }


    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String apiName, String method) {
        
    	APIResources resource=APIResources.valueOf(apiName);
    	System.out.println(resource.getPath());
    	
    	res_spec = new ResponseSpecBuilder().expectContentType("application/json").expectStatusCode(200).build();
    	
    	if(method.equalsIgnoreCase("POST"))
        res = req.when().post(resource.getPath());
    	else if(method.equalsIgnoreCase("GET"))
    		res = req.when().get(resource.getPath());
        
    }

    @Then("the API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(Integer statusCode) {

    	Assertions.assertEquals(200, res.getStatusCode());

        
    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is(String key, String expectedValue) 
    {
    	    Assertions.assertEquals(expectedValue, getJsonPath(res,key));
    }
    
    @Then("Verify place_Id created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String expectedValue,String apiName) throws IOException 
    {
        place_id=getJsonPath(res,"place_id");
    	req=given().spec(requestSpecification()).queryParam("place_id",place_id);
    	user_calls_with_http_request(apiName,"GET");
    	String actualValue=getJsonPath(res,"name");
    	Assertions.assertEquals(expectedValue,actualValue);   
    }
    
    @Given("Delete Place Payload")
    public void delete_place_payload() throws IOException 
    {
    	req=given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
    	
    }

  

    
    
}

