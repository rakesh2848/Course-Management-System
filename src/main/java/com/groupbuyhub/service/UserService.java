package com.groupbuyhub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.groupbuyhub.entity.User;
import com.groupbuyhub.repository.UserRepository;


@Service
	public class UserService {

	  
	    private UserRepository userRepository;
	    private PasswordEncoder passwordEncoder;

	    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder)
	    {
	    	this.userRepository=userRepository;
	    	this.passwordEncoder=passwordEncoder;
	    }
	  
	    public User registerUser(User user) {
	    	System.out.println("EMAIL: " + user.getEmail());
	        System.out.println("RAW PASSWORD: " + user.getPassword());

	        String encodedPassword =
	                passwordEncoder.encode(user.getPassword());

	        System.out.println("ENCODED PASSWORD: " + encodedPassword);

	        user.setPassword(encodedPassword);
	    	

	        return userRepository.save(user);

	    }
	   

		
		}
	


