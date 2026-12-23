package com.app.finalproject.service;

import com.app.finalproject.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

public interface findbyusername {

    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;



}
