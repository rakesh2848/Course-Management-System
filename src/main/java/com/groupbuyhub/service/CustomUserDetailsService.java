package com.groupbuyhub.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.groupbuyhub.entity.User;
import com.groupbuyhub.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	private UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository)
	{
		this.userRepository=userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
	{
		 System.out.println("LOGIN EMAIL = " + email);
		User user=userRepository.findByEmail(email)
				.orElseThrow(()->
				new UsernameNotFoundException("User Not Found"));
		 System.out.println("USER FOUND = " + user.getEmail());

		return org.springframework.security.core.userdetails
				.User
				.builder()
				.username(user.getEmail())
				.password(user.getPassword())
				.roles("USER")
				.build();
	}

}
