package com.ziddio.keystone.security;

import com.ziddio.keystone.domain.entity.User;
import com.ziddio.keystone.enums.PermissionType;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    @NonNull
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();

        // Role
        authorities.add(
                new SimpleGrantedAuthority(
                        user.getRoletype().name()
                )
        );

        // Permissions
        Set<PermissionType> permissions =
                RolePermission.getPermissions(user.getRoletype());

        permissions.forEach(permission ->
                authorities.add(
                        new SimpleGrantedAuthority(
                                permission.name()
                        )
                )
        );

        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    @NonNull
    public String getUsername() {
        return user.getEmail();
    }

    @Override
    public boolean isEnabled() {
        return user.getEnabled();
    }

    public User getUser() {
        return user;
    }
}