package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "COM_BANK_MST")
public class ComBankMst {

	@Id
	@Column(name = "BANK_ID")
	private String bankId;

	@Column(name = "NAME")
	private String bankName;

	@Column(name = "RO_ADDRESS1")
	private String rdAddress1;

	@Column(name = "RO_ADDRESS2")
	private String rdAddress2;

	@Column(name = "RO_ADDRESS3")
	private String rdAddress3;

	@Column(name = "CITY")
	private String city;

	@Column(name = "STATE")
	private String state;

	@Column(name = "COUNTRY")
	private String country;

	@Column(name = "BUSINESS_DT")
	private Date businessDate;

	@Column(name = "USER_ID")
	private Long userId;

	@Column(name = "INSERTED_DT")
	private Date insertedDate;

	@Column(name = "LASTUPDATED_DT")
	private Date lastUpdateDate;

	@Column(name = "EDITION")
	private String edition;

	@Column(name = "PASSWORD_POLICY")
	private String passwordPolicy;

	@Column(name = "SFTP_PASSWORD_POLICY")
	private String sftpPasswordPolicy;

	@Column(name = "EXPIRY_DAYS")
	private String expiryDays;

	@Column(name = "DOWNLOADS")
	private String downloads;

	@Column(name = "OVERRIDE_FLAG")
	private String overrideFlag;

	@Column(name = "AUTH_STATUS")
	private String authStatus;

	@Column(name = "MAKER_CD")
	private String makerCode;

	@Column(name = "MAKER_DT")
	private Date makerDate;

	@Column(name = "MAKER_CAL_DT")
	private Date makerCalDate;

	@Column(name = "AUTHOR_CD")
	private String authorCode;

	@Column(name = "AUTHOR_DT")
	private Date authorDate;

	@Column(name = "AUTHOR_CAL_DT")
	private Date authorCalDate;

	@Column(name = "MAX_DOWNLOADS")
	private Long maxDownloads;

	@Column(name = "MIN_DOWNLOADS")
	private Long minDownloads;

	@Column(name = "LAST_CHANGE_ID")
	private Long lastChangedId;

	@Column(name = "RETURN_RECEIPT")
	private String returnReceipt;

//	@Column(name = "LOGO")
//	private String logo;

	@Column(name = "MAX_EXPIRY_DAYS")
	private Long maxExpiryDays;

	@Column(name = "MIN_EXPIRY_DAYS")
	private Long minExpiryDays;

	@Column(name = "DOWNLOADS_FLAG")
	private String downloadFlag;

	@Column(name = "EXPIRY_DAYS_FLAG")
	private String expiryDaysFlag;

	@Column(name = "RETURN_RECEIPT_FLAG")
	private String returnReceiptFlag;

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getRdAddress1() {
		return rdAddress1;
	}

	public void setRdAddress1(String rdAddress1) {
		this.rdAddress1 = rdAddress1;
	}

	public String getRdAddress2() {
		return rdAddress2;
	}

	public void setRdAddress2(String rdAddress2) {
		this.rdAddress2 = rdAddress2;
	}

	public String getRdAddress3() {
		return rdAddress3;
	}

	public void setRdAddress3(String rdAddress3) {
		this.rdAddress3 = rdAddress3;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Date getBusinessDate() {
		return businessDate;
	}

	public void setBusinessDate(Date businessDate) {
		this.businessDate = businessDate;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Date getInsertedDate() {
		return insertedDate;
	}

	public void setInsertedDate(Date insertedDate) {
		this.insertedDate = insertedDate;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getEdition() {
		return edition;
	}

	public void setEdition(String edition) {
		this.edition = edition;
	}

	public String getPasswordPolicy() {
		return passwordPolicy;
	}

	public void setPasswordPolicy(String passwordPolicy) {
		this.passwordPolicy = passwordPolicy;
	}

	public String getSftpPasswordPolicy() {
		return sftpPasswordPolicy;
	}

	public void setSftpPasswordPolicy(String sftpPasswordPolicy) {
		this.sftpPasswordPolicy = sftpPasswordPolicy;
	}

	public String getExpiryDays() {
		return expiryDays;
	}

	public void setExpiryDays(String expiryDays) {
		this.expiryDays = expiryDays;
	}

	public String getDownloads() {
		return downloads;
	}

	public void setDownloads(String downloads) {
		this.downloads = downloads;
	}

	public String getOverrideFlag() {
		return overrideFlag;
	}

	public void setOverrideFlag(String overrideFlag) {
		this.overrideFlag = overrideFlag;
	}

	public String getAuthStatus() {
		return authStatus;
	}

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}

	public String getMakerCode() {
		return makerCode;
	}

	public void setMakerCode(String makerCode) {
		this.makerCode = makerCode;
	}

	public Date getMakerDate() {
		return makerDate;
	}

	public void setMakerDate(Date makerDate) {
		this.makerDate = makerDate;
	}

	public Date getMakerCalDate() {
		return makerCalDate;
	}

	public void setMakerCalDate(Date makerCalDate) {
		this.makerCalDate = makerCalDate;
	}

	public String getAuthorCode() {
		return authorCode;
	}

	public void setAuthorCode(String authorCode) {
		this.authorCode = authorCode;
	}

	public Date getAuthorDate() {
		return authorDate;
	}

	public void setAuthorDate(Date authorDate) {
		this.authorDate = authorDate;
	}

	public Date getAuthorCalDate() {
		return authorCalDate;
	}

	public void setAuthorCalDate(Date authorCalDate) {
		this.authorCalDate = authorCalDate;
	}

	public Long getMaxDownloads() {
		return maxDownloads;
	}

	public void setMaxDownloads(Long maxDownloads) {
		this.maxDownloads = maxDownloads;
	}

	public Long getMinDownloads() {
		return minDownloads;
	}

	public void setMinDownloads(Long minDownloads) {
		this.minDownloads = minDownloads;
	}

	public Long getLastChangedId() {
		return lastChangedId;
	}

	public void setLastChangedId(Long lastChangedId) {
		this.lastChangedId = lastChangedId;
	}

	public String getReturnReceipt() {
		return returnReceipt;
	}

	public void setReturnReceipt(String returnReceipt) {
		this.returnReceipt = returnReceipt;
	}

//	public String getLogo() {
//		return logo;
//	}
//
//	public void setLogo(String logo) {
//		this.logo = logo;
//	}

	public Long getMaxExpiryDays() {
		return maxExpiryDays;
	}

	public void setMaxExpiryDays(Long maxExpiryDays) {
		this.maxExpiryDays = maxExpiryDays;
	}

	public Long getMinExpiryDays() {
		return minExpiryDays;
	}

	public void setMinExpiryDays(Long minExpiryDays) {
		this.minExpiryDays = minExpiryDays;
	}

	public String getDownloadFlag() {
		return downloadFlag;
	}

	public void setDownloadFlag(String downloadFlag) {
		this.downloadFlag = downloadFlag;
	}

	public String getExpiryDaysFlag() {
		return expiryDaysFlag;
	}

	public void setExpiryDaysFlag(String expiryDaysFlag) {
		this.expiryDaysFlag = expiryDaysFlag;
	}

	public String getReturnReceiptFlag() {
		return returnReceiptFlag;
	}

	public void setReturnReceiptFlag(String returnReceiptFlag) {
		this.returnReceiptFlag = returnReceiptFlag;
	}
}
