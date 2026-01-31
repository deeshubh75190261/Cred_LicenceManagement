package com.credentek.fantailp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.model.Ftp_License_Mst_Model;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.LicenseAllocationModel;
import com.credentek.fantailp.service.AuthorService;

@RestController
@CrossOrigin("*")
public class LicenseKeyController {

	private static final Logger log = LogManager.getLogger(LicenseKeyController.class);

	@Autowired
	AuthorService authorService;

	@PostMapping("/saveUserMaker")
	public ResponseEntity<Map<String, String>> saveUserMaker(
			@RequestBody Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.info("Inside saveUserMaker");
		String response;
		Map<String, String> responseMap = new HashMap<>();

		try {
			response = authorService.saveLicenseKey(inputData);

			if ("ERROR".equals(response)) {
				responseMap.put("message", "Save Error");
				responseMap.put("errorMsg", "Error");
			}
			if ("Already exist".equals(response)) {
				responseMap.put("message", "Record already exists.");
				responseMap.put("errorMsg", "Error");
			} else {
				responseMap.put("message", "Record saved successfully");
				responseMap.put("errorMsg", "Success");
			}
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			log.error("Exception occurred", e);
			responseMap.put("message", "Internal server error");
			responseMap.put("errorMsg", "Error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}
	}

	@PostMapping("/searchUserChekerMaker")
	public ResponseEntity<List<Ftp_Pre_Allocation_Model>> searchUserChekerMaker(
			@RequestBody Ftp_Pre_Allocation_Model licPreAlloMst) {
		log.info("Inside searchUserChekerMaker");
		List<Ftp_Pre_Allocation_Model> responseLst = new ArrayList<>();
		try {

			responseLst = authorService.getUserChekerMakerLst(licPreAlloMst);

		} catch (Exception e) {
			log.error("Error searchUserChekerMaker", e);
		} catch (Throwable e) {
			log.error("Error searchUserChekerMaker", e);
		}

		return new ResponseEntity<List<Ftp_Pre_Allocation_Model>>(responseLst, HttpStatus.OK);
	}

	@PutMapping("/updateRecord")
	public ResponseEntity<Map<String, String>> edit(@RequestBody Ftp_Pre_Allocation_Model model) {
		log.info("Inside updateRecord");
		String response = "";
		Map<String, String> responseMap = new HashMap<>();
		responseMap.put("errorMsg", "Error");
		try {
			response = authorService.updateAllLicenseKeys(model);

			if ("ERROR".equals(response)) {
				responseMap.put("message", "Update Error");
				responseMap.put("errorMsg", "Error");
			}
			if ("Already exist".equals(response)) {
				responseMap.put("message", "Record already exists");
				responseMap.put("errorMsg", "Error");
			} else {
				responseMap.put("message", "Record updated successfully");
				responseMap.put("errorMsg", "Success");

			}
			return ResponseEntity.ok(responseMap);
		} catch (Throwable e) {
			log.error("error updateRecord", e);
			responseMap.put("message", "Internal server error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}
	}

	@PostMapping("/authorize")
	public ResponseEntity<Map<String, Object>> authorize(@RequestBody List<Map<String, String>> inputData) {
		log.info("Inside authorize");
		String response = "";
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (inputData != null) {
				response = authorService.recordUpdateToAuthorize(inputData);
				log.info("LicenseKeyController authorize handler : " + response);

				responseMap.put("message", response);
				responseMap.put("errorMsg", "SUCCESS");

			} else {
				responseMap.put("message", null);
				responseMap.put("errorMsg", "ERROR");
			}
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			log.error("Error in authorize ", e);
			responseMap.put("message", null);
			responseMap.put("errorMsg", "Internal server error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}
	}

	@PostMapping("/reject")
	public ResponseEntity<Map<String, Object>> reject(@RequestBody List<Map<String, String>> inputData) {
		log.info("Inside reject");
		String response = "";
		Map<String, Object> responseMap = new HashMap<>();

		try {
			if (inputData != null) {

				response = authorService.recordUpdateToReject(inputData);

				log.info("LicenseKeyController reject handler : " + response);

				responseMap.put("message", response);
				responseMap.put("errorMsg", "SUCCESS");

			} else {
				responseMap.put("message", null);
				responseMap.put("errorMsg", "ERROR");
			}
			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			log.error("Error in reject ", e);
			responseMap.put("message", null);
			responseMap.put("errorMsg", "Internal server error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}

	}

	@PostMapping("/checkLicenseAssignment")
	public ResponseEntity<Map<String, String>> checkLicenseAssignment(@RequestBody LicenseAllocationModel licModel) {
		log.info("Inside checkLicenseAssignment :" + licModel.toString());
		Map<String, String> respMap = new HashMap<>();
		try {

			respMap = authorService.licenseAsgnmt(licModel);

		} catch (Exception e) {
			log.error("Error checkLicenseAssignment", e);
			respMap.put("response", "Technical Error");
			respMap.put("Message", "Technical Error");

		} catch (Throwable e) {
			log.error("Error checkLicenseAssignment", e);
			respMap.put("response", "Technical Error");
			respMap.put("Message", "Technical Error");

		}
		return new ResponseEntity<>(respMap, HttpStatus.OK);
	}

	@PostMapping("/fileUploadData")
	public ResponseEntity<List<Ftp_License_Mst_Model>> fileUploadData(@RequestBody MultipartFile file) {
		log.info("Inside fileUploadData");
		List<Ftp_License_Mst_Model> respMapLst = new ArrayList<>();
		Ftp_License_Mst_Model respMap = new Ftp_License_Mst_Model();
		try {

			if (file == null || file.isEmpty()) {
				respMap.setErrorMsg("Please select the file to upload.");
				respMapLst.add(respMap);
				return new ResponseEntity<List<Ftp_License_Mst_Model>>(respMapLst, HttpStatus.OK);
			}

			respMapLst = authorService.readUploadFile(file);

		} catch (Exception e) {
			log.error("Error fileUploadData", e);
			respMap.setErrorMsg("Technical Error");
			respMapLst.add(respMap);
		} catch (Throwable e) {
			log.error("Error fileUploadData", e);
			respMap.setErrorMsg("Technical Error");
			respMapLst.add(respMap);
		}

		return new ResponseEntity<List<Ftp_License_Mst_Model>>(respMapLst, HttpStatus.OK);
	}

	@PostMapping("/searchAuthorizedData")
	public ResponseEntity<List<Ftp_License_Pre_Allocation_Mst>> searchAuthorizedData(
			@RequestBody Ftp_License_Pre_Allocation_Mst licPreAlloMst) {
		log.info("Inside searchAuthorizedData");
		List<Ftp_License_Pre_Allocation_Mst> responseLst = new ArrayList<>();
		try {

			responseLst = authorService.getAuhorisedRecords(licPreAlloMst);

		} catch (Exception e) {
			log.error("Error searchAuthorizedData", e);
		} catch (Throwable e) {
			log.error("Error searchAuthorizedData", e);
		}

		return new ResponseEntity<List<Ftp_License_Pre_Allocation_Mst>>(responseLst, HttpStatus.OK);
	}

	@PostMapping("/searchLicenseRegistration")
	public ResponseEntity<List<Ftp_License_Mst_Model>> searchLicenseRegistration(
			@RequestBody Ftp_License_Mst_Model licMst) {
		log.info("Inside searchLicenseRegistration");
		List<Ftp_License_Mst_Model> responseLst = new ArrayList<>();
		try {

			responseLst = authorService.getLicenseRegDtl(licMst);

		} catch (Exception e) {
			log.error("Error searchLicenseRegistration", e);
		} catch (Throwable e) {
			log.error("Error searchLicenseRegistration", e);
		}

		return new ResponseEntity<List<Ftp_License_Mst_Model>>(responseLst, HttpStatus.OK);
	}

	@PostMapping("/saveRegisterLicense")
	public ResponseEntity<Map<String, String>> saveRegisterLicense(@RequestBody List<Ftp_License_Mst_Model> licMstLst) {
		log.info("Inside saveRegisterLicense");
		Map<String, String> responseMap = new HashMap<>();
		try {

			String response = authorService.saveLicenseDtl(licMstLst);

			if ("License Key Already Exists".equals(response)) {

				responseMap.put("response", response);
				responseMap.put("errorMsg", "ERROR");
			} else {
				responseMap.put("response", response);
				responseMap.put("errorMsg", "SUCCESS");
			}

		} catch (Exception e) {
			log.error("Error saveRegisterLicense", e);
			responseMap.put("response", "Technical Error");
			responseMap.put("errorMsg", "ERROR");
		} catch (Throwable e) {
			log.error("Error saveRegisterLicense", e);
			responseMap.put("response", "Technical Error");
			responseMap.put("errorMsg", "ERROR");
		}

		return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/authorizedRegisterLicense")
	public ResponseEntity<Map<String, String>> authorizedRegisterLicense(
			@RequestBody List<Ftp_License_Mst_Model> licMstLst) {
		log.info("Inside authorizedRegisterLicense");

		Map<String, String> responseMap = new HashMap<>();
		try {

			String response = authorService.authorizedRegisterLicense(licMstLst);

			responseMap.put("msg", response);
			responseMap.put("errorMsg", "SUCCESS");

		} catch (Exception e) {
			log.error("Error authorizedRegisterLicense", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "Technical Error");
		} catch (Throwable e) {
			log.error("Error authorizedRegisterLicense", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "Technical Error");
		}

		return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/rejectRegisterLicense")
	public ResponseEntity<Map<String, String>> rejectRegisterLicense(
			@RequestBody List<Ftp_License_Mst_Model> licMstLst) {
		log.info("Inside rejectRegisterLicense: ");

		Map<String, String> responseMap = new HashMap<>();
		try {

			String response = authorService.rejectRegisterLicense(licMstLst);

			responseMap.put("msg", response);
			responseMap.put("errorMsg", "SUCCESS");

		} catch (Exception e) {
			log.error("Error rejectRegisterLicense", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "Technical Error");
		} catch (Throwable e) {
			log.error("Error rejectRegisterLicense", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "Technical Error");
		}

		return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/generateLicenseKey")
	public ResponseEntity<Map<String, String>> generateLicenseKey(
			@RequestBody Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.info("Inside generateLicenseKey");
		Map<String, String> responseMap = new HashMap<>();
		try {

			responseMap = authorService.generateLicenseKey(inputData);

		} catch (Exception e) {
			log.error("Error generateLicenseKey", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "ERROR");
		} catch (Throwable e) {
			log.error("Error generateLicenseKey", e);
			responseMap.put("msg", "Technical Error");
			responseMap.put("errorMsg", "ERROR");
		}

		return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/getProcessTempUserList")
	public ResponseEntity<Map<String, String>> getUserList() {

		Map<String, String> agentList = null;
		try {
			agentList = authorService.getUserList();
			if (agentList == null || agentList.isEmpty()) {
				return new ResponseEntity<>(agentList, HttpStatus.BAD_REQUEST);
			}

			if (agentList != null && !agentList.isEmpty()) {
				return new ResponseEntity<>(agentList, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(agentList, HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return new ResponseEntity<>(agentList, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/getComponentCode")
	public ResponseEntity<Map<String, String>> getComponentList(@RequestBody Map<String, String> inputData) {
		log.info("Inside getComponentList");

		Map<String, String> componentList = null;
		try {

			String screenType = inputData.get("screenType");

			componentList = authorService.getComponentList(screenType);
			if (componentList == null && !componentList.isEmpty()) {
				return new ResponseEntity<>(componentList, HttpStatus.BAD_REQUEST);
			}
			if (componentList != null && !componentList.isEmpty()) {
				return new ResponseEntity<>(componentList, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(componentList, HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return new ResponseEntity<>(componentList, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/generateThirdPartyToken")
	public ResponseEntity<Map<String, String>> generateThirdPartyToken(@RequestBody Map<String, String> inputData) {
		log.info("Inside generateThirdPartyToken");

		Map<String, String> responseMap = null;
		try {

			String userName = inputData.get("userName");

			responseMap = authorService.generateThirdPartyToken(userName);

			return new ResponseEntity<>(responseMap, HttpStatus.OK);

		} catch (Exception e) {
			log.info("Error generateThirdPartyToken", e);
			return new ResponseEntity<>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
