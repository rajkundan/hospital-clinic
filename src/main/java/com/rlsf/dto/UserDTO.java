package com.rlsf.dto;

import com.rlsf.entity.Role;
import com.rlsf.entity.User;
import lombok.Data;
import java.util.Set;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private User.Gender gender;
    private String address;
    private Boolean active;
    private Set<Role> roles;
    private String specialization;
    private String qualification;
    private String registrationNumber;
    private Integer experienceYears;
    private String clinicTiming;
    private String shift;
}
