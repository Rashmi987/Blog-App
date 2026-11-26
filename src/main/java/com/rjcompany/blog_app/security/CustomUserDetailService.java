package com.rjcompany.blog_app.security;

import com.rjcompany.blog_app.entity.User;
import com.rjcompany.blog_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //operation-->DB operation(user)
        User user = userRepository.findByEmail(username)
                .orElseThrow(()->new UsernameNotFoundException("User not found!"));

        return new CustomUserDetail(user);
    }
}
