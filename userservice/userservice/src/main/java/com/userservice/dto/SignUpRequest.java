package com.userservice.dto;

import com.userservice.type.RoleType;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignUpRequest {

    private String email;
    private String password;
    private Set<RoleType> role = new HashSet<>();


}
