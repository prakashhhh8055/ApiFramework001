package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
@Before("@DeletePlace")
public void beforeScenario() throws IOException
	{
		if (StepDefinitions.place_id == null) 
		{
			StepDefinitions m=new StepDefinitions();
			m.add_place_payload_with(12.97160, 77.59460, 50, "Green Valley Residency", "(+91) 998 765 4321", "MG Road, Bangalore", "https://greenvalley.com", "English-IN");
			m.user_calls_with_http_request("ADD_PLACE","POST");
			m.verify_place_id_created_maps_to_using("Green Valley Residency", "GET_PLACE");
		}

	}

}
