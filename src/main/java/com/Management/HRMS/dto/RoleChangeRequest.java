package com.Management.HRMS.dto;

import com.Management.HRMS.enums.Role;

public class RoleChangeRequest {
    private Role newRole;

    public Role getNewRole() {
        return newRole;
    }

    public void setNewRole(Role newRole) {
        this.newRole = newRole;
    }
}