package com.rlsf.dto;

import com.rlsf.entity.Role;
import com.rlsf.entity.User;
import lombok.Data;
import java.util.Set;

@Data
public class UserRequest {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private User.Gender gender;
    private String address;
    private String specialization;
    private String qualification;
    private String registrationNumber;
    private Integer experienceYears;
    private String clinicTiming;
    private String shift;
    private Set<Role.RoleName> roles;
}
