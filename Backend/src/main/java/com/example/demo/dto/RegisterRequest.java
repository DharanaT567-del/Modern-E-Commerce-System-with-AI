package com.example.demo.dto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Email;
import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;
import jakarta.validation.constraints.Past;


public record RegisterRequest<getAge>(
        @NotBlank(message = "first name cannot be empty")
        @Pattern(regexp = "^[\\p{L}][\\p{L}\\p{M}]*(?:[ '-]\\p{L}[\\p{L}\\p{M}]*)*$",message = "firstname cannot be contain special chaarcters")
        String FirstName,

        @NotBlank
        @Pattern(regexp ="[\\p{L}][\\p{L}\\p{M}]*(?:[ '-]\\p{L}[\\p{L}\\p{M}]*)*$",message="lastname cannot be contain special characters")
        String LastName,

        @NotBlank(message = "email cannot be empty")
        @Email
        String email,

        @NotBlank(message = "password cannot be empty")
        @Size(min = 8)
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[\\p{P}\\p{S}]).+$", message = "Password must contain an uppercase letter, " + "a lowercase letter, a number and a special character")
        String password,

        @NotBlank
        @Size(min = 8)
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[\\p{P}\\p{S}]).+$", message = "Password must contain an uppercase letter, " + "a lowercase letter, a number and a special character")
        String confirmpassword,

        @NotBlank(message = "role cannot be empty or null")
        String role,
        @NotNull(message = "Birthdate is required")
        @Past(message = "Birthdate must be in the past")
        LocalDate birthdate
) {
        @JsonIgnore
        public Integer getAge() {
                if (birthdate == null) {
                        return null;
                }
                return Period.between(
                        birthdate,
                        LocalDate.now()
                ).getYears();
        }
        @AssertTrue(message = "You must be at least 18 years old")
        @JsonIgnore
        public boolean isAgeValid() {
                return birthdate == null || getAge() >= 18;
        }
        @AssertTrue(message = "Passwords do not match")
        @JsonIgnore
        public boolean isPasswordMatching() {
                return Objects.equals(password, confirmpassword);
        }
}