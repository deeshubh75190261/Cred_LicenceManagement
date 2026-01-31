package com.credentek.fantailp.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.credentek.fantailp.config.TokenManager;
import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.core.Sequence;
import com.credentek.fantailp.dao.AuthorDao;
import com.credentek.fantailp.entity.Audit_Trail;
import com.credentek.fantailp.entity.ComBankMst;
import com.credentek.fantailp.entity.Ftp_License_Component_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst_Temp;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.model.Ftp_License_Mst_Model;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.LicenseAllocationModel;



@Service
public class AuthorServiceImpl implements AuthorService {

	private static final Logger log = LogManager.getLogger(AuthorServiceImpl.class);

	@Autowired
	private AuthorDao authorDao;

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	private CommonService commonService;

	@Autowired
	private TokenManager tockenMgr;

	@Override
	public String recordUpdateToAuthorize(List<Map<String, String>> inputData) {

		log.info("Inside recordUpdateToAuthorize() ");

		String response = "";
		String authorize = "";
		int inputListSize = inputData.size();
		try {

			for (Map<String, String> map : inputData) {

				String id = (map.get("id") != null && !map.get("id").isEmpty()) ? map.get("id") : "0";
				String authStatus = map.get("authStatus");
				String recId = (map.get("recId") != null && !map.get("recId").isEmpty()) ? map.get("recId") : "0";
				String userId = (map.get("userId") != null && !map.get("userId").isEmpty()) ? map.get("userId") : "";
				if (!"A".equalsIgnoreCase(authStatus)) {

					response = authorDao.recordAddOrUpdateIntoPreAlloLicenMstTable(id, authStatus, recId, userId);

					if ("SUCCESS".equals(response)) {

						authorize = authorDao.deleteRecordFromLicPreAllocMstTmp(id, authStatus, recId);
						response = inputListSize + " Record(s) Authorized Successfully.";
					}
				} else {

					response = "Error in Authorize ";
				}
			}
		} catch (Exception e) {
			log.error("Error : recordUpdateToAuthorize() ", e);
		}
		return response;
	}

	@Override
	public String recordUpdateToReject(List<Map<String, String>> inputData) {

		log.info("Inside recordUpdateToReject() ");
		int inputListSize = inputData.size();
		String response = "";
		try {

			for (Map<String, String> map : inputData) {

				String id = map.get("id");
				String authStatus = map.get("authStatus");
				String recId = map.get("recId");
				String componentCode = map.get("componentCode");
				String machineName = map.containsKey("machineName") ? map.get("machineName") : null;

				if (!"A".equalsIgnoreCase(authStatus)) {

					response = authorDao.deleteRecordFromLicPreAllocMstTmp(id, authStatus, recId);

					log.info("Machine Name -" + machineName + " Component Code " + componentCode
							+ " successfully rejected.");
					if (!"ERROR".equals(response) && !"".equals(response)) {

						List<Ftp_License_Mst> ftpLicLst = authorDao.fetchFtpLiceseMst(componentCode);
						for (Ftp_License_Mst lic : ftpLicLst) {
							authorDao.reducePoolSize(lic.getComponentCode(), lic.getNoLicenseAllocation());
						}
						// response = authorDao.modifyFlagChangeFromLicPreAllocMst(recId);
					}
					response = inputListSize + "  Record(s) Rejected Successfully.";
				} else {
					response = "Unable to autorize the record as it is already authorized";
				}
			}
		} catch (Exception e) {
			log.error("Error : recordUpdateToReject() ", e);
			response = "ERROR";
		}
		return response;
	}

	@Override
	public List<Ftp_Pre_Allocation_Model> getUserChekerMakerLst(Ftp_Pre_Allocation_Model licPreAlloMst) {

		List<Ftp_Pre_Allocation_Model> respList = new ArrayList<>();
		Ftp_Pre_Allocation_Model allocationModel = new Ftp_Pre_Allocation_Model();

		try {
			List<Ftp_License_Pre_Allocation_Mst_Tmp> tempLst = authorDao.getFtpLicAlctnMstTemp(licPreAlloMst);

			for (Ftp_License_Pre_Allocation_Mst_Tmp temp : tempLst) {
				allocationModel = new Ftp_Pre_Allocation_Model();

				allocationModel.setActiveFlag(temp.getActiveFlag());
				allocationModel.setAgentName(temp.getAgentName());
				allocationModel.setAssignDate(temp.getAssignDate());
				allocationModel.setAuthorCode(temp.getAuthorCode());
				allocationModel.setAuthorDate(temp.getAuthorDate());
				allocationModel.setAuthStatus(temp.getAuthStatus());
				allocationModel.setCustomerName(temp.getCustomerName());
				allocationModel.setComponentCode(temp.getComponentCode());
				allocationModel.setComponentType(Utils.getComponentName(temp.getComponentCode()));
				allocationModel.setEndDate(temp.getEndDate());
				allocationModel.setHostname(temp.getHostname());
				allocationModel.setId(temp.getId());
				allocationModel.setIp(temp.getIp());
				allocationModel.setIssueDate(temp.getIssueDate());
				allocationModel.setLicenseKey(temp.getLicenseKey());
				allocationModel.setMakerCode(temp.getMakerCode());
				allocationModel.setMakerDate(temp.getMakerDate());
				allocationModel.setOperatingSystem(temp.getOperatingSystem());
				allocationModel.setPort(temp.getPort());
				allocationModel.setStartDate(temp.getStartDate());
				allocationModel.setUserId(temp.getUserId());
				allocationModel.setRecId((temp.getRecId()));
				allocationModel.setAllocationNotification(temp.getAllocationNotification());
				allocationModel.setExpiryNotification(temp.getExpiryNotification());
				allocationModel.setRenewNotification(temp.getRenewNotification());
				allocationModel.setRenewalFrequency(temp.getRenewalFrequency());
				allocationModel.setRenewalFlag(temp.getRenewalFlag());

				respList.add(allocationModel);
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				List<Ftp_License_Pre_Allocation_Mst> makerauthorizedRecordLst = authorDao
						.getMakerAuthorizedRecords(licPreAlloMst);

				for (Ftp_License_Pre_Allocation_Mst temp : makerauthorizedRecordLst) {
					allocationModel = new Ftp_Pre_Allocation_Model();

					allocationModel.setActiveFlag(temp.getActiveFlag());
					allocationModel.setAgentName(temp.getAgentName());
					allocationModel.setAssignDate(temp.getAssignDate());
					allocationModel.setAuthorCode(temp.getAuthorCode());
					allocationModel.setAuthorDate(temp.getAuthorDate());
					allocationModel.setAuthStatus(temp.getAuthStatus());
					allocationModel.setCustomerName(temp.getCustomerName());
					allocationModel.setComponentCode(temp.getComponentCode());
					allocationModel.setComponentType(Utils.getComponentName(temp.getComponentCode()));
					allocationModel.setEndDate(temp.getEndDate());
					allocationModel.setHostname(temp.getHostname());
					allocationModel.setIp(temp.getIp());
					allocationModel.setIssueDate(temp.getIssueDate());
					allocationModel.setLicenseKey(temp.getLicenseKey());
					allocationModel.setMakerCode(temp.getMakerCode());
					allocationModel.setMakerDate(temp.getMakerDate());
					allocationModel.setOperatingSystem(temp.getOperatingSystem());
					allocationModel.setPort(temp.getPort());
					allocationModel.setStartDate(temp.getStartDate());
					allocationModel.setUserId(temp.getUserId());
					allocationModel.setRecId(temp.getId());
					allocationModel.setId(temp.getId());
					allocationModel.setModifyFlag(temp.getModifyFlag());
					allocationModel.setAllocationNotification(temp.getAllocationNotification());
					allocationModel.setExpiryNotification(temp.getExpiryNotification());
					allocationModel.setRenewNotification(temp.getRenewNotification());
					allocationModel.setRenewalFlag(temp.getRenewalFlag());
					allocationModel.setRenewalFrequency(temp.getRenewalFrequency());

					respList.add(allocationModel);
				}
			}

			List<Ftp_License_Pre_Allocation_Mst> mstLst = authorDao.getFtpLicAlctnMst(licPreAlloMst);

			for (Ftp_License_Pre_Allocation_Mst temp : mstLst) {
				allocationModel = new Ftp_Pre_Allocation_Model();

				allocationModel.setActiveFlag(temp.getActiveFlag());
				allocationModel.setAgentName(temp.getAgentName());
				allocationModel.setAssignDate(temp.getAssignDate());
				allocationModel.setAuthorCode(temp.getAuthorCode());
				allocationModel.setAuthorDate(temp.getAuthorDate());
				allocationModel.setAuthStatus(temp.getAuthStatus());
				allocationModel.setCustomerName(temp.getCustomerName());
				allocationModel.setComponentCode(temp.getComponentCode());
				allocationModel.setComponentType(Utils.getComponentName(temp.getComponentCode()));
				allocationModel.setEndDate(temp.getEndDate());
				allocationModel.setHostname(temp.getHostname());
				allocationModel.setIp(temp.getIp());
				allocationModel.setIssueDate(temp.getIssueDate());
				allocationModel.setLicenseKey(temp.getLicenseKey());
				allocationModel.setMakerCode(temp.getMakerCode());
				allocationModel.setMakerDate(temp.getMakerDate());
				allocationModel.setOperatingSystem(temp.getOperatingSystem());
				allocationModel.setPort(temp.getPort());
				allocationModel.setStartDate(temp.getStartDate());
				allocationModel.setUserId(temp.getUserId());
				allocationModel.setRecId(temp.getId());
				allocationModel.setId(temp.getId());
				allocationModel.setModifyFlag(temp.getModifyFlag());
				allocationModel.setAllocationNotification(temp.getAllocationNotification());
				allocationModel.setExpiryNotification(temp.getExpiryNotification());
				allocationModel.setRenewNotification(temp.getRenewNotification());
				allocationModel.setRenewalFrequency(temp.getRenewalFrequency());
				allocationModel.setRenewalFlag(temp.getRenewalFlag());

				respList.add(allocationModel);
			}

		} catch (Exception e) {
			log.error("Error : updateAuthStatus() ", e);

		} catch (Throwable e) {
			log.error("Error : updateAuthStatus() ", e);
		}
		return respList;
	}

	@Override
	public String saveLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.info("Inside saveLicenseKey");
		try {

			String expiryNotificationStr = inputData.getExpiryNotification();
			String renewNotificationstr = inputData.getRenewNotification();
			String allocationNotificationstr = inputData.getAllocationNotification();

			List<String> machineNames = new ArrayList<>();

			List<String[]> nonNullNotifications = new ArrayList<>();

			// Add non-null notification strings to the list
			if (expiryNotificationStr != null) {
				nonNullNotifications.add(expiryNotificationStr.split(","));
			}
			if (renewNotificationstr != null) {
				nonNullNotifications.add(renewNotificationstr.split(","));
			}
			if (allocationNotificationstr != null) {
				nonNullNotifications.add(allocationNotificationstr.split(","));
			}

			if (!nonNullNotifications.isEmpty()) {

				for (String[] notification : nonNullNotifications) {
					for (String numStr : notification) {
						if (!numStr.isEmpty()) {
							try {
								int num = Integer.parseInt(numStr.trim());

							} catch (NumberFormatException e) {

								e.printStackTrace();
								log.error("Error while parsing integer from string: ", e);
							}
						}
					}
				}
			}



			boolean isRecordExist = authorDao.checkRecordExist(inputData);

			if (isRecordExist) {
				return "Already exist";
			} else {
				// save the license key
				inputData.setAuthStatus("N");
				authorDao.saveLicenseKey(inputData);

				List<Ftp_License_Mst> ftpLicMstLst = authorDao.fetchFtpLiceseMst(inputData.getComponentCode());

				for (Ftp_License_Mst licMst : ftpLicMstLst) {
					authorDao.addAgentAllocation(inputData.getComponentCode(), licMst.getNoLicenseAllocation());
				}
				return "License key saved successfully";
			}

		} catch (Exception e) {
			log.error("Error while saving license key", e);
		} catch (Throwable th) {
			log.error("Unexpected error occurred", th);
		}

		return "Failed to save license key";
	}

	@Override
	public String updateAllLicenseKeys(Ftp_Pre_Allocation_Model model) {
		log.info("Inside updateAllLicenseKeys()");
		String response = "";
		try {
			boolean isRecordExist = authorDao.getPreAllocationMstTmp(model);

			if (isRecordExist) {
				response = "Already exist";
			} else {
				audittrail(model);
				response = authorDao.updaterecordtmp(model);
			}

		} catch (Exception e) {
			log.error("Error: updateAllLicenseKeys", e);
			response = "ERROR";
		} catch (Throwable e) {
			log.error("Error: updateAllLicenseKeys", e);
			response = "ERROR";
		}
		return response;
	}

	@Override
	public Map<String, String> licenseAsgnmt(LicenseAllocationModel licModel) {
		log.info("Inside licenseAsgnmt: ComponentCode:" + licModel.getComponentCode());

		Map<String, String> respMap = new HashMap<>();
		String licenseKey = "";
		try {
			List<Ftp_License_Component_Mst> compMstLst = authorDao.getFtpCompMstLst(licModel);
			
			if (compMstLst != null && !compMstLst.isEmpty()) {
				for (Ftp_License_Component_Mst compMst : compMstLst) {
					respMap.put("licenseKey", compMst.getCURRENT_LCN_KEY());
					respMap.put("response", "SUCCESS");
					respMap.put("errorMsg", "License Key Available in Component Master.");
				}

			} else {
				
				List<Ftp_License_Pre_Allocation_Mst> responseLst = authorDao.getPreAllocationMst(licModel);
				
				if (responseLst != null && !responseLst.isEmpty()  ) {

					for (Ftp_License_Pre_Allocation_Mst preAllMst : responseLst) {
						respMap.put("licenseKey", preAllMst.getLicenseKey());
						respMap.put("response", "SUCCESS");
						respMap.put("errorMsg", "License Key Available");

						setLicenseModel(licModel, preAllMst);

						authorDao.saveFtpLicenseCompMst(licModel, preAllMst.getLicenseKey(), "N");
						authorDao.setAllocationFlag(preAllMst);

						//mSequnce.loadAllSeq();
						
						Map<String, String> alertDataMap = new HashMap<>();
						alertDataMap.put("alertData", licModel.getAgentName() );
						alertDataMap.put("remarks", Utils.getComponentName(preAllMst.getComponentCode())
								+ " License Key Allocation Successfully Done.");
						alertDataMap.put("eventId", "EXP-445");
						alertDataMap.put("machineId", licModel.getIpOrFQDR());
						alertDataMap.put("bankId", "");
						alertDataMap.put("mobileApiNotification", "I");

						commonService.processAlertDtl(alertDataMap);
						log.info("Inside processAlertDtl ");
					}

				} else {
					List<Ftp_License_Mst> responseLst1 = authorDao.getFtpLicMstByCompCode(licModel.getComponentCode());

					for (Ftp_License_Mst lic : responseLst1) {

						if ("Named".equals(lic.getPoolType())) {
							respMap.put("licenseKey", "");
							respMap.put("response", "SUCCESS");
							respMap.put("errorMsg", "License is not available for Licensee.");

							return respMap;
						} else if ("Floating".equals(lic.getPoolType())) {
							// create new License
							if (lic.getNoLicenseAllocation() < lic.getNoLicense() || ("N".equals(lic.getAuthStatus())
									&& lic.getNoLicense() == lic.getNoLicenseAllocation())) {

								List<ComBankMst> combankMstLst = authorDao.fetchComBankMst();

								String bankName = "";

								for (ComBankMst bankMst : combankMstLst) {
									bankName = bankMst.getBankName();
								}

								String dateFormate = "yyyyMMdd";

								if ("AGW".equals(licModel.getComponentCode())
										|| "AGU".equals(licModel.getComponentCode())) {
									dateFormate = authorDao.getValueGenParamMst("LICENSE_KEY_DATE_FORMATE");
								}

								if (licModel.getEndDateString() == null || "".equals(licModel.getEndDateString())) {
									List<Ftp_License_Mst> licMstLst = authorDao
											.fetchFtpLiceseMst(licModel.getComponentCode());

									for (Ftp_License_Mst licMst : licMstLst) {
										licModel.setEndDateString(
												Utils.convertDateFormat(licMst.getEndDate(), dateFormate));
									}
								}

								licModel.setStartDateString(Utils.convertDateFormat(
										Utils.toDate(licModel.getStartDateString(), "yyMM"), dateFormate));
								licModel.setEndDateString(Utils.convertDateFormat(
										Utils.toDate(licModel.getEndDateString(), dateFormate), dateFormate));

								licenseKey = Utils.generateLicenseKey(bankName, licModel.getStartDateString(),
										licModel.getEndDateString(), licModel.getComponentCode(),
										licModel.getHostName().toUpperCase(), 1);

								authorDao.saveFtpLicenseCompMst(licModel, licenseKey, "F");
								authorDao.addAgentAllocation(licModel.getComponentCode(), lic.getNoLicenseAllocation());

								respMap.put("licenseKey", licenseKey);
								respMap.put("response", "SUCCESS");
								respMap.put("errorMsg", "License Key Generated.");

								// Added on 07-05-2024

//								Map<String, String> alertDataMap = new HashMap<>();
//								alertDataMap.put("alertData", licModel.getComponentName());
//								alertDataMap.put("remarks", "License Allocation Successfully Done.");
//								alertDataMap.put("eventId", "EXP-445");
//								alertDataMap.put("machineId", licModel.getIpOrFQDR());
//								alertDataMap.put("bankId", licModel.getBankName());
//								alertDataMap.put("mobileApiNotification", "I");
	//
//								commonService.processAlertDtl(alertDataMap);

							} else {
								respMap.put("licenseKey", "");
								respMap.put("response", "SUCCESS");
								respMap.put("errorMsg", "Pool limit is exhausted.");
							}

						} else {
							respMap.put("licenseKey", "");
							respMap.put("response", "ERROR");
							respMap.put("errorMsg", "Technical Error");
						}
					}
				}
			}

		} catch (Exception e) {
			log.error("Error: licenseAsgnmt", e);
		} catch (Throwable e) {
			log.error("Error: licenseAsgnmt", e);
		}
		return respMap;
	}

	private void setLicenseModel(LicenseAllocationModel licModel, Ftp_License_Pre_Allocation_Mst preAllMst) {
		try {
			licModel.setAgentName(preAllMst.getAgentName());
			licModel.setComponentCode(preAllMst.getComponentCode());
			licModel.setEndDateString(Utils.convertDateFormat(preAllMst.getEndDate(), "yyyyMMdd"));
			licModel.setHostName(preAllMst.getHostname());
			licModel.setIpOrFQDR(preAllMst.getIp());
			licModel.setOperatingSystem(preAllMst.getOperatingSystem());
			licModel.setPort(preAllMst.getPort());
			licModel.setStartDateString(Utils.convertDateFormat(preAllMst.getStartDate(), "yyyyMMdd"));

		} catch (Exception e) {
			log.error("Error: setLicenseModel", e);
		}

	}

	@Override
	public List<Ftp_License_Mst_Model> readUploadFile(MultipartFile file) {
		log.info("Inside readUploadFile");

		List<Ftp_License_Mst_Model> licenseKeys = new ArrayList<>();

		try {
			String line;
			BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
			while ((line = reader.readLine()) != null) {
				if (line.contains("LICENSE_KEY")) {
					Ftp_License_Mst_Model modelObj = new Ftp_License_Mst_Model();
					String[] parts = line.split(":");
					if (parts.length == 2) {
						String decryptData = parts[1].trim();
						String[] dataArr = Utils.decryptLicensedKey(decryptData, decryptData.length()).split("\\|");
						if (dataArr.length >= 6) {
							modelObj.setBankId(dataArr[0]);
							modelObj.setStartDate(
									Utils.convertDateFormat(Utils.toDate(dataArr[1], "yyyyMMdd"), "dd-MM-yyyy"));
							modelObj.setEndDate(
									Utils.convertDateFormat(Utils.toDate(dataArr[2], "yyyyMMdd"), "dd-MM-yyyy"));
							modelObj.setComponentCode(dataArr[3]);
							modelObj.setComponentName(Utils.getComponentName(dataArr[3]));
							modelObj.setNoAgent(dataArr[4]);
							// modelObj.setNoUser(dataArr[5]);
							if (dataArr.length >= 6) {
								modelObj.setPoolType(dataArr[5]);
							}

							modelObj.setCurrentLicenseKey(decryptData);
							modelObj.setErrorMsg("SUCCESS");
							modelObj.setMessage("File Uploaded Successfully.");
							licenseKeys.add(modelObj);
						} else {
							modelObj.setErrorMsg("ERROR");
							modelObj.setMessage("Please select the correct license file.");
							licenseKeys.add(modelObj);
						}
					}
				}
			}
			reader.close();

			if (licenseKeys.isEmpty()) {
				Ftp_License_Mst_Model modelObj = new Ftp_License_Mst_Model();
				modelObj.setErrorMsg("ERROR");
				modelObj.setMessage("No LICENSE KEY found in the file.");

				licenseKeys.add(modelObj);
			}
		} catch (Exception e) {
			log.error("Error: readUploadFile", e);
		} catch (Throwable e) {
			log.error("Error: readUploadFile", e);
		}
		return licenseKeys;
	}

	@Override
	public List<Ftp_License_Pre_Allocation_Mst> getAuhorisedRecords(Ftp_License_Pre_Allocation_Mst licPreAlloMst) {
		log.info("Inside getAuhorizedRecords");
		List<Ftp_License_Pre_Allocation_Mst> respLst = new ArrayList<Ftp_License_Pre_Allocation_Mst>();
		try {

			respLst = authorDao.getAuthorizedRecord(licPreAlloMst);

		} catch (Exception e) {
			log.error("Error: getAuhorizedRecords", e);
		} catch (Throwable e) {
			log.error("Error: getAuhorizedRecords", e);
		}
		return respLst;
	}

	@Override
	public List<Ftp_License_Mst_Model> getLicenseRegDtl(Ftp_License_Mst_Model licMst) {
		log.info("Inside getLicenseRegDtl");
		List<Ftp_License_Mst_Model> respLst = new ArrayList<>();
		List<Ftp_License_Mst> licMstLst = new ArrayList<>();
		List<Ftp_License_Mst> makerAuthorizedRecord = new ArrayList<>();
		List<Ftp_License_Mst_Temp> licMstTempLst = new ArrayList<>();
		Ftp_License_Mst_Model model = new Ftp_License_Mst_Model();
		try {
			licMstTempLst = authorDao.getFtpLicMstTemp(licMst);

			for (Ftp_License_Mst_Temp lic : licMstTempLst) {
				model = new Ftp_License_Mst_Model();

				model.setId(lic.getId());
				model.setComponentCode(lic.getComponentCode());
				model.setComponentName(Utils.getComponentName(lic.getComponentCode()));
				model.setCurrentLicenseKey(lic.getCurrentLicenseKey());
				model.setDcdrFlag(lic.getDcdrFlag());
				if (lic.getEndDate() != null) {
					model.setEndDate(Utils.convertDateFormat(lic.getEndDate(), "dd-MM-yyyy"));
				}
				model.setFutureLicenseKey(lic.getFutureLicenseKey());
				model.setHostname(lic.getHostname());
				model.setMacAddress(lic.getMacAddress());
				model.setMachineIp(lic.getMachineIp());
				model.setMachineName(lic.getMachineName());
				model.setNoAgent(Utils.safeString(lic.getNoLicense()));
				model.setNoAgentAllocation(Utils.safeString(lic.getNoLicenseAllocation()));
				model.setPoolType(lic.getPoolType());
				model.setPrimaryFlag(lic.getPrimaryFlag());
				if (lic.getStartDate() != null) {
					model.setStartDate(Utils.convertDateFormat(lic.getStartDate(), "dd-MM-yyyy"));
				}
				model.setAuthorCode(lic.getAUTHOR_CD());
				if ("Y".equals(lic.getAuthStatus())) {
					model.setAuthStatus("Authorized");
				} else {
					model.setAuthStatus("New");
				}
				model.setActiveFlg(lic.getACTIVE_FLAG());
				model.setMakerCode(lic.getMAKER_CD());

				if (lic.getStartDate() != null) {
					model.setStartDate(Utils.convertDateFormat(lic.getStartDate(), "dd-MM-yyyy"));
				}
				if (lic.getASSIGN_DT() != null) {
					model.setAssignDate(Utils.convertDateFormat(lic.getASSIGN_DT(), "dd-MM-yyyy"));
				}
				if (lic.getAUTHOR_DT() != null) {
					model.setAuthorDate(Utils.convertDateFormat(lic.getAUTHOR_DT(), "dd-MM-yyyy"));
				}
				if (lic.getMAKER_DT() != null) {
					model.setMakerDate(Utils.convertDateFormat(lic.getMAKER_DT(), "dd-MM-yyyy"));
				}
				if (lic.getISSUE_DT() != null) {
					model.setIssueDate(Utils.convertDateFormat(lic.getISSUE_DT(), "dd-MM-yyyy"));
				}
				respLst.add(model);
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				makerAuthorizedRecord = authorDao.getmakerAuthorizedRecord(licMst);

				for (Ftp_License_Mst lic : makerAuthorizedRecord) {
					model = new Ftp_License_Mst_Model();

					model.setComponentCode(lic.getComponentCode());
					model.setComponentName(Utils.getComponentName(lic.getComponentCode()));
					model.setCurrentLicenseKey(lic.getCurrentLicenseKey());
					model.setDcdrFlag(lic.getDcdrFlag());
					if (lic.getEndDate() != null) {
						model.setEndDate(Utils.convertDateFormat(lic.getEndDate(), "dd-MM-yyyy"));
					}
					model.setFutureLicenseKey(lic.getFutureLicenseKey());
					model.setHostname(lic.getHostname());
					model.setMacAddress(lic.getMacAddress());
					model.setMachineIp(lic.getMachineIp());
					model.setMachineName(lic.getMachineName());
					model.setNoAgent(Utils.safeString(lic.getNoLicense()));
					model.setNoAgentAllocation(Utils.safeString(lic.getNoLicenseAllocation()));
					model.setPoolType(lic.getPoolType());
					model.setPrimaryFlag(lic.getPrimaryFlag());
					model.setAuthorCode(lic.getAUTHOR_CD());
					if ("Y".equals(lic.getAuthStatus())) {
						model.setAuthStatus("Authorized");
					} else {
						model.setAuthStatus("New");
					}

					model.setActiveFlg(lic.getACTIVE_FLAG());
					model.setMakerCode(lic.getMAKER_CD());

					if (lic.getStartDate() != null) {
						model.setStartDate(Utils.convertDateFormat(lic.getStartDate(), "dd-MM-yyyy"));
					}
					if (lic.getASSIGN_DT() != null) {
						model.setAssignDate(Utils.convertDateFormat(lic.getASSIGN_DT(), "dd-MM-yyyy"));
					}
					if (lic.getAUTHOR_DT() != null) {
						model.setAuthorDate(Utils.convertDateFormat(lic.getAUTHOR_DT(), "dd-MM-yyyy"));
					}
					if (lic.getMAKER_DT() != null) {
						model.setMakerDate(Utils.convertDateFormat(lic.getMAKER_DT(), "dd-MM-yyyy"));
					}
					if (lic.getISSUE_DT() != null) {
						model.setIssueDate(Utils.convertDateFormat(lic.getISSUE_DT(), "dd-MM-yyyy"));
					}

					respLst.add(model);
				}
			}

			licMstLst = authorDao.getFtpLicMst(licMst);

			for (Ftp_License_Mst lic : licMstLst) {
				model = new Ftp_License_Mst_Model();

				model.setComponentCode(lic.getComponentCode());
				model.setComponentName(Utils.getComponentName(lic.getComponentCode()));
				model.setCurrentLicenseKey(lic.getCurrentLicenseKey());
				model.setDcdrFlag(lic.getDcdrFlag());
				if (lic.getEndDate() != null) {
					model.setEndDate(Utils.convertDateFormat(lic.getEndDate(), "dd-MM-yyyy"));
				}
				model.setFutureLicenseKey(lic.getFutureLicenseKey());
				model.setHostname(lic.getHostname());
				model.setMacAddress(lic.getMacAddress());
				model.setMachineIp(lic.getMachineIp());
				model.setMachineName(lic.getMachineName());
				model.setNoAgent(Utils.safeString(lic.getNoLicense()));
				model.setNoAgentAllocation(Utils.safeString(lic.getNoLicenseAllocation()));
				model.setPoolType(lic.getPoolType());
				model.setPrimaryFlag(lic.getPrimaryFlag());
				model.setAuthorCode(lic.getAUTHOR_CD());
				if ("Y".equals(lic.getAuthStatus())) {
					model.setAuthStatus("Authorized");
				} else {
					model.setAuthStatus("New");
				}

				model.setActiveFlg(lic.getACTIVE_FLAG());
				model.setMakerCode(lic.getMAKER_CD());

				if (lic.getStartDate() != null) {
					model.setStartDate(Utils.convertDateFormat(lic.getStartDate(), "dd-MM-yyyy"));
				}
				if (lic.getASSIGN_DT() != null) {
					model.setAssignDate(Utils.convertDateFormat(lic.getASSIGN_DT(), "dd-MM-yyyy"));
				}
				if (lic.getAUTHOR_DT() != null) {
					model.setAuthorDate(Utils.convertDateFormat(lic.getAUTHOR_DT(), "dd-MM-yyyy"));
				}
				if (lic.getMAKER_DT() != null) {
					model.setMakerDate(Utils.convertDateFormat(lic.getMAKER_DT(), "dd-MM-yyyy"));
				}
				if (lic.getISSUE_DT() != null) {
					model.setIssueDate(Utils.convertDateFormat(lic.getISSUE_DT(), "dd-MM-yyyy"));
				}

				respLst.add(model);
			}

		} catch (Exception e) {
			log.error("Error: getLicenseRegDtl", e);
		} catch (Throwable e) {
			log.error("Error: getLicenseRegDtl", e);
		}
		return respLst;
	}

	@Override
	public String saveLicenseDtl(List<Ftp_License_Mst_Model> licMstLst) {
		log.info("Inside saveLicenseDtl");
		String response = "";
		try {
			int count = 0;

			for (Ftp_License_Mst_Model model : licMstLst) {

				boolean recordExist = authorDao.findExistingRecord(model.getComponentCode());

				if (recordExist) {
					response = "License Key Already Exists";
				} else {

					Ftp_License_Mst_Temp licMst = new Ftp_License_Mst_Temp();

					licMst.setComponentCode(model.getComponentCode());
					licMst.setComponentName(Utils.getComponentName(model.getComponentCode()));
					licMst.setCurrentLicenseKey(model.getCurrentLicenseKey());
					licMst.setDcdrFlag("");
					licMst.setEndDate(Utils.toDate(model.getEndDate(), "dd-MM-yyyy"));
					licMst.setFutureLicenseKey("");
					licMst.setHostname(model.getHostname());
					licMst.setMacAddress("");
					licMst.setMachineIp("");
					licMst.setMachineName("");
					licMst.setNoLicense(Utils.safeLong(model.getNoAgent()));
					licMst.setNoLicenseAllocation(Utils.safeLong(model.getNoAgentAllocation()));
					licMst.setPoolType(model.getPoolType());
					licMst.setPrimaryFlag("");
					licMst.setStartDate(Utils.toDate(model.getStartDate(), "dd-MM-yyyy"));
					licMst.setACTIVE_FLAG("Y");
					licMst.setMAKER_CD(model.getMakerCode());
					licMst.setMAKER_DT(new Date());
					licMst.setAuthStatus("N");

					licMst.setAutoRenewFrequency(365L);

					String resp = authorDao.saveFtpLicMstTemp(licMst);

					if ("SUCCESS".equals(resp)) {
						count++;
					}
					response = count + " Record(s) saved successfully";
				}
			}
		} catch (Exception e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Record failed to save.";
		} catch (Throwable e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Record failed to save.";
		}

		return response;
	}

	@Override
	public String authorizedRegisterLicense(List<Ftp_License_Mst_Model> licMstLst) {
		String response = "";
		String resp = "";
		int count = 1;
		try {

			for (Ftp_License_Mst_Model model : licMstLst) {

				boolean isComponentCodeExist = authorDao.checkComponentCodeExist(model.getComponentCode());

				if (isComponentCodeExist) {

					response = "Data already available with " + model.getComponentCode() + " this component code";

				} else {
					Ftp_License_Mst licMst = new Ftp_License_Mst();

					licMst.setComponentCode(model.getComponentCode());
					licMst.setComponentName(Utils.getComponentName(model.getComponentCode()));
					licMst.setCurrentLicenseKey(model.getCurrentLicenseKey());
					licMst.setDcdrFlag("Y");
					licMst.setEndDate(Utils.toDate(model.getEndDate(), "dd-MM-yyyy"));
					licMst.setFutureLicenseKey("");
					licMst.setHostname(model.getHostname());
					licMst.setMacAddress("");
					licMst.setMachineIp("");
					licMst.setMachineName("");
					licMst.setNoLicense(Utils.safeLong(model.getNoAgent()));
					licMst.setNoLicenseAllocation(Utils.safeLong(model.getNoAgentAllocation()));
					licMst.setPoolType(model.getPoolType());
					licMst.setPrimaryFlag("");
					licMst.setStartDate(Utils.toDate(model.getStartDate(), "dd-MM-yyyy"));
					licMst.setAutoRenewFrequency(365L);
					licMst.setACTIVE_FLAG("Y");
					licMst.setMAKER_CD(model.getMakerCode());
					licMst.setMAKER_DT(Utils.toDate(model.getMakerDate(), "dd-MM-yyyy"));
					licMst.setAUTHOR_CD(model.getAuthorCode());
					licMst.setAUTHOR_DT(new Date());
					licMst.setAuthStatus("Y");

					resp = authorDao.saveFtpLicMst(licMst);
					response = count + "Record(s) successfully authorized.";

					if ("SUCCESS".equals(resp)) {
						count++;
						authorDao.deleteFtpLicenseMstTempRec(model.getId());
					}

					log.info("Component Code " + model.getComponentCode() + " successfully authorized.");
				}
			}
		} catch (Exception e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Technical Error";
		} catch (Throwable e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Technical Error";
		}
		return response;
	}

	@Override
	public String rejectRegisterLicense(List<Ftp_License_Mst_Model> licMstLst) {
		String response = "";
		try {
			int count = 0;

			for (Ftp_License_Mst_Model model : licMstLst) {
				authorDao.deleteFtpLicenseMstTempRec(model.getId());
				count++;
				log.info("Component Code " + model.getComponentCode() + " successfully Rejected.");
			}
			response = count + " Record(s) successfully rejected.";

		} catch (Exception e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Technical Error";
		} catch (Throwable e) {
			log.error("Error: saveLicenseDtl", e);
			response = "Technical Error";
		}
		return response;
	}

	@Override
	public Map<String, String> generateLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.error("Inside generateLicenseKey");

		Map<String, String> respMap = new HashMap<>();
		String response = "";
		String bankName = "";
		try {

			String authStatus = inputData.getAuthStatus() == null ? "" : inputData.getAuthStatus();

			List<Ftp_License_Mst> ftpLicMstLst = authorDao.fetchFtpLiceseMst(inputData.getComponentCode());
			List<ComBankMst> combankMstLst = authorDao.fetchComBankMst();

			for (ComBankMst bankMst : combankMstLst) {
				bankName = bankMst.getBankName();
			}

			if (ftpLicMstLst != null && !ftpLicMstLst.isEmpty()) {
				for (Ftp_License_Mst licMst : ftpLicMstLst) {

					if (licMst.getNoLicense() > licMst.getNoLicenseAllocation()
							|| ("N".equals(authStatus) && licMst.getNoLicense() == licMst.getNoLicenseAllocation())) {

						if (inputData.getStartDate().compareTo(licMst.getStartDate()) >= 0
								&& inputData.getEndDate().compareTo(licMst.getEndDate()) <= 0) {

							String dateFormate = "yyyyMMdd";

							if ("AGW".equals(inputData.getComponentCode())
									|| "AGU".equals(inputData.getComponentCode())) {
								dateFormate = authorDao.getValueGenParamMst("LICENSE_KEY_DATE_FORMATE");
							}

							response = Utils.generateLicenseKey(bankName,
									Utils.convertDateFormat(inputData.getStartDate(), dateFormate),
									Utils.convertDateFormat(inputData.getEndDate(), dateFormate),
									inputData.getComponentCode(), inputData.getHostname().toUpperCase(), 1);

							respMap.put("licenseKey", response);
							respMap.put("errorMsg", "SUCCESS");
							respMap.put("msg", "License Key Generated Successfully.");

						} else {
							respMap.put("errorMsg", "ERROR");
							respMap.put("msg", "Start or End Date does not lie between License Register Date.");
						}

					} else {
						respMap.put("errorMsg", "ERROR");
						respMap.put("msg", "Pool limit is exhausted.");
					}

				}
			} else {
				respMap.put("errorMsg", "ERROR");
				respMap.put("msg", "Record not found for '" + inputData.getComponentCode() + "' component code");
			}

		} catch (Exception e) {
			log.error("Error: generateLicenseKey", e);
			respMap.put("msg", "Technical Error");
			respMap.put("errorMsg", "ERROR");
		} catch (Throwable e) {
			log.error("Error: generateLicenseKey", e);
			respMap.put("msg", "Technical Error");
			respMap.put("errorMsg", "ERROR");
		}

		return respMap;
	}

	@Override
	public Map<String, String> getUserList() {
		log.info("Inside getUserList");
		Map<String, String> newUserList = null;

		try {
			newUserList = authorDao.getUserList();
		} catch (Exception e) {
			log.error("Error occurred while fetching user list", e);

		}

		return newUserList;
	}

	public Map<String, String> getComponentList(String screenType) {
		log.info("Inside getComponentList service");
		Map<String, String> componetList = null;
		try {
			componetList = authorDao.getComponentList(screenType);
		} catch (Exception e) {
			log.error("Error occurred while fetching component list", e);
		}
		return componetList;
	}

	@Override
	public Map<String, String> generateThirdPartyToken(String userName) {
		log.info("Inside generateThirdPartyToken service.");

		Map<String, String> responseMap = new HashMap<>();
		try {

			String decryptedUserName = Utils.aes256Decrypt(userName);
			log.info("UserName=" + decryptedUserName);
			boolean isTokenActive = authorDao.checkTokenActive(decryptedUserName);

			if (isTokenActive) {
				tockenMgr.invalidateLastLogin(decryptedUserName);
			}

			/* Testing --> FANTAIL-P1 */
			if (!"".equals(decryptedUserName) && "FANTAIL-P".equals(decryptedUserName)
					|| !"".equals(decryptedUserName) && "FANTAIL-P1".equals(decryptedUserName)) {
				String token = tockenMgr.generateThirdPartyJwtToken(decryptedUserName);

				if (token != null && !"".equals(token)) {
					responseMap.put("errorMsg", "SUCCESS");
					responseMap.put("msg", "Token generated successfully.");
					responseMap.put("token", token);

				} else {
					responseMap.put("errorMsg", "ERROR");
					responseMap.put("msg", "Error while generating token.");
					responseMap.put("token", "");
				}
			} else {
				responseMap.put("errorMsg", "ERROR");
				responseMap.put("msg", decryptedUserName + " is invalid user.");
				responseMap.put("token", "");
			}
		} catch (Exception e) {
			responseMap.put("errorMsg", "ERROR");
			responseMap.put("msg", "Error while generating token.");
			responseMap.put("token", "");
			log.error("Error occurred while generateToken", e);
		}
		return responseMap;
	}

	@Override
	public String audittrail(Ftp_Pre_Allocation_Model model) {
		log.info("Inside audittrail()");
		try {
			List<Ftp_License_Pre_Allocation_Mst_Tmp> oldRecLstTemp = authorDao.verifyRecordAuthorTemp(model.getId());
			List<Audit_Trail> auditTrailEntries = new ArrayList<>();

			for (Ftp_License_Pre_Allocation_Mst_Tmp preMst : oldRecLstTemp) {
				Map<String, String> attributesToAudit = new HashMap<>();
				attributesToAudit.put("hostName", preMst.getHostname());
				attributesToAudit.put("customerName", preMst.getCustomerName());
				attributesToAudit.put("componentCode", preMst.getComponentCode());
				attributesToAudit.put("operatingSystem", preMst.getOperatingSystem());
				attributesToAudit.put("ip", preMst.getIp());
				attributesToAudit.put("port", preMst.getPort());

				for (Map.Entry<String, String> entry : attributesToAudit.entrySet()) {
					String attributeName = entry.getKey();
					String oldValue = entry.getValue();
					String newValue = null;
					switch (attributeName) {
					case "hostName":
						newValue = model.getHostname();
						break;
					case "customerName":
						newValue = model.getCustomerName();
						break;
					case "componentCode":
						newValue = model.getComponentCode();
						break;
					case "operatingSystem":
						newValue = model.getOperatingSystem();
						break;
					case "ip":
						newValue = model.getIp();
						break;
					case "port":
						newValue = model.getPort();
						break;
					default:

						break;
					}

					if (newValue != null && !newValue.equals(oldValue)) {
						Audit_Trail audit = new Audit_Trail();
						audit.setTableName("Ftp_License_Pre_Allocation_Mst_Tmp");
						audit.setLastChangeId(model.getId());
						audit.setColumnName(attributeName);
						audit.setOldValue(oldValue);
						audit.setNewValue(newValue);
						auditTrailEntries.add(audit);
					}
				}
			}

			authorDao.saveChangesToAuditTrail(auditTrailEntries);

			return "SUCCESS";
		} catch (Exception e) {
			log.error("Error: audittrail", e);
			return "ERROR";
		}
	}
}
