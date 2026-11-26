package com.rjcompany.blog_app.controller;

import com.rjcompany.blog_app.dto.LoginRequest;
import com.rjcompany.blog_app.dto.TokenResponse;
import com.rjcompany.blog_app.dto.UserDto;
import com.rjcompany.blog_app.entity.User;
import com.rjcompany.blog_app.repository.UserRepository;
import com.rjcompany.blog_app.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController
{
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> generateToken(@RequestBody LoginRequest loginRequest)
    {
        //we need to authenticate
        try {
            //fetch user from db
            //db password match with email & password
            //AuthenticationManager
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
            authenticationManager.authenticate(authentication);
            User user = userRepository.findByEmail(loginRequest.getEmail()).get();
            var tokenResponse = TokenResponse.builder()
                    .accessToken(jwtService.generateAccessToken(user))
                    .refreshToken(jwtService.generateRefreshToken(user))
                    .user(modelMapper.map(user, UserDto.class))
                    .build();

            return new ResponseEntity<>(tokenResponse,HttpStatus.CREATED);
        }
        catch (AuthenticationException ex) {
            ex.printStackTrace();
            throw  new BadCredentialsException("Invalid username and password");
        }
    }
}
