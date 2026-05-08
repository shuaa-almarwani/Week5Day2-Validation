package com.example.Week5Day2_Validation.Modle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message =  "username should not empty")
    @Size(min = 4, max= 15,message = "username should between 4 to 15 letters")
    private  String username;
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$")
    private String password;
    @Email
    private String email;
    @Min(10)
    @Max(80)
    private int age;

}
