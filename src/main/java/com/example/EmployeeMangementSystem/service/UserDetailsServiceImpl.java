package com.example.EmployeeMangementSystem.service;

import com.example.EmployeeMangementSystem.entity.UserAccount;
import com.example.EmployeeMangementSystem.repository.UserAccountRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserAccountRepo userAccountRepo;

    public UserDetailsServiceImpl(UserAccountRepo userAccountRepo) {
        this.userAccountRepo = userAccountRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserAccount> userAccount = userAccountRepo.findOneByUsername(username);
        if(userAccount.isEmpty()){
            throw new UsernameNotFoundException("Invalid username or password");
        }
        UserAccount account = userAccount.get();
        return User
                .builder()
                .username(account.getUsername())
                .password(account.getPassword())
                .roles(account.getRole())
                .build();
    }
}
