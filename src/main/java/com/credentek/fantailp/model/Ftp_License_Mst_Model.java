package com.credentek.fantailp.model;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class Ftp_License_Mst_Model {
	
	private Long id;
	
	private String componentCode;

	private String componentName;

	private String dcdrFlag;

	private String currentLicenseKey;

	private String futureLicenseKey;

	private String machineIp;

	private String primaryFlag;

	private String machineName;

	private String macAddress;

	private String hostname;

	private String noAgent;

	private String noAgentAllocation;

	private String startDate;

	private String endDate;

	private String poolType;
	
	private String bankId;
	
	private String errorMsg;
	
	private String authStatus;
	
	private String issueDate;
	
	private String assignDate;
	
	private String activeFlg;
	
	private String makerCode;
	
	private String makerDate;
	
	private String authorCode;
	
	private String authorDate;
	
	private String screenType;
	
	private String message;

	public String getComponentCode() {
		return componentCode;
	}

	public void setComponentCode(String componentCode) {
		this.componentCode = componentCode;
	}

	public String getComponentName() {
		return componentName;
	}

	public void setComponentName(String componentName) {
		this.componentName = componentName;
	}

	public String getDcdrFlag() {
		return dcdrFlag;
	}

	public void setDcdrFlag(String dcdrFlag) {
		this.dcdrFlag = dcdrFlag;
	}

	public String getCurrentLicenseKey() {
		return currentLicenseKey;
	}

	public void setCurrentLicenseKey(String currentLicenseKey) {
		this.currentLicenseKey = currentLicenseKey;
	}

	public String getFutureLicenseKey() {
		return futureLicenseKey;
	}

	public void setFutureLicenseKey(String futureLicenseKey) {
		this.futureLicenseKey = futureLicenseKey;
	}

	public String getMachineIp() {
		return machineIp;
	}

	public void setMachineIp(String machineIp) {
		this.machineIp = machineIp;
	}

	public String getPrimaryFlag() {
		return primaryFlag;
	}

	public void setPrimaryFlag(String primaryFlag) {
		this.primaryFlag = primaryFlag;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getMacAddress() {
		return macAddress;
	}

	public void setMacAddress(String macAddress) {
		this.macAddress = macAddress;
	}

	public String getHostname() {
		return hostname;
	}

	public void setHostname(String hostname) {
		this.hostname = hostname;
	}

	public String getPoolType() {
		return poolType;
	}

	public void setPoolType(String poolType) {
		this.poolType = poolType;
	}

	

	

	public String getNoAgent() {
		return noAgent;
	}

	public void setNoAgent(String noAgent) {
		this.noAgent = noAgent;
	}

	public String getNoAgentAllocation() {
		return noAgentAllocation;
	}

	public void setNoAgentAllocation(String noAgentAllocation) {
		this.noAgentAllocation = noAgentAllocation;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAuthStatus() {
		return authStatus;
	}

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getAssignDate() {
		return assignDate;
	}

	public void setAssignDate(String assignDate) {
		this.assignDate = assignDate;
	}

	public String getActiveFlg() {
		return activeFlg;
	}

	public void setActiveFlg(String activeFlg) {
		this.activeFlg = activeFlg;
	}

	public String getMakerCode() {
		return makerCode;
	}

	public void setMakerCode(String makerCode) {
		this.makerCode = makerCode;
	}

	public String getMakerDate() {
		return makerDate;
	}

	public void setMakerDate(String makerDate) {
		this.makerDate = makerDate;
	}

	public String getAuthorCode() {
		return authorCode;
	}

	public void setAuthorCode(String authorCode) {
		this.authorCode = authorCode;
	}

	public String getAuthorDate() {
		return authorDate;
	}

	public void setAuthorDate(String authorDate) {
		this.authorDate = authorDate;
	}

	public String getScreenType() {
		return screenType;
	}

	public void setScreenType(String screenType) {
		this.screenType = screenType;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
