package com.userservice.securityconfig;

import com.userservice.dto.LoginResponseDto;
import com.userservice.entity.User;
import com.userservice.repository.UserRepository;
import com.userservice.type.AuthProviderType;
import com.userservice.type.RoleType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OAuth2UserServiceLogic {

    private final UserRepository userRepo;
    private final AuthUtil authUtil;

    @Transactional
    public LoginResponseDto handleOAuth2Login(OAuth2User oAuth2User, String registrationId) {

        AuthProviderType providerType =
                authUtil.getProviderTypeFromRegistrationId(registrationId);

        String providerId =
                authUtil.determineProviderIdFromOAuth2User(oAuth2User, registrationId);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        User user = userRepo
                .findByProviderIdAndProviderType(providerId, providerType)
                .orElse(null);

        User emailUser = userRepo.findByEmail(email).orElse(null);

        if (user == null && emailUser == null) {
            user = User.builder()
                    .email(email)
                    .password("Abc@123")
                    .providerId(providerId)
                    .providerType(providerType)
                    .role(RoleType.ROLE_USER)
                    .build();
            userRepo.save(user);

        } else if (user == null) {
            throw new BadCredentialsException(
                    "This email is already registered with provider " + emailUser.getProviderType()
            );
        }

        return new LoginResponseDto(
                authUtil.generateAccessToken(user),
                user.getId()
        );
    }
}
