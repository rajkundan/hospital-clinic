package com.rlsf.config;

import com.rlsf.entity.Role;
import com.rlsf.entity.User;
import com.rlsf.repository.RoleRepository;
import com.rlsf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        createRoleIfNotExists(Role.RoleName.ROLE_ADMIN, "Administrator");
        createRoleIfNotExists(Role.RoleName.ROLE_DOCTOR, "Doctor");
        createRoleIfNotExists(Role.RoleName.ROLE_RECEPTION, "Reception");
        createRoleIfNotExists(Role.RoleName.ROLE_PHARMACIST, "Pharmacist");
        createRoleIfNotExists(Role.RoleName.ROLE_LAB_TECHNICIAN, "Lab Technician");
        createRoleIfNotExists(Role.RoleName.ROLE_NURSE, "Nurse");

        if (!userRepository.existsByUsername("admin")) createDefaultAdmin();
        if (!userRepository.existsByUsername("doctor1")) createSampleDoctor();
        if (!userRepository.existsByUsername("reception1")) createSampleReceptionist();

        System.out.println("===========================================");
        System.out.println("✓ Data initialization completed!");
        System.out.println("Login - admin/admin123, doctor1/doctor123, reception1/reception123");
        System.out.println("===========================================");
    }

    private void createRoleIfNotExists(Role.RoleName roleName, String description) {
        if (!roleRepository.existsByName(roleName)) {
            Role role = new Role();
            role.setName(roleName);
            role.setDescription(description);
            roleRepository.save(role);
        }
    }

    private void createDefaultAdmin() {
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@hospital.com");
        admin.setFirstName("System");
        admin.setLastName("Administrator");
        admin.setPhoneNumber("9999999999");
        admin.setGender(User.Gender.OTHER);
        admin.setActive(true);

        Set<Role> roles = new HashSet<>();
        roles.add(roleRepository.findByName(Role.RoleName.ROLE_ADMIN).orElseThrow());
        admin.setRoles(roles);
        userRepository.save(admin);
    }

    private void createSampleDoctor() {
        User doctor = new User();
        doctor.setUsername("doctor1");
        doctor.setPassword(passwordEncoder.encode("doctor123"));
        doctor.setEmail("doctor@hospital.com");
        doctor.setFirstName("Dr. Naveen");
        doctor.setLastName("Rawat");
        doctor.setPhoneNumber("9876543210");
        doctor.setGender(User.Gender.MALE);
        doctor.setActive(true);
        doctor.setSpecialization("General Medicine");
        doctor.setQualification("MBBS, MD");
        doctor.setRegistrationNumber("MCI123456");
        doctor.setExperienceYears(10);
        doctor.setClinicTiming("9:00 AM - 5:00 PM");

        Set<Role> roles = new HashSet<>();
        roles.add(roleRepository.findByName(Role.RoleName.ROLE_DOCTOR).orElseThrow());
        doctor.setRoles(roles);
        userRepository.save(doctor);
    }

    private void createSampleReceptionist() {
        User reception = new User();
        reception.setUsername("reception1");
        reception.setPassword(passwordEncoder.encode("reception123"));
        reception.setEmail("reception@hospital.com");
        reception.setFirstName("Reception");
        reception.setLastName("Staff");
        reception.setPhoneNumber("9876543211");
        reception.setGender(User.Gender.FEMALE);
        reception.setActive(true);
        reception.setShift("Morning");

        Set<Role> roles = new HashSet<>();
        roles.add(roleRepository.findByName(Role.RoleName.ROLE_RECEPTION).orElseThrow());
        reception.setRoles(roles);
        userRepository.save(reception);
    }
}
