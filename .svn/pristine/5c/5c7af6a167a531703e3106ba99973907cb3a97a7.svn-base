package com.credentek.fantailp.controller;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.service.DashBoardService;

import net.sf.json.JSONObject;



@RestController
@CrossOrigin("*")
public class DashBoardController {

	@Autowired
	DashBoardService dashBoardService;

	public static final Logger log = LogManager.getLogger(DashBoardController.class);

	
	@PostMapping("/overallLicencemanagement")
	public ResponseEntity<JSONObject> eventViewerByRequest(@RequestBody Map<String, String> map) {
		JSONObject jsonData = new JSONObject();
		String days = map.get("noOfDays");

		try {
			jsonData = dashBoardService.licenceByRequest(days);
		} catch (Exception e) {
			log.error("Error in eventViewerByRequest : ", e);
		}
		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}

	@PostMapping("/licenseFlagDashboard")
	public ResponseEntity<JSONObject> licenseFlagDashboard(@RequestBody Map<String, String> map) {
		
		log.info("Inside licenseFlagDashboard :");

		JSONObject jsonData = new JSONObject();
		String noOfDays = map.get("noOfDays");
		try {
			jsonData = dashBoardService.licenseFlagRecord(noOfDays);
		} catch (Exception e) {
			log.error("Error in licenseFlagDashboard : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}
	
	@PostMapping("/unallocatedNamed")
	public ResponseEntity<JSONObject> unallocatedNamed(@RequestBody Map<String, String> map) {
		
		log.info("Inside unallocatedNamed :");

		JSONObject jsonData = new JSONObject();
		String noOfDays = map.get("noOfDays");
		try {
			jsonData = dashBoardService.unallocatedNamedService(noOfDays);
		} catch (Exception e) {
			log.error("Error in unallocatedNamed : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}
	
	
	@PostMapping("/floatingDashBoardData")
	public ResponseEntity<JSONObject> floatingDashBoardData(@RequestBody Map<String, String> map) {
		log.info("Inside floatingDashBoardData : "+map);

		JSONObject jsonData = new JSONObject();

		try {
			String noOfDays = map.get("noOfDays");
			
			jsonData = dashBoardService.getComponentCodeDetails(noOfDays,"F");
			
		} catch (Exception e) {
			log.info("Error in floatingDashBoardData : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}
	
	@PostMapping("/namedDashBoardData")
	public ResponseEntity<JSONObject> namedDashBoardData(@RequestBody Map<String, String> map) {
		log.info("Inside namedDashBoardData : "+map);

		JSONObject jsonData = new JSONObject();

		try {
			String noOfDays = map.get("noOfDays");
			
			jsonData = dashBoardService.getComponentCodeDetails(noOfDays,"N");
			
		} catch (Exception e) {
			log.info("Error in namedDashBoardData : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}
	
	@PostMapping("/authorizationPending")
	public ResponseEntity<JSONObject> authorizationPending(@RequestBody Map<String, String> map) {
		
		log.info("Inside authorizationPending :");

		JSONObject jsonData = new JSONObject();
		String noOfDays = map.get("noOfDays");
		try {
			jsonData = dashBoardService.authorizationPendingService(noOfDays);
		} catch (Exception e) {
			log.error("Error in authorizationPending : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}
	
	
}
