package com.credentek.fantailp.service;

import net.sf.json.JSONObject;

public interface DashBoardService {

	JSONObject licenceByRequest(String days);
	
	JSONObject licenseFlagRecord(String days);
	
	JSONObject formatResult(String days);
	
	JSONObject unallocatedNamedService(String days);

	JSONObject getComponentCodeDetails(String noOfDays,String licenseType);

	JSONObject authorizationPendingService(String noOfDays);

}
