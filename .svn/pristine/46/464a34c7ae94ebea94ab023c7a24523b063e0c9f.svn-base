package com.credentek.fantailp.entity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;


@Embeddable
public class ComRoleMenuMappingId implements Serializable {

    @ManyToOne
    @JoinColumn(name = "MENU_ID")
    private ComMenuMst menu;

    @ManyToOne
    @JoinColumn(name = "ROLE_ID")
    private ComRoleMst role;

    // Getters and setters for 'menu' and 'role' properties

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ComRoleMenuMappingId that = (ComRoleMenuMappingId) o;
        return Objects.equals(menu, that.menu) &&
               Objects.equals(role, that.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(menu, role);
    }
}
