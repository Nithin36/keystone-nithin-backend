package com.ziddio.keystone.domain.dto;
import com.ziddio.keystone.enums.PermissionType;
import com.ziddio.keystone.enums.RoleType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private RoleType roletype;
    private List<PermissionType> permissions;
    private Boolean enabled;

}
