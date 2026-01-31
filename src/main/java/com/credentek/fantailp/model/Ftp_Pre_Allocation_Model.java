package com.credentek.fantailp.model;

import java.util.Date;

import javax.persistence.Column;

import org.springframework.stereotype.Component;

@Component
public class Ftp_Pre_Allocation_Model {

	    private Long id;

	    private String userId;

	    private Date assignDate;

	    private String authorCode;

	    private Date authorDate;

	    private String authStatus;

	    private String customerName;

	    private String activeFlag;

	    private Date endDate;

	    private String hostname;

	    private String ip;

	    private Date issueDate;

	    private String licenseKey;

	    private String makerCode;

	    private Date makerDate;

	    private String operatingSystem;

	    private String port;

	    private Date startDate;

	    private String componentCode;
	    
	    private String componentType;

		private Long recId;

		private String agentName;
		
		private String screenType;
		
		private String modifyFlag;
		
		private String allocationNotification;
		
		private String expiryNotification;
		
		private String renewNotification;
		
		private String renewalFlag;
		
		private String renewalFrequency;
		
		
		
		public String getModifyFlag() {
			return modifyFlag;
		}

		public void setModifyFlag(String modifyFlag) {
			this.modifyFlag = modifyFlag;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getUserId() {
			return userId;
		}

		public void setUserId(String userId) {
			this.userId = userId;
		}

		public Date getAssignDate() {
			return assignDate;
		}

		public void setAssignDate(Date assignDate) {
			this.assignDate = assignDate;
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

		public String getAuthStatus() {
			return authStatus;
		}

		public void setAuthStatus(String authStatus) {
			this.authStatus = authStatus;
		}

		
		public String getCustomerName() {
			return customerName;
		}

		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		public String getActiveFlag() {
			return activeFlag;
		}

		public void setActiveFlag(String activeFlag) {
			this.activeFlag = activeFlag;
		}

		public Date getEndDate() {
			return endDate;
		}

		public void setEndDate(Date endDate) {
			this.endDate = endDate;
		}

		public String getHostname() {
			return hostname;
		}

		public void setHostname(String hostname) {
			this.hostname = hostname;
		}

		public String getIp() {
			return ip;
		}

		public void setIp(String ip) {
			this.ip = ip;
		}

		public Date getIssueDate() {
			return issueDate;
		}

		public void setIssueDate(Date issueDate) {
			this.issueDate = issueDate;
		}

		public String getLicenseKey() {
			return licenseKey;
		}

		public void setLicenseKey(String licenseKey) {
			this.licenseKey = licenseKey;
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

		public String getOperatingSystem() {
			return operatingSystem;
		}

		public void setOperatingSystem(String operatingSystem) {
			this.operatingSystem = operatingSystem;
		}

		public String getPort() {
			return port;
		}

		public void setPort(String port) {
			this.port = port;
		}

		public Date getStartDate() {
			return startDate;
		}

		public void setStartDate(Date startDate) {
			this.startDate = startDate;
		}

		public String getComponentCode() {
			return componentCode;
		}

		public void setComponentCode(String componentCode) {
			this.componentCode = componentCode;
		}

		public Long getRecId() {
			return recId;
		}

		public void setRecId(Long recId) {
			this.recId = recId;
		}

		public String getAgentName() {
			return agentName;
		}

		public void setAgentName(String agentName) {
			this.agentName = agentName;
		}

		public String getScreenType() {
			return screenType;
		}

		public void setScreenType(String screenType) {
			this.screenType = screenType;
		}

		public String getComponentType() {
			return componentType;
		}

		public void setComponentType(String componentType) {
			this.componentType = componentType;
		}

		public String getAllocationNotification() {
			return allocationNotification;
		}

		public void setAllocationNotification(String allocationNotification) {
			this.allocationNotification = allocationNotification;
		}

		public String getExpiryNotification() {
			return expiryNotification;
		}

		public void setExpiryNotification(String expiryNotification) {
			this.expiryNotification = expiryNotification;
		}

		public String getRenewNotification() {
			return renewNotification;
		}

		public void setRenewNotification(String renewNotification) {
			this.renewNotification = renewNotification;
		}

		public String getRenewalFlag() {
			return renewalFlag;
		}

		public void setRenewalFlag(String renewalFlag) {
			this.renewalFlag = renewalFlag;
		}

		public String getRenewalFrequency() {
			return renewalFrequency;
		}

		public void setRenewalFrequency(String renewalfrequency) {
			this.renewalFrequency = renewalfrequency;
		}

		
}
