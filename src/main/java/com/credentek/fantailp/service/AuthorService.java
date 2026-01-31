package com.credentek.fantailp.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.credentek.fantailp.entity.Ftp_License_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.model.Ftp_License_Mst_Model;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.LicenseAllocationModel;

public interface AuthorService {

	public String recordUpdateToAuthorize(List<Map<String, String>> inputData);

	public String recordUpdateToReject(List<Map<String, String>> inputData);

	public List<Ftp_Pre_Allocation_Model> getUserChekerMakerLst(
			Ftp_Pre_Allocation_Model licPreAlloMst);

	public String saveLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public String updateAllLicenseKeys(Ftp_Pre_Allocation_Model model);

	public Map<String, String> licenseAsgnmt(LicenseAllocationModel licModel);

	public List<Ftp_License_Mst_Model> readUploadFile(MultipartFile file);

	public List<Ftp_License_Pre_Allocation_Mst> getAuhorisedRecords(Ftp_License_Pre_Allocation_Mst licPreAlloMst);

	public List<Ftp_License_Mst_Model> getLicenseRegDtl(Ftp_License_Mst_Model licMst);

	public String saveLicenseDtl(List<Ftp_License_Mst_Model> licMstLst);

	public String authorizedRegisterLicense(List<Ftp_License_Mst_Model> licMstLst);

	public String rejectRegisterLicense(List<Ftp_License_Mst_Model> licMstLst);

	public Map<String, String> generateLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData);

	public Map<String, String> getComponentList(String screenType);

	public Map<String, String> getUserList();

	public Map<String, String> generateThirdPartyToken(String userName);

	String audittrail(Ftp_Pre_Allocation_Model model);

	
}
