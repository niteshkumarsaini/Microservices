package com.microservice.UserService.Okta.Impl;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.UserService.Entity.User;
import com.microservice.UserService.Okta.OktaUserService;

@Service
public class OktaUserServiceImpl implements OktaUserService {
	
	RestTemplate restTemplate = new RestTemplate();

	@Override
	public String createUser() {
		//call external api to store user
		String url = "https://integrator-9715019.okta.com/api/v1/users?activate=true";
		HttpHeaders header=new HttpHeaders();
		header.set("Authorization","SSWS 00YKs91fXKHuAw-8-B4Ui5xpd54DK2P0lCo-JgQEHf");
		header.set("Content-Type", "application/json");
		
		//call the api
		  HttpEntity<String> entity = new HttpEntity<>(header);

		    ResponseEntity<String> response = restTemplate.exchange(
		            url,
		            HttpMethod.GET,
		            entity,
		            String.class
		    );
		  
		   return response.getBody();
	}
	
}
