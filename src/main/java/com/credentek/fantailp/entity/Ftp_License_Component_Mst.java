package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "FTP_LICENSE_COMPONENT_MST")
public class Ftp_License_Component_Mst {

	public Ftp_License_Component_Mst() {

	}
	@Id
	private String COMPONENT_CODE;

	private String COMPONENT_NAME;

	private String DCDR_FLAG;

	private String CURRENT_LCN_KEY;

	private String FUTURE_LCN_KEY;
	
	private String MACHINE_IP;
	
	private String PRIMARY_FLAG;
	
	private String MACHINE_NAME;
	
	private String MAC_ADD;
	
	private String HOSTNAME;
	
	private Date startDate;
	
	private Date endDate;
	
	private String EXPIRED_FLAG;
	
	private String LICENCE_FLAG;

	private Date INSERT_DATE;
	
	private String PORT;
	
	

	
	

	public String getEXPIRED_FLAG() {
		return EXPIRED_FLAG;
	}

	public void setEXPIRED_FLAG(String eXPIRED_FLAG) {
		EXPIRED_FLAG = eXPIRED_FLAG;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getMACHINE_IP() {
		return MACHINE_IP;
	}

	public void setMACHINE_IP(String mACHINE_IP) {
		MACHINE_IP = mACHINE_IP;
	}

	public String getPRIMARY_FLAG() {
		return PRIMARY_FLAG;
	}

	public void setPRIMARY_FLAG(String pRIMARY_FLAG) {
		PRIMARY_FLAG = pRIMARY_FLAG;
	}

	public String getMACHINE_NAME() {
		return MACHINE_NAME;
	}

	public void setMACHINE_NAME(String mACHINE_NAME) {
		MACHINE_NAME = mACHINE_NAME;
	}

	public String getMAC_ADD() {
		return MAC_ADD;
	}

	public void setMAC_ADD(String mAC_ADD) {
		MAC_ADD = mAC_ADD;
	}

	public String getHOSTNAME() {
		return HOSTNAME;
	}

	public void setHOSTNAME(String hOSTNAME) {
		HOSTNAME = hOSTNAME;
	}

	public String getCOMPONENT_CODE() {
		return COMPONENT_CODE;
	}

	public void setCOMPONENT_CODE(String cOMPONENT_CODE) {
		COMPONENT_CODE = cOMPONENT_CODE;
	}

	public String getCOMPONENT_NAME() {
		return COMPONENT_NAME;
	}

	public void setCOMPONENT_NAME(String cOMPONENT_NAME) {
		COMPONENT_NAME = cOMPONENT_NAME;
	}

	public String getDCDR_FLAG() {
		return DCDR_FLAG;
	}

	public void setDCDR_FLAG(String dCDR_FLAG) {
		DCDR_FLAG = dCDR_FLAG;
	}

	public String getCURRENT_LCN_KEY() {
		return CURRENT_LCN_KEY;
	}

	public void setCURRENT_LCN_KEY(String cURRENT_LCN_KEY) {
		CURRENT_LCN_KEY = cURRENT_LCN_KEY;
	}

	public String getFUTURE_LCN_KEY() {
		return FUTURE_LCN_KEY;
	}

	public void setFUTURE_LCN_KEY(String fUTURE_LCN_KEY) {
		FUTURE_LCN_KEY = fUTURE_LCN_KEY;
	}

	public String getLICENCE_FLAG() {
		return LICENCE_FLAG;
	}

	public void setLICENCE_FLAG(String lICENCE_FLAG) {
		LICENCE_FLAG = lICENCE_FLAG;
	}

	public Date getINSERT_DATE() {
		return INSERT_DATE;
	}

	public void setINSERT_DATE(Date iNSERT_DATE) {
		INSERT_DATE = iNSERT_DATE;
	}

	public String getPORT() {
		return PORT;
	}

	public void setPORT(String pORT) {
		PORT = pORT;
	}

	

}
