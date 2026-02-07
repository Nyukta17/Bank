package com.bank.userservice.modals;

import jakarta.persistence.*;

@Entity
@Table(name="UserRoles")
public class UserRoles {
    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private Users userId;
    @ManyToOne
    @JoinColumn(name = "userRole",nullable = false)
    private UserRoles userRole;

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    public UserRoles getUserRole() {
        return userRole;
    }

    public void setUserRoles(UserRoles userRole) {
        this.userRole = userRole;
    }
}
