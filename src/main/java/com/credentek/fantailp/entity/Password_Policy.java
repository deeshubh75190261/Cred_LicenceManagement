package com.credentek.fantailp.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.credentek.fantailp.model.CheckBoxStatus;

@Entity
@Table(name = "COM_PASSWORD_POLICY")
public class Password_Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id= 1L;;

    @Column(name = "PASSWORD_EXPIRY")
    private String passwordExpiry;

    @Column(name = "MIN_PASSWORD_LENGTH")
    private String minPasswordLength;

    @Column(name = "MAX_PASSWORD_LENGTH")
    private String maxPasswordLength = "29";

    @Column(name = "REQUIRE_UPPERCASE")
    private String requireUppercase; // Change the data type to String

    @Column(name = "REQUIRE_NUMERIC")
    private String requireNumeric; // Change the data type to String

    @Column(name = "REQUIRE_SPL_CHAR")
    private String requireSpecial; // Change the data type to String

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPasswordExpiry() {
        return passwordExpiry;
    }

    public void setPasswordExpiry(String passwordExpiry) {
        this.passwordExpiry = passwordExpiry;
    }

    public String getMinPasswordLength() {
        return minPasswordLength;
    }

    public void setMinPasswordLength(String minPasswordLength) {
        this.minPasswordLength = minPasswordLength;
    }

    public String getMaxPasswordLength() {
        return maxPasswordLength;
    }

    public void setMaxPasswordLength(String maxPasswordLength) {
        this.maxPasswordLength = maxPasswordLength;
    }

    public String getRequireUppercase() {
        return requireUppercase;
    }

    public void setRequireUppercase(String requireUppercase) {
        this.requireUppercase = requireUppercase;
    }

    public String getRequireNumeric() {
        return requireNumeric;
    }

    public void setRequireNumeric(String requireNumeric) {
        this.requireNumeric = requireNumeric;
    }

    public String getRequireSpecial() {
        return requireSpecial;
    }

    public void setRequireSpecial(String requireSpecial) {
        this.requireSpecial = requireSpecial;
    }

    public CheckBoxStatus getCheckBoxStatus() {
        com.credentek.fantailp.model.CheckBoxStatus checkBoxStatus = new com.credentek.fantailp.model.CheckBoxStatus();
        checkBoxStatus.setUppercase("Y".equalsIgnoreCase(requireUppercase));
        checkBoxStatus.setNumeric("Y".equalsIgnoreCase(requireNumeric));
        checkBoxStatus.setSpecial("Y".equalsIgnoreCase(requireSpecial));
        return checkBoxStatus;
    }

    public void setCheckBoxStatus(CheckBoxStatus checkBoxStatus) {
        requireUppercase = checkBoxStatus.isUppercase() ? "Y" : "N";
        requireNumeric = checkBoxStatus.isNumeric() ? "Y" : "N";
        requireSpecial = checkBoxStatus.isSpecial() ? "Y" : "N";
    }

    @Override
    public String toString() {
        return "Password_Policy [id=" + id + ", passwordExpiry=" + passwordExpiry + ", minPasswordLength="
                + minPasswordLength + ", maxPasswordLength=" + maxPasswordLength + ", requireUppercase="
                + requireUppercase + ", requireNumeric=" + requireNumeric + ", requireSpecial=" + requireSpecial + "]";
    }

}
