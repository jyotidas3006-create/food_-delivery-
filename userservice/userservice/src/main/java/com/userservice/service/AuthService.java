package com.userservice.service;


import com.userservice.dto.LoginRequestDto;
import com.userservice.dto.LoginResponseDto;
import com.userservice.dto.SignUpRequest;
import com.userservice.dto.SignUpResponseDto;
import com.userservice.entity.User;
import com.userservice.repository.UserRepository;
import com.userservice.securityconfig.AuthUtil;
import com.userservice.type.AuthProviderType;
import com.userservice.type.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;


    public LoginResponseDto userLogin(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }


    public User signUpInternal(SignUpRequest signupRequestDto, AuthProviderType authProviderType, String providerId) {
        User user = userRepo.findByEmail(signupRequestDto.getEmail()).orElse(null);

        if(user != null) throw new IllegalArgumentException("User already exists");

        user = User.builder()
                .email(signupRequestDto.getEmail())
                .providerId(providerId)
                .providerType(authProviderType)
                .role(RoleType.valueOf(String.valueOf(RoleType.ROLE_USER)))
                .build();

        if(authProviderType == AuthProviderType.EMAIL) {
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user = userRepo.save(user);

        return user;
    }

    // login controller
    public SignUpResponseDto signup(SignUpRequest signupRequestDto) {
        User user = signUpInternal(signupRequestDto, AuthProviderType.EMAIL, null);
        return new SignUpResponseDto(user.getId(), user.getEmail());
    }

}
