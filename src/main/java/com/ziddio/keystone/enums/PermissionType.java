package com.ziddio.keystone.enums;

public enum PermissionType {
    // User Management
    USER_CREATE,
    USER_READ,
    USER_UPDATE,
    USER_DELETE,

    // Customer Management
    CUSTOMER_CREATE,
    CUSTOMER_READ,
    CUSTOMER_LIST,
    CUSTOMER_UPDATE,
    CUSTOMER_DELETE,

    // Technician Management
    TECHNICIAN_CREATE,
    TECHNICIAN_READ,
    TECHNICIAN_UPDATE,
    TECHNICIAN_DELETE,

    // Service Requests
    SERVICE_REQUEST_CREATE,
    SERVICE_REQUEST_READ,
    SERVICE_REQUEST_UPDATE,
    SERVICE_REQUEST_DELETE,

    // Work Orders
    WORK_ORDER_CREATE,
    WORK_ORDER_READ,
    WORK_ORDER_UPDATE,
    WORK_ORDER_DELETE,
    WORK_ORDER_ASSIGN,
    WORK_ORDER_CLOSE,

    // Inventory
    INVENTORY_CREATE,
    INVENTORY_READ,
    INVENTORY_UPDATE,
    INVENTORY_DELETE,

    // Dashboard & Reports
    DASHBOARD_VIEW,
    REPORT_VIEW,

    // SLA
    SLA_VIEW,
    SLA_UPDATE
}
