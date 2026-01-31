package com.credentek.fantailp.model;
import com.credentek.fantailp.entity.Password_Policy;

public class PasswordPolicyResponse {
	
	private Long id;
	private String passwordExpiry;
	private String minPasswordLength;
	private String maxPasswordLength;
	private CheckBoxStatus checkBoxStatus;

	// Constructors, getters, and setters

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

	public CheckBoxStatus getCheckBoxStatus() {
		return checkBoxStatus;
	}

	public void setCheckBoxStatus(CheckBoxStatus checkBoxStatus) {
		this.checkBoxStatus = checkBoxStatus;
	}

	// You can create a constructor to map from Password_Policy to
	// PasswordPolicyResponse
	public PasswordPolicyResponse(Password_Policy passwordPolicy) {
		this.id = passwordPolicy.getId();
		this.passwordExpiry = passwordPolicy.getPasswordExpiry();
		this.minPasswordLength = passwordPolicy.getMinPasswordLength();
		this.maxPasswordLength = passwordPolicy.getMaxPasswordLength();

		// Map checkbox status based on the requirements
		this.checkBoxStatus = new CheckBoxStatus();
		this.checkBoxStatus.setUppercase("Y".equals(passwordPolicy.getRequireUppercase()));
		this.checkBoxStatus.setNumeric("Y".equals(passwordPolicy.getRequireNumeric()));
		this.checkBoxStatus.setSpecial("Y".equals(passwordPolicy.getRequireSpecial()));
	}

	public PasswordPolicyResponse(Long id, String passwordExpiry, String minPasswordLength, String maxPasswordLength,
			CheckBoxStatus checkBoxStatus) {
		super();
		this.id = id;
		this.passwordExpiry = passwordExpiry;
		this.minPasswordLength = minPasswordLength;
		this.maxPasswordLength = maxPasswordLength;
		this.checkBoxStatus = checkBoxStatus;
	}
}
