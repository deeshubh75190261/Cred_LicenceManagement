package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "COM_GEN_PARAM_MST")
public class Com_Gen_Param_Mst {

	public Com_Gen_Param_Mst() {

	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PARAM_ID")
	private Long parameterId;

	@Column(name = "PARAMETER_NAME", length = 35)
	private String parameterName;

	@Column(name = "PARAMETER_VALUE", length = 750)
	private String parameterValue;

	@Column(name = "PARAMETER_SRNO")
	private Long parameterSrno;

	@Column(name = "BANK_ID", length = 5)
	private String bankId;

	@Column(name = "MODULE_ID", length = 5)
	private String moduleId;

	@Column(name = "MAKER_DT")
	private Date makerDt;

	@Column(name = "MAKER_CAL_DT")
	private Date makerCalDt;

	@Column(name = "AUTHOR_CD", length = 15)
	private String authorCd;

	@Column(name = "AUTHOR_DT")
	private Date authorDt;

	@Column(name = "AUTHOR_CAL_DT")
	private Date authorCalDt;

	@Column(name = "AUTH_STATUS", length = 1)
	private String authStatus;

	@Column(name = "LAST_CHANGE_ID")
	private Long lastChangeId;

	@Column(name = "PARAMETER_LIST", length = 50)
	private String parameterList;

	@Column(name = "ACTIVE_FLAG", length = 1)
	private String activeFlag;

	@Column(name = "CAN_MODIFY", length = 1)
	private String canModify;

	@Column(name = "PARAMETER_VALUE2", length = 400)
	private String parameterValue2;

	@Column(name = "PARAMETER_VALUE1", length = 400)
	private String parameterValue1;

	@Column(name = "MAKER_CD", length = 15)
	private String makerCd;

	public Long getParameterId() {
		return parameterId;
	}

	public void setParameterId(Long parameterId) {
		this.parameterId = parameterId;
	}

	public String getParameterName() {
		return parameterName;
	}

	public void setParameterName(String parameterName) {
		this.parameterName = parameterName;
	}

	public String getParameterValue() {
		return parameterValue;
	}

	public void setParameterValue(String parameterValue) {
		this.parameterValue = parameterValue;
	}

	public Long getParameterSrno() {
		return parameterSrno;
	}

	public void setParameterSrno(Long parameterSrno) {
		this.parameterSrno = parameterSrno;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public String getModuleId() {
		return moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	public Date getMakerDt() {
		return makerDt;
	}

	public void setMakerDt(Date makerDt) {
		this.makerDt = makerDt;
	}

	public Date getMakerCalDt() {
		return makerCalDt;
	}

	public void setMakerCalDt(Date makerCalDt) {
		this.makerCalDt = makerCalDt;
	}

	public String getAuthorCd() {
		return authorCd;
	}

	public void setAuthorCd(String authorCd) {
		this.authorCd = authorCd;
	}

	public Date getAuthorDt() {
		return authorDt;
	}

	public void setAuthorDt(Date authorDt) {
		this.authorDt = authorDt;
	}

	public Date getAuthorCalDt() {
		return authorCalDt;
	}

	public void setAuthorCalDt(Date authorCalDt) {
		this.authorCalDt = authorCalDt;
	}

	public String getAuthStatus() {
		return authStatus;
	}

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}

	public Long getLastChangeId() {
		return lastChangeId;
	}

	public void setLastChangeId(Long lastChangeId) {
		this.lastChangeId = lastChangeId;
	}

	public String getParameterList() {
		return parameterList;
	}

	public void setParameterList(String parameterList) {
		this.parameterList = parameterList;
	}

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}

	public String getCanModify() {
		return canModify;
	}

	public void setCanModify(String canModify) {
		this.canModify = canModify;
	}

	public String getParameterValue2() {
		return parameterValue2;
	}

	public void setParameterValue2(String parameterValue2) {
		this.parameterValue2 = parameterValue2;
	}

	public String getParameterValue1() {
		return parameterValue1;
	}

	public void setParameterValue1(String parameterValue1) {
		this.parameterValue1 = parameterValue1;
	}

	public String getMakerCd() {
		return makerCd;
	}

	public void setMakerCd(String makerCd) {
		this.makerCd = makerCd;
	}

	

}
