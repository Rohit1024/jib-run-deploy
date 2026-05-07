package com.run.deploy.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;
    @NotNull(message = "{Dto.NAME_ABSENT}")
    @Size(min = 3, message = "{Dto.NAME_INCORRECT}")
    private String name;
    @NotNull(message = "{Dto.EMAIL_ABSENT}")
    @Email(message = "{Dto.EMAIL_INCORRECT}")
    private String email;
    @NotNull(message = "{Dto.JOB_ABSENT}")
    @Size(min = 2, message = "{Dto.JOB_INCORRECT}")
    private String jobTitle;
    @NotNull(message = "{Dto.PHONE_ABSENT}")
    @Size(min = 10, message = "{Dto.PHONE_INCORRECT}")
    private String phone;
    private String imageUrl;

}
