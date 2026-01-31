package com.credentek.fantailp.model;

public class CheckBoxStatus {

	private boolean uppercase;
	private boolean numeric;
	private boolean special;

	public boolean isUppercase() {
		return uppercase;
	}

	public void setUppercase(boolean uppercase) {
		this.uppercase = uppercase;
	}

	public boolean isNumeric() {
		return numeric;
	}

	public void setNumeric(boolean numeric) {
		this.numeric = numeric;
	}

	public boolean isSpecial() {
		return special;
	}

	public void setSpecial(boolean special) {
		this.special = special;
	}

	@Override
	public String toString() {
		return "CheckBoxStatus [uppercase=" + uppercase + ", numeric=" + numeric + ", special=" + special + "]";
	}

}
