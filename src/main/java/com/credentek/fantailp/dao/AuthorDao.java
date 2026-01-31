package com.credentek.fantailp.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;

import com.credentek.fantailp.entity.Audit_Trail;
import com.credentek.fantailp.entity.ComBankMst;
import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
import com.credentek.fantailp.entity.Ftp_License_Component_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst_Temp;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.model.Ftp_License_Mst_Model;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.LicenseAllocationModel;

public interface AuthorDao {

	public String recordAddOrUpdateIntoPreAlloLicenMstTable( String id, String authStatus, String recId, String userId);
	
	public String deleteRecordFromLicPreAllocMstTmp( String id, String authStatus, String recId);
	
	public String modifyFlagChangeFromLicPreAllocMst(String recId);
	
	

	public List<Ftp_License_Pre_Allocation_Mst_Tmp> getFtpLicAlctnMstTemp(
			Ftp_Pre_Allocation_Model licPreAlloMst);

	void saveLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public String updaterecord(Long id, String authStatus);

	public String getPoolTypeByCompCode(String componentCode);

//	public void saveFtpLicenseCompMst(Ftp_License_Pre_Allocation_Mst lic, String compCode, String compName, String licenseKey);

	public List<Ftp_License_Mst> fetchFtpLiceseMst(String compCode);

	public List<Ftp_License_Pre_Allocation_Mst> getAuthorizedRecord(Ftp_License_Pre_Allocation_Mst licPreAlloMst);

	public List<Ftp_License_Pre_Allocation_Mst> getFtpLicAlctnMst(Ftp_Pre_Allocation_Model licPreAlloMst);

	public List<Ftp_License_Mst> getFtpLicMst(Ftp_License_Mst_Model licMst);

	public String saveFtpLicMstTemp(Ftp_License_Mst_Temp licMst);

	public List<Ftp_License_Mst_Temp> getFtpLicMstTemp(Ftp_License_Mst_Model licMst);

	String updaterecordtmp(Ftp_Pre_Allocation_Model model);

	public String deleteFtpLicenseMstTempRec(Long id);

	public String saveFtpLicMst(Ftp_License_Mst licMst);

	public List<Ftp_License_Mst> getFtpLicMstByCompCode(String compCode);

	public void saveFtpLicenseCompMst(LicenseAllocationModel licModel, String licenseKey, String licenseType);

	public List<Ftp_License_Pre_Allocation_Mst> getPreAllocationMst(LicenseAllocationModel licModel);

	public void addAgentAllocation(String componentCode,long agentAllocation);

	public boolean checkComponentCodeExist(String componentCode);

	public Map<String, String> getUserList();

	public Map<String, String> getComponentList(String screenType);

	public void reducePoolSize(String componentCode, Long noAgentAllocation);

	public boolean findExistingRecord(String componentCode);

	public boolean checkTokenActive(String decryptedUserName);

	public List<Ftp_License_Component_Mst> getFtpCompMstLst(LicenseAllocationModel licModel);

	public String getValueGenParamMst(String parameterName);

	public String saveChangesToAuditTrail(List<Audit_Trail> auditTrailEntries);

	public List<Ftp_License_Pre_Allocation_Mst_Tmp> verifyRecordAuthorTemp(Long id);

	public List<Object[]> getPreAllocationMstTmp(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public List<Object[]> getPreAllocationMst(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public void setAllocationFlag(Ftp_License_Pre_Allocation_Mst preAllMst);

	public void deleteUnAssignedLicense(Ftp_License_Pre_Allocation_Mst singleObject);

	public void saveReleaseLicenseMst(Ftp_License_Pre_Allocation_Mst singleObject);

	public List<Ftp_License_Pre_Allocation_Mst> getMakerAuthorizedRecords(Ftp_Pre_Allocation_Model licPreAlloMst);

	public List<Ftp_License_Mst> getmakerAuthorizedRecord(Ftp_License_Mst_Model licMst);

	public List<ComBankMst> fetchComBankMst();

	public boolean getPreAllocationMstTmp(Ftp_Pre_Allocation_Model model);

	public boolean checkRecordExist(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public void updatePreAllocationMst(Ftp_License_Component_Mst singleObject, String licenseKey, Date startDate,
			Date endDate);

	public void updateCompMst(Ftp_License_Component_Mst singleObject, String licenseKey, Date startDate, Date endDate);

	public List<Object[]> findLicenseWillExpiredRecords();

	public void updateExpireFlagInComponetMst(Object[] singleExpiredRecord);

	public List<String> fetchDominName();

	

	

	

	


}
