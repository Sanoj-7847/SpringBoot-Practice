package com.jt.sms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {               // DTO - Data Transfer Object
    
    @Positive
    @Min(100)
    private int roll;

    @NotEmpty
    @NotBlank
    @NotNull
    private String name;

    @NotEmpty
    @NotBlank
    @NotNull
    @Email(message = "Email Not Found. Please Provide a Valid Email.")
    private String email;

    @PositiveOrZero
    // @Digits(integer = 5, fraction = 2)
    private double fees;

    @NotEmpty
    @NotBlank
    @NotNull
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone Number Should be In Valid Format.")
    private String phoneNumber;

}
