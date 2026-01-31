package com.credentek.fantailp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.model.ApiResponse;
import com.credentek.fantailp.model.CustomSearchResponse;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.SecureDeployRegiModel;
import com.credentek.fantailp.service.SecureDeployRegiService;

@RestController
@CrossOrigin("*")
@RequestMapping("/secureDeploy")
public class SecureDeployRegiController {

	protected Logger log = LogManager.getLogger(SecureDeployRegiController.class);

	@Autowired
	private SecureDeployRegiService secureDeployRegiService;

	// maker-search
	@PostMapping("/search")
	public ResponseEntity<Object> getMakerSearchResult(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy getMakerSearchResult method : AgentName=" + userModel.getAgentName()
				+ ", AgentIP=" + userModel.getAgentIp() + ", AgentPort=" + userModel.getAgentPort());
		try {
			List<CustomSearchResponse> searchResponse = secureDeployRegiService.searchMakerDtls(userModel);
			if (searchResponse.isEmpty()) {
				return new ResponseEntity<Object>("Data not found.", HttpStatus.OK);
			}
			return new ResponseEntity<Object>(searchResponse, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error secureDeploy getMakerSearchResult", e);
		} catch (Throwable e) {
			log.error("Error secureDeploy getMakerSearchResult", e);
		}
			
			return new ResponseEntity<Object>("Error occured", HttpStatus.OK);
	}

	@PostMapping("/addMaker")
	public ResponseEntity<ApiResponse> addMaker(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy addMaker method : " + userModel);
		try {
			String makerEntryStatus = secureDeployRegiService.addSecureDeployMakerEntry(userModel);
			if (makerEntryStatus.equals("success")) {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Saved record successfully"), HttpStatus.OK);
			} if (makerEntryStatus.equals("exists AgentName")) {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Agent name already exist"),
						HttpStatus.OK);
			}else {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Record already exist"),
						HttpStatus.OK);
			}
		} catch (Exception ex) {
			return new ResponseEntity<ApiResponse>(new ApiResponse("Error occured"), HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/updateMaker")
	public ResponseEntity<ApiResponse> updateMaker(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy updateMaker method : " + userModel);
		try {
			String makerUpdateStatus = secureDeployRegiService.updateSecureDeployMakerEntry(userModel);
			if (makerUpdateStatus.equals("success")) {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Record updated successfully."), HttpStatus.OK);
			} 
			
			if (makerUpdateStatus.equals("exists AgentName")) {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Agent name already exist"),
						HttpStatus.OK);
			}else {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Record already exist"),
						HttpStatus.OK);
			}
		} catch (Exception ex) {
			return new ResponseEntity<ApiResponse>(new ApiResponse("Error occured"), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/authorize")
	public ResponseEntity<Map<String, String>> authorize(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy authorize method : maker-Ids=" + userModel.getId());
		Map<String, String> responseMap = new HashMap<>();
	
		try {
			String authorizeStatus = secureDeployRegiService.authorizeSecureDeployMakerEntry(userModel);
			
			if (authorizeStatus !=null &&  !authorizeStatus.isEmpty()) {
				responseMap.put("message", authorizeStatus);
				responseMap.put("errorMsg", "Success");
			} else if(authorizeStatus.equals("exists")) {
				responseMap.put("message", "Record already exists.");
				responseMap.put("errorMsg", "Error");
			} else {
				responseMap.put("message", "Success Error");
				responseMap.put("errorMsg", "Error");
			}			return ResponseEntity.ok(responseMap);
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			responseMap.put("message", "Internal server error");
			responseMap.put("errorMsg", "Error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}
	}

	@PostMapping("/reject")
	public ResponseEntity<Map<String, String>> reject(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy reject method : maker-ID=" + userModel.getSecureDeployTempId());
		Map<String, String> responseMap = new HashMap<>();
		try {
			String rejectStatus = secureDeployRegiService.rejectSecureDeployMakerEntry(userModel);
			if (rejectStatus !=null &&  !rejectStatus.isEmpty()) {
				responseMap.put("message", rejectStatus);
				responseMap.put("errorMsg", "Success");
			} else if(rejectStatus.equals("exists")) {
				responseMap.put("message", "Record already exists.");
				responseMap.put("errorMsg", "Error");
			} else {
				responseMap.put("message", "Success Error");
				responseMap.put("errorMsg", "Error");
			}
			return ResponseEntity.ok(responseMap);
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			responseMap.put("message", "Internal server error");
			responseMap.put("errorMsg", "Error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);
		}
	}

	// author-search
	@PostMapping("/searchAuthor")
	public ResponseEntity<Object> getAuthorSearchResult(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy getAuthorSearchResult method : AgentName=" + userModel.getAgentName()
				+ ", AgentIP=" + userModel.getAgentIp() + ", AgentPort=" + userModel.getAgentPort());
		try {
			List<CustomSearchResponse> authorList = secureDeployRegiService.searchForAuthor(userModel);
			if (authorList.isEmpty()) {
				return new ResponseEntity<Object>("Data not found.", HttpStatus.OK);
			}
			return new ResponseEntity<Object>(authorList, HttpStatus.OK);
		} catch (Exception ex) {
			return new ResponseEntity<Object>(new ApiResponse("Error occured"), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/downloadPkg")
	public ResponseEntity<Object> downloadAgentPkg(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy downloadAgentPkg method : O.S.=" + userModel.getOs() + ", type="
				+ userModel.getType() + ", version=" + userModel.getVersion());
		try {
			Object agentPkgDownloadZipFile = secureDeployRegiService.getAgentPkgDownload(userModel);
			if (agentPkgDownloadZipFile == null) {
				return new ResponseEntity<Object>(new ApiResponse("Failed to download"), HttpStatus.BAD_REQUEST);
			}
			if (agentPkgDownloadZipFile != null && agentPkgDownloadZipFile.equals("version-not-exists")) {
				return new ResponseEntity<Object>(new ApiResponse("No such a agent version available."),
						HttpStatus.BAD_REQUEST);
			}
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			headers.setContentDispositionFormData("attachment", "V21.0.zip");
			return ResponseEntity.ok().headers(headers).body(agentPkgDownloadZipFile);
		} catch (Exception ex) {
			return new ResponseEntity<Object>(new ApiResponse("Error occured."), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/sendOtp")
	public ResponseEntity<Object> sendOtp(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy sendOtp method : AgentName=" + userModel.getAgentName() + ", AgentIp="
				+ userModel.getAgentIp() + ", AgentPort=" + userModel.getAgentPort());
		try {
			List<Object> otpStatusDtls = secureDeployRegiService.sendOtp(userModel);
			Object sentOtpStatus = null;
			Object id = null;
			if (!otpStatusDtls.isEmpty()) {
				id = otpStatusDtls.get(0);
				sentOtpStatus = otpStatusDtls.get(1);
			}
			if (sentOtpStatus != null && sentOtpStatus.equals("success")) {
				return new ResponseEntity<Object>(
						new ApiResponse(id == null ? "0" : id.toString(), "OTP sent successfully."), HttpStatus.OK);
			} else if (sentOtpStatus != null && sentOtpStatus.equals("port-not-exists")) {
				return new ResponseEntity<Object>(new ApiResponse("No such a port number available."),
						HttpStatus.BAD_REQUEST);
			} else if (sentOtpStatus != null && sentOtpStatus.equals("not-exists")) {
				return new ResponseEntity<Object>(new ApiResponse("You are not authorized."), HttpStatus.BAD_REQUEST);
			} else {
				return new ResponseEntity<Object>(new ApiResponse("Failed to send OTP."), HttpStatus.BAD_REQUEST);
			}
		} catch (Exception ex) {
			return new ResponseEntity<Object>(new ApiResponse("Error occured"), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/verifyOtp")
	public ResponseEntity<ApiResponse> verifyOtp(@RequestBody SecureDeployRegiModel userModel) {
		log.info("Inside secureDeploy verifyOtp method : client-OTP=" + userModel.getClientOtp() + ", bank-OTP="
				+ userModel.getBankOtp());
		try {
			String verifyOtpStatus = secureDeployRegiService.verifyOtpStatus(userModel);
			if (verifyOtpStatus.equals("success")) {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Verified successfully."), HttpStatus.OK);
			} else {
				return new ResponseEntity<ApiResponse>(new ApiResponse("Failed to verify."), HttpStatus.BAD_REQUEST);
			}
		} catch (Exception ex) {
			return new ResponseEntity<ApiResponse>(new ApiResponse("Error occured"), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getManagementConsoleFile")
	public ResponseEntity<Object> getManagementConsoleFile() {
		log.info("Inside secureDeploy getManagementConsoleFile method :");
		try {
			ByteArrayResource zipFile = secureDeployRegiService.getManagementConsoleFile();
			if (zipFile == null) {
				return new ResponseEntity<Object>(new ApiResponse("Failed to download"), HttpStatus.BAD_REQUEST);
			}
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			headers.setContentDispositionFormData("attachment", "management_setup.zip");
			return ResponseEntity.ok().headers(headers).body(zipFile);
		} catch (Exception ex) {
			return new ResponseEntity<Object>(new ApiResponse("Error occured"), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
