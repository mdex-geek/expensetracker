package com.deepanshu.expensetracker.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.deepanshu.expensetracker.Entity.UserInfo;
import com.deepanshu.expensetracker.repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
@Component
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo user = userRepository.findByUsername(username);
        if (user == null) {
                throw new UsernameNotFoundException("could not found the user...");
        }
        return new CustomUserDetails(user);
    }
    
}
