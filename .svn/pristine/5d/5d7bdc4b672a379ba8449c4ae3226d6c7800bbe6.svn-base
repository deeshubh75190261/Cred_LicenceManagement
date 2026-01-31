package com.credentek.fantailp.service;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.dao.AuthorDaoImpl;
import com.credentek.fantailp.model.UserDetals;


@Service
public class JwtUserDetailsService implements UserDetailsService { 
	@Autowired
	AuthorDaoImpl dao;
	    
   @Override 
   public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
	   UserDetals userDetals = new UserDetals();
	   userDetals = dao.getUserDetals1(userId);
	   if (userDetals.getUser_id()!=null || !userDetals.getUser_id().isEmpty()
			   || userDetals.getUser_pass() != null || !userDetals.getUser_pass().isEmpty() ) { 
         return new User(userDetals.getUser_id(), 
        		 userDetals.getUser_pass(), 
                 new ArrayList<>());
	   } else { 
	         throw new UsernameNotFoundException("User not found with username: " + userId); 
	      } 
   } 
}