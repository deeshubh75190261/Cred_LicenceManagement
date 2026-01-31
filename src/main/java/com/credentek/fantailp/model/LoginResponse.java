package com.credentek.fantailp.model;

import java.util.Date;
import java.util.List;


public class LoginResponse {
	
	private String loginId;
	private String loginOk;
	private Date currLoginDate;
	private Date currLoginTime;
	private String userID;
	private String jwtToken;
	private String userName;
	private Date lastLogin;
	private String captcha;
	private String showOTP;
	private String agentCount;
	private long daysRem;
	private Date licValidity;
	private String schema;
	private String schemaName;
	private String bankName;
	private String bankID;
	private PasswordPolicyResponse passwordPolicy;
	private String showOTPPage;
	private String StatusMassege;
	private String userRole;
//	private List<ModuleDetails>list;
	private boolean clearLastLogin;
	private String trustedLogin;
	private String dateFormat;
	private String amountFormat;
	private Date businessDate;
	private Date lastLoginDate;
	private String browserName;
	private String modifier;
	
	
	private String otp;
	
	private String currentLoginTime;
	private String lastLoginTime;
	
	
	public String getCurrentLoginTime() {
		return currentLoginTime;
	}
	public void setCurrentLoginTime(String currentLoginTime) {
		this.currentLoginTime = currentLoginTime;
	}
	public String getLastLoginTime() {
		return lastLoginTime;
	}
	public void setLastLoginTime(String lastLoginTime) {
		this.lastLoginTime = lastLoginTime;
	}
//	public List<ModuleDetails> getList() {
//		return list;
//	}
//	public void setList(List<ModuleDetails> list) {
//		this.list = list;
//	}
//	public LoginResponse() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
	public String getLoginId() {
		return loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}
	public Date getCurrentLoginDate() {
		return currLoginDate;
	}
	public void setCurrentLoginDate(Date currLoginDate) {
		this.currLoginDate = currLoginDate;
	}
	public String getJwtToken() {
		return jwtToken;
	}
	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}
	public String getLoginOk() {
		return loginOk;
	}
	public void setLoginOk(String loginOk) {
		this.loginOk = loginOk;
	}
	public Date getCurrLoginDate() {
		return currLoginDate;
	}
	public void setCurrLoginDate(Date date) {
		this.currLoginDate = date;
	}
	public Date getCurrLoginTime() {
		return currLoginTime;
	}
	public void setCurrLoginTime(Date date) {
		this.currLoginTime = date;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Date getLastLogin() {
		return lastLogin;
	}
	public void setLastLogin(Date date) {
		this.lastLogin = date;
	}
	public String getCaptcha() {
		return captcha;
	}
	public void setCaptcha(String captcha) {
		this.captcha = captcha;
	}
	public String getShowOTP() {
		return showOTP;
	}
	public void setShowOTP(String showOTP) {
		this.showOTP = showOTP;
	}
	public String getAgentCount() {
		return agentCount;
	}
	public void setAgentCount(String agentCount) {
		this.agentCount = agentCount;
	}
	public long getDaysRem() {
		return daysRem;
	}
	public void setDaysRem(long daysRem2) {
		this.daysRem = daysRem2;
	}
	public Date getLicValidity() {
		return licValidity;
	}
	public void setLicValidity(Date date2) {
		this.licValidity = date2;
	}
	public String getSchema() {
		return schema;
	}
	public void setSchema(String schema) {
		this.schema = schema;
	}
	public String getSchemaName() {
		return schemaName;
	}
	public void setSchemaName(String schemaName) {
		this.schemaName = schemaName;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBankID() {
		return bankID;
	}
	public void setBankID(String bankID) {
		this.bankID = bankID;
	}
	public PasswordPolicyResponse getPasswordPolicy() {
		return passwordPolicy;
	}
	public void setPasswordPolicy(PasswordPolicyResponse passwordPolicy2) {
		this.passwordPolicy = passwordPolicy2;
	}
	public String getShowOTPPage() {
		return showOTPPage;
	}
	public void setShowOTPPage(String showOTPPage) {
		this.showOTPPage = showOTPPage;
	}
	public String getStatusMassege() {
		return StatusMassege;
	}
	public void setStatusMassege(String statusMassege) {
		StatusMassege = statusMassege;
	}
	public String getUserRole() {
		return userRole;
	}
	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}
	public boolean isClearLastLogin() {
		return clearLastLogin;
	}
	public void setClearLastLogin(boolean clearLastLogin) {
		this.clearLastLogin = clearLastLogin;
	}
	
	
	public String getTrustedLogin() {
		return trustedLogin;
	}
	public void setTrustedLogin(String trustedLogin) {
		this.trustedLogin = trustedLogin;
	}
	public String getDateFormat() {
		return dateFormat;
	}
	public void setDateFormat(String dateFormat) {
		this.dateFormat = dateFormat;
	}
	public String getAmountFormat() {
		return amountFormat;
	}
	public void setAmountFormat(String amountFormat) {
		this.amountFormat = amountFormat;
	}
	public Date getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(Date date) {
		this.businessDate = date;
	}
	public Date getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(Date lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	public String getBrowserName() {
		return browserName;
	}
	public void setBrowserName(String browserName) {
		this.browserName = browserName;
	}
	public String getModifier() {
		return modifier;
	}
	public void setModifier(String modifier) {
		this.modifier = modifier;
	}
	public void clearLoginResponse() {
		this.loginId = null;
		this.loginOk = null;
		this.currLoginDate = null;
		this.currLoginTime = null;
		this.userID = null;
		this.jwtToken = null;
		this.userName = null;
		this.lastLogin = null;
		this.captcha = null;
		this.showOTP = null;
		this.agentCount = null;
		this.daysRem = 0;
		this.licValidity = null;
		this.schema = null;
		this.schemaName = null;
		this.bankName = null;
		this.bankID = null;
		this.passwordPolicy = null;
		this.showOTPPage = null;
		this.StatusMassege = null;
		this.userRole = null;
//		this.list = null;
		this.clearLastLogin = false;
	}
	@Override
	public String toString() {
		return "LoginResponse [loginId=" + loginId + ", loginOk=" + loginOk + ", currLoginDate=" + currLoginDate
				+ ", currLoginTime=" + currLoginTime + ", userID=" + userID + ", jwtToken=" + jwtToken + ", userName="
				+ userName + ", lastLogin=" + lastLogin + ", captcha=" + captcha + ", showOTP=" + showOTP
				+ ", agentCount=" + agentCount + ", daysRem=" + daysRem + ", licValidity=" + licValidity + ", schema="
				+ schema + ", schemaName=" + schemaName + ", bankName=" + bankName + ", bankID=" + bankID
				+ ", passwordPolicy=" + passwordPolicy + ", showOTPPage=" + showOTPPage + ", StatusMassege="
				+ StatusMassege + ", userRole=" + userRole + ", list=" + "list" + "]";
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	
	
}
