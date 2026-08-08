package com.ziddio.keystone.domain.entity;

import com.ziddio.keystone.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;

@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role extends BaseEntity{

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleType name;
}
