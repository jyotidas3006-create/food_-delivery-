package com.userservice.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SignUpResponseDto {

    private Long id;
    private String email;


}
