package com.wallet.dto.request.UserRequest;

import com.wallet.enums.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Email(message = "Invalid email")
    @NotBlank
    private String email;


    @NotBlank
    @Pattern(
        regexp = "^(\\+91|0)?[6-9]\\d{9}$",
        message = "Invalid Indian phone number"
    )
    private String phone;


    @NotNull
    private Gender gender;

}