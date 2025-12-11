package com.microservice.UserService.Config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProvider;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProviderBuilder;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestTemplate;

import com.microservice.UserService.Interceptors.RestTemplateInterceptor;


@Configuration
public class SecurityConfig {
	
//	@Autowired
//    @Qualifier("loadBalancerInterceptor") 
	
	private ClientHttpRequestInterceptor clientHttpRequestInterceptor;
	
	@Autowired
	private ClientRegistrationRepository repository;
	@Autowired
	private OAuth2AuthorizedClientRepository auth2AuthorizedClientRepository;
	
	
//	@Bean
//	public OAuth2AuthorizedClientManager manager(ClientRegistrationRepository repository,OAuth2AuthorizedClientRepository auth2AuthorizedClientRepository) {
//		DefaultOAuth2AuthorizedClientManager defaultOAuth2AuthorizedClientManager= new DefaultOAuth2AuthorizedClientManager(repository, auth2AuthorizedClientRepository);
//		
//		//getting the providers
//		OAuth2AuthorizedClientProvider provider=OAuth2AuthorizedClientProviderBuilder.builder().clientCredentials().build();
//		System.out.println(provider);
//		
//		defaultOAuth2AuthorizedClientManager.setAuthorizedClientProvider(provider);
//		return defaultOAuth2AuthorizedClientManager;
//	}
	
	
	@Bean
	public OAuth2AuthorizedClientManager manager(
	        ClientRegistrationRepository clientRegistrationRepository,
	        OAuth2AuthorizedClientRepository authorizedClientRepository) {
	    OAuth2AuthorizedClientProvider authorizedClientProvider = 
	        OAuth2AuthorizedClientProviderBuilder.builder()
	            .clientCredentials()
	            .build();

	    DefaultOAuth2AuthorizedClientManager authorizedClientManager = 
	        new DefaultOAuth2AuthorizedClientManager(
	            clientRegistrationRepository, authorizedClientRepository);
	    authorizedClientManager.setAuthorizedClientProvider(authorizedClientProvider);

	    return authorizedClientManager;
	}
	
    @Bean
    @LoadBalanced
    public RestTemplate getRestTemplate(){
    	RestTemplate template=new RestTemplate();
    	
    	//Creating a list of Interceptors and adding the one to it
    	List<ClientHttpRequestInterceptor>interceptors=new ArrayList<>();
    	interceptors.add(new RestTemplateInterceptor(manager(repository,auth2AuthorizedClientRepository)));
    		
    	template.setInterceptors(interceptors);
        return template;
        
    }

    

    
    


}
