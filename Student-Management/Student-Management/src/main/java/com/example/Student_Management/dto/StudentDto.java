package com.example.Student_Management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto  {

    private Long id;

    @NotBlank(message = "Name is Required ")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value =1 , message = "Age must be greater than 0")
    private Integer age;

    @NotBlank(message = "Email is Required")
    @Email(message = "Email Should be a valid email address")
    private String email;
}
