package com.ziddio.keystone.security;

import com.ziddio.keystone.enums.PermissionType;
import com.ziddio.keystone.enums.RoleType;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class RolePermission {

    private RolePermission() {
    }

    private static final Map<RoleType, Set<PermissionType>> ROLE_PERMISSIONS = Map.of(

            RoleType.ROLE_ADMIN,
            EnumSet.allOf(PermissionType.class),

            RoleType.ROLE_MANAGER,
            EnumSet.of(

                    PermissionType.CUSTOMER_READ,
                    PermissionType.CUSTOMER_LIST

            ),

            RoleType.ROLE_DISPATCHER,
            EnumSet.of(
                    PermissionType.CUSTOMER_CREATE,
                    PermissionType.CUSTOMER_READ,
                    PermissionType.CUSTOMER_LIST,
                    PermissionType.CUSTOMER_UPDATE,
                    PermissionType.CUSTOMER_DELETE
            ),

            RoleType.ROLE_TECHNICIAN,
            EnumSet.of(
                    PermissionType.CUSTOMER_READ,
                    PermissionType.CUSTOMER_LIST
            ),

            RoleType.ROLE_CUSTOMER,
            EnumSet.of(
                    PermissionType.CUSTOMER_READ
            )
    );

    public static Set<PermissionType> getPermissions(RoleType role) {

        return ROLE_PERMISSIONS.getOrDefault(
                role,
                EnumSet.noneOf(PermissionType.class)
        );
    }
}