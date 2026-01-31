package com.credentek.fantailp.entity;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;


@Entity
@Table(name = "FTP_USER_MST")
public class FTP_USER_MST {


	@Column(name = "USER_MST_ID")
	private Long id;

	@Id
	@Column(name = "USER_ID")
	private String userCd;

	@Column(name = "USER_NAME")
	private String userName;

	@Column(name = "USER_PASS")
	private String userPassword;

	@Column(name = "LAST_LOGIN_DATE")
	private Date lastLoginDt;

	@Column(name = "AUTH_STATUS") /**/
	private String status;
	
	@Column(name = "STATUS")
	private String statUS;
	
	
	@Column(name = "ALL_BRANCHES_ACCESS")
	private String ALL_BRANCHES_ACCESS;


	@Column(name = "INACTIVE_USER")
	private String INACTIVE_USER;


	@Column(name = "DISABLE_FLAG") 
	private String disabledUser;

	@Column(name = "MAKER_CD")
	private String makerId;

	@Column(name = "AUTHOR_CD")
	private String authId;

	@Column(name = "AUTHOR_DT")
	private Date authDate;

	@Column(name = "EMPLOYEE_NO")
	private String employeeNo;

	@Column(name = "MOBILE_NO")
	private Long mobile;

	@Column(name = "EMAIL_ID")
	private String email;

	@Column(name = "VALID_UPTO")
	private Date validUpto;

	@Column(name = "LOGIN_ATTEMPTS")
	private Long loginAttempts = 0L;

	@Column(name = "OTP")
	private String otp;

	@Column(name = "OTP_EXPIRATION")
	private LocalDateTime otpExpiration;

	@Column(name = "TOTIME")
	private String toTime;

	@Column(name = "OTP_COUNTER")
	private Long otpCounter;

	@Column(name = "TWO_FACT_AUTHENTICATE_FLAG")
	private String twoFactorAuthFlag;

	@Column(name = "ACTIVE_USER")
	private String activeUser;

	@Column(name = "ADMN")
	private String admin;

	@Column(name = "APP_ID_LIST", length = 100)
	private String appIdList;

	@Column(name = "AUTH_CAL_DT")
	private Date authCalDt;

	@Column(name = "BANK_ID", length = 5)
	private String bankId;

	@Column(name = "BATCH_NO")
	private Long batchNo;

	@Column(name = "BRANCH_CODE", length = 5)
	private String branchCode;

	@Column(name = "DAY1", length = 150)
	private String day1;

	@Column(name = "DELETEDON")
	private Date deletedOn;

	@Column(name = "DEPT_ID", length = 200)
	private String deptId;

	@Column(name = "EMAIL_SENT", length = 1)
	private String emailSent;

	@Column(name = "ENCRYPTED_PASSWD", length = 96)
	private String encryptedPasswd;

	@Column(name = "FORCED_OVRD_AMOUNT")
	private Double forcedOvrdAmount = 0.0;

	@Column(name = "FORCED_RECO", length = 1)
	private Character forcedReco = ' ';

	@Column(name = "FROMTIME", length = 15)
	private String fromTime;

	@Column(name = "GROUP_ID", length = 50)
	private String groupId;

	@Column(name = "INITIALIZE_PASSWORD", length = 3)
	private String initializePassword;

	@Column(name = "LASTPASSWDCHANGEDT")
	private Date lastPasswdChangeDt;

	@Column(name = "LAST_CHANGE_ID")
	private Long lastChangeId;

	@Column(name = "LOGOUTDATE")
	private Date logoutDate;

	@Column(name = "MAKER_DT")
	private Date makerDt;

	@Column(name = "MATCH_CRITERIA", length = 1)
	private String matchCriteria;

	@Column(name = "MPASS_FLAG", length = 1)
	private String mpassFlag = " ";

	@Column(name = "OVERRIDE", length = 1)
	private String override;

	@Column(name = "OVRD_AMOUNT")
	private Double ovrdAmount;

	@Column(name = "REMARK", length = 50)
	private String remark;

	@Column(name = "RESEND_OTP_COUNTER")
	private Long resendOtpCounter;

	@Column(name = "REVERSAL", length = 1)
	private Character reversal;

	@Column(name = "ROLE_ID", length = 50)
	private String roleId;

	@Column(name = "SUPERVISOR_EMAIL", length = 105)
	private String supervisorEmail;

	@Column(name = "SUPERVISOR_NAME", length = 100)
	private String supervisorName;

	@Column(name = "TABLE_GEN", length = 1)
	private Character tableGen;

	@Column(name = "TEMPL_CREATION", length = 1)
	private String templCreation;

	@Column(name = "TMPDEPT_MAPP", length = 1)
	private Character tmpDeptMapp;

	@Column(name = "TOKEN_ID", length = 255)
	private String tokenId;

	@Column(name = "AD_AUTHENTICATE_FLAG")
	private String adAuthenticateFlag;

	@Column(name = "UPLOAD", length = 1)
	private Character upload;
	
	@Column(name = "USER_ROLL")
	private String userRoll; 


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ROLE_ID", referencedColumnName = "ROLE_ID", insertable = false, updatable = false)
	private ComRoleMst role;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getUserCd() {
		return userCd;
	}

	public void setUserCd(String userCd) {
		this.userCd = userCd;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public Date getLastLoginDt() {
		return lastLoginDt;
	}

	public void setLastLoginDt(Date lastLoginDt) {
		this.lastLoginDt = lastLoginDt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDisabledUser() {
		return disabledUser;
	}

	public void setDisabledUser(String disabledUser) {
		this.disabledUser = disabledUser;
	}

	public String getMakerId() {
		return makerId;
	}

	public void setMakerId(String makerId) {
		this.makerId = makerId;
	}

	public String getAuthId() {
		return authId;
	}

	public void setAuthId(String authId) {
		this.authId = authId;
	}

	public Date getAuthDate() {
		return authDate;
	}

	public void setAuthDate(Date authDate) {
		this.authDate = authDate;
	}

	public String getEmployeeNo() {
		return employeeNo;
	}

	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}

	public Long getMobile() {
		return mobile;
	}

	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getValidUpto() {
		return validUpto;
	}

	public void setValidUpto(Date validUpto) {
		this.validUpto = validUpto;
	}

	public Long getLoginAttempts() {
		return loginAttempts;
	}

	public void setLoginAttempts(Long loginAttempts) {
		this.loginAttempts = loginAttempts;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public LocalDateTime getOtpExpiration() {
		return otpExpiration;
	}

	public void setOtpExpiration(LocalDateTime otpExpiration) {
		this.otpExpiration = otpExpiration;
	}

	public Long getOtpCounter() {
		return otpCounter;
	}

	public void setOtpCounter(Long otpCounter) {
		this.otpCounter = otpCounter;
	}

	public String getTwoFactorAuthFlag() {
		return twoFactorAuthFlag;
	}

	public void setTwoFactorAuthFlag(String twoFactorAuthFlag) {
		this.twoFactorAuthFlag = twoFactorAuthFlag;
	}

	public String getActiveUser() {
		return activeUser;
	}

	public void setActiveUser(String activeUser) {
		this.activeUser = activeUser;
	}

	public String getAdmin() {
		return admin;
	}

	public void setAdmin(String admin) {
		this.admin = admin;
	}

	public String getAppIdList() {
		return appIdList;
	}

	public void setAppIdList(String appIdList) {
		this.appIdList = appIdList;
	}

	public Date getAuthCalDt() {
		return authCalDt;
	}

	public void setAuthCalDt(Date authCalDt) {
		this.authCalDt = authCalDt;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public Long getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(Long batchNo) {
		this.batchNo = batchNo;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getDay1() {
		return day1;
	}

	public void setDay1(String day1) {
		this.day1 = day1;
	}

	public Date getDeletedOn() {
		return deletedOn;
	}

	public void setDeletedOn(Date deletedOn) {
		this.deletedOn = deletedOn;
	}

	public String getDeptId() {
		return deptId;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}

	public String getEmailSent() {
		return emailSent;
	}

	public void setEmailSent(String emailSent) {
		this.emailSent = emailSent;
	}

	public String getEncryptedPasswd() {
		return encryptedPasswd;
	}

	public void setEncryptedPasswd(String encryptedPasswd) {
		this.encryptedPasswd = encryptedPasswd;
	}

	public Double getForcedOvrdAmount() {
		return forcedOvrdAmount;
	}

	public void setForcedOvrdAmount(Double forcedOvrdAmount) {
		this.forcedOvrdAmount = forcedOvrdAmount;
	}

	public Character getForcedReco() {
		return forcedReco;
	}

	public void setForcedReco(Character forcedReco) {
		this.forcedReco = forcedReco;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getGroupId() {
		return groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getInitializePassword() {
		return initializePassword;
	}

	public void setInitializePassword(String initializePassword) {
		this.initializePassword = initializePassword;
	}

	public Date getLastPasswdChangeDt() {
		return lastPasswdChangeDt;
	}

	public void setLastPasswdChangeDt(Date lastPasswdChangeDt) {
		this.lastPasswdChangeDt = lastPasswdChangeDt;
	}

	public Long getLastChangeId() {
		return lastChangeId;
	}

	public void setLastChangeId(Long lastChangeId) {
		this.lastChangeId = lastChangeId;
	}

	public Date getLogoutDate() {
		return logoutDate;
	}

	public void setLogoutDate(Date logoutDate) {
		this.logoutDate = logoutDate;
	}

	public Date getMakerDt() {
		return makerDt;
	}

	public void setMakerDt(Date makerDt) {
		this.makerDt = makerDt;
	}

	public String getMatchCriteria() {
		return matchCriteria;
	}

	public void setMatchCriteria(String matchCriteria) {
		this.matchCriteria = matchCriteria;
	}

	public String getMpassFlag() {
		return mpassFlag;
	}

	public void setMpassFlag(String mpassFlag) {
		this.mpassFlag = mpassFlag;
	}

	public String getOverride() {
		return override;
	}

	public void setOverride(String override) {
		this.override = override;
	}

	public Double getOvrdAmount() {
		return ovrdAmount;
	}

	public void setOvrdAmount(Double ovrdAmount) {
		this.ovrdAmount = ovrdAmount;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Long getResendOtpCounter() {
		return resendOtpCounter;
	}

	public void setResendOtpCounter(Long resendOtpCounter) {
		this.resendOtpCounter = resendOtpCounter;
	}

	public Character getReversal() {
		return reversal;
	}

	public void setReversal(Character reversal) {
		this.reversal = reversal;
	}

	public String getRoleId() {
		return roleId;
	}

	public void setRoleId(String roleId) {
		this.roleId = roleId;
	}

	public String getSupervisorEmail() {
		return supervisorEmail;
	}

	public void setSupervisorEmail(String supervisorEmail) {
		this.supervisorEmail = supervisorEmail;
	}

	public String getSupervisorName() {
		return supervisorName;
	}

	public void setSupervisorName(String supervisorName) {
		this.supervisorName = supervisorName;
	}

	public Character getTableGen() {
		return tableGen;
	}

	public void setTableGen(Character tableGen) {
		this.tableGen = tableGen;
	}

	public String getTemplCreation() {
		return templCreation;
	}

	public void setTemplCreation(String templCreation) {
		this.templCreation = templCreation;
	}

	public Character getTmpDeptMapp() {
		return tmpDeptMapp;
	}

	public void setTmpDeptMapp(Character tmpDeptMapp) {
		this.tmpDeptMapp = tmpDeptMapp;
	}

	public String getTokenId() {
		return tokenId;
	}

	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	public Character getUpload() {
		return upload;
	}

	public void setUpload(Character upload) {
		this.upload = upload;
	}

	public ComRoleMst getRole() {
		return role;
	}

	public void setRole(ComRoleMst role) {
		this.role = role;
	}

	public String getAdAuthenticateFlag() {
		return adAuthenticateFlag;
	}

	public void setAdAuthenticateFlag(String adAuthenticateFlag) {
		this.adAuthenticateFlag = adAuthenticateFlag;
	}

	public String getUserRoll() {
		return userRoll;
	}

	public void setUserRoll(String userRoll) {
		this.userRoll = userRoll;
	}
	
	

	public String getStatUS() {
		return statUS;
	}

	public void setStatUS(String statUS) {
		this.statUS = statUS;
	}

	public String getALL_BRANCHES_ACCESS() {
		return ALL_BRANCHES_ACCESS;
	}

	public void setALL_BRANCHES_ACCESS(String aLL_BRANCHES_ACCESS) {
		ALL_BRANCHES_ACCESS = aLL_BRANCHES_ACCESS;
	}

	public String getINACTIVE_USER() {
		return INACTIVE_USER;
	}

	public void setINACTIVE_USER(String iNACTIVE_USER) {
		INACTIVE_USER = iNACTIVE_USER;
	}

	@Override
	public String toString() {
		return "FTP_USER_MST [id=" + id + ", userCd=" + userCd + ", userName=" + userName + ", userPassword="
				+ userPassword + ", lastLoginDt=" + lastLoginDt + ", status=" + status + ", disabledUser="
				+ disabledUser + ", makerId=" + makerId + ", authId=" + authId + ", authDate=" + authDate
				+ ", employeeNo=" + employeeNo + ", mobile=" + mobile + ", email=" + email + ", validUpto=" + validUpto
				+ ", loginAttempts=" + loginAttempts + ", otp=" + otp + ", otpExpiration=" + otpExpiration + ", toTime="
				+ toTime + ", otpCounter=" + otpCounter + ", twoFactorAuthFlag=" + twoFactorAuthFlag + ", activeUser="
				+ activeUser + ", admin=" + admin + ", appIdList=" + appIdList + ", authCalDt=" + authCalDt
				+ ", bankId=" + bankId + ", batchNo=" + batchNo + ", branchCode=" + branchCode + ", day1=" + day1
				+ ", deletedOn=" + deletedOn + ", deptId=" + deptId + ", emailSent=" + emailSent + ", encryptedPasswd="
				+ encryptedPasswd + ", forcedOvrdAmount=" + forcedOvrdAmount + ", forcedReco=" + forcedReco
				+ ", fromTime=" + fromTime + ", groupId=" + groupId + ", initializePassword=" + initializePassword
				+ ", lastPasswdChangeDt=" + lastPasswdChangeDt + ", lastChangeId=" + lastChangeId + ", logoutDate="
				+ logoutDate + ", makerDt=" + makerDt + ", matchCriteria=" + matchCriteria + ", mpassFlag=" + mpassFlag
				+ ", override=" + override + ", ovrdAmount=" + ovrdAmount + ", remark=" + remark + ", resendOtpCounter="
				+ resendOtpCounter + ", reversal=" + reversal + ", roleId=" + roleId + ", supervisorEmail="
				+ supervisorEmail + ", supervisorName=" + supervisorName + ", tableGen=" + tableGen + ", templCreation="
				+ templCreation + ", tmpDeptMapp=" + tmpDeptMapp + ", tokenId=" + tokenId + ", adAuthenticateFlag="
				+ adAuthenticateFlag + ", upload=" + upload + ", userRoll=" + userRoll + ", role=" + role + "]";
	}

}
