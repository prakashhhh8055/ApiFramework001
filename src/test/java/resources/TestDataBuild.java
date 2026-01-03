package resources;

import java.util.Arrays;

import pojo.Location;
import pojo.PlaceDetails;

public class TestDataBuild {
	
	public PlaceDetails addPlacePayload(Double lat, Double lng, Integer accuracy,
            String name, String phone, String address,
            String website, String language) 
	{
		PlaceDetails place = new PlaceDetails();
        place.setAccuracy(accuracy);
        place.setName(name);
        place.setPhone_number(phone);
        place.setAddress(address);
        place.setTypes(Arrays.asList("apartment", "residential"));
        place.setWebsite(website);
        place.setLanguage(language);

        Location loc = new Location();
        loc.setLat(lat);
        loc.setLng(lng);
        place.setLocation(loc);	
        
        return place;
	}
	
	public String deletePlacePayload(String place_id)
	{
		return "{\"place_id\":\""+place_id+"\"}";
	}

}
