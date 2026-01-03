package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	
	public static RequestSpecification req_spec;
	
	public RequestSpecification requestSpecification() throws IOException
	{
		if(req_spec==null)
		{
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
        req_spec = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl"))
        		.addQueryParam("key","qaclick123")
        		.addFilter(RequestLoggingFilter.logRequestTo(log))
        		.addFilter(ResponseLoggingFilter.logResponseTo(log))
				.addHeader("Content-Type", "application/json")
				.build();
        
        return req_spec;
		}
		return req_spec;
		
	}
	
	public static String  getGlobalValue(String key) throws IOException
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Prakash_RestAssured\\ApiFramework001\\src\\test\\java\\resources\\global.properties");
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	public String getJsonPath(Response response,String key)
	{
		JsonPath js=new JsonPath(response.asString());
		return js.get(key).toString();
		
	}
	


}
