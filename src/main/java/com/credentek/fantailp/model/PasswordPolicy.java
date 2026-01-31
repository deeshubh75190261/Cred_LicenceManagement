package com.credentek.fantailp.model;

public class PasswordPolicy {
	private String  passwordExpiry ;
	private String  passwordLength ;
	private String  isCapitalChar ;
	private String  isDigit ;
	private String  isSpecialCharacter ;
	 
	public String getPasswordExpiry() {
		return passwordExpiry;
	}
	public void setPasswordExpiry(String passwordExpiry) {
		this.passwordExpiry = passwordExpiry;
	}
	public String getPasswordLength() {
		return passwordLength;
	}
	public void setPasswordLength(String passwordLength) {
		this.passwordLength = passwordLength;
	}
	public String getIsCapitalChar() {
		return isCapitalChar;
	}
	@Override
	public String toString() {
		return "PasswordPolicy [passwordExpiry=" + passwordExpiry
				+ ", passwordLength=" + passwordLength + ", isCapitalChar="
				+ isCapitalChar + ", isDigit=" + isDigit
				+ ", isSpecialCharacter=" + isSpecialCharacter + "]";
	}
	public void setIsCapitalChar(String isCapitalChar) {
		this.isCapitalChar = isCapitalChar;
	}
	public String getIsDigit() {
		return isDigit;
	}
	public void setIsDigit(String isDigit) {
		this.isDigit = isDigit;
	}
	public String getIsSpecialCharacter() {
		return isSpecialCharacter;
	}
	public void setIsSpecialCharacter(String isSpecialCharacter) {
		this.isSpecialCharacter = isSpecialCharacter;
	}
	
	public String getRegularExpression(String password) {
		String regularExpression = null;
		if(passwordLength != null && !passwordLength.equals("")){
			
			if(password.length() < Integer.parseInt(passwordLength)){
				if(regularExpression == null)regularExpression="Invalid Password. It must contain ";
					regularExpression += "\n* At least "+passwordLength+" Characters";
			}
		}
		
		if(isDigit != null && isDigit.equals("Y")){
			if(!password.matches(".*\\d.*")){
				if(regularExpression == null)regularExpression="Invalid Password. It must contain ";
					regularExpression += "\n* At least one Numeric Character";
			} 
			
		}

		if(isCapitalChar != null && isCapitalChar.equals("Y")){
			if(!password.matches(".*[A-Z].*")){
				if(regularExpression == null)regularExpression="Invalid Password. It must contain ";
					regularExpression += "\n* At least one Uppercase Character";
			} 
		}
	
		if(isSpecialCharacter != null && isSpecialCharacter.equals("Y")){
			if(password.matches("[a-zA-Z0-9]*")){
				if(regularExpression == null)regularExpression="Invalid Password. It must contain ";
					regularExpression += "\n* At least one Special Character";
			} 
		}

		if(password.split("\\ ").length>1) {
			if(regularExpression == null)regularExpression="Invalid Password. It must contain ";
			regularExpression += "\n* no blank space or White Space";
		}
		return regularExpression;
	}
	
}
