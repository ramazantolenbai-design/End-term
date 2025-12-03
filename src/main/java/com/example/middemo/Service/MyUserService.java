package com.example.middemo.Service;

import com.example.middemo.Repository.PermissionRepository;
import com.example.middemo.Repository.UserRepository;
import com.example.middemo.module.Permission;
import com.example.middemo.module.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class MyUserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PermissionRepository permissionRep;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email);

        if(Objects.nonNull(user)) {
            return user;
        }

        throw new UsernameNotFoundException("User Not Found with email: " + email);
    }

    public void registr(User model){
        User check = userRepository.findByEmail(model.getEmail());

        if (check == null){
            model.setPassword(passwordEncoder.encode(model.getPassword()));

            Permission userPermission = permissionRep.findByName("ROLE_USER");
            if (Objects.isNull(userPermission)) {
                userPermission = new Permission(null, "ROLE_USER");
                permissionRep.save(userPermission);
            }

            List<Permission> permissions = List.of(userPermission);
            model.setPermissions(permissions);
            userRepository.save(model);
        }
    }
}