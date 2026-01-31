package com.credentek.fantailp.service;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.dao.DashBoardDao;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Service
public class DashBoardServiceImpl implements DashBoardService {

	private static final Logger log = LogManager.getLogger(AuthorServiceImpl.class);

	@Autowired
	DashBoardDao dashBoardDao;

	@Override
	public JSONObject licenseFlagRecord(String days) {

		log.info(" Inside licenseFlagRecord method : ", days);

		JSONObject licenseFlagData = new JSONObject();

		try {

			licenseFlagData = formatResult(days);
			log.info(" Exit from licenseFlagRecord method ");

		} catch (Exception e) {
			log.info("Exception in licenseFlagRecord : " + e);
		}
		return licenseFlagData;

	}

	@Override
	public JSONObject formatResult(String noOfDays) {

		log.info("Inside errorStatus : ");

		List<Object[]> resultList = new ArrayList<>();
		List<Object[]> resultList1 = new ArrayList<>();
		String format = "d MMM yyy";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		String granularity = "";
		JSONObject totalObj1 = new JSONObject();
		try {

			resultList = dashBoardDao.licenseFlagRecords(noOfDays);
			resultList1 = dashBoardDao.licenseFlagRecordsForGrid(noOfDays);

			List<Map<String, Object>> result3 = new ArrayList<>();

			for (Object[] obj : resultList) {
				Map<String, Object> row = new HashMap<>();

				String licenseFlag = obj[1] != null ? String.valueOf(obj[1]) : "";

				Date d = obj[2] != null ? (Date) obj[2] : null;
				String startDate = d != null ? simple.format(d) : "";

				String count = obj[0] != null ? String.valueOf(obj[0]) : "";

				row.put("licenseFlag", licenseFlag);
				row.put("startDate", startDate);
				row.put("count", count);

				result3.add(row);
			}

			if ("90".equals(noOfDays) || "180".equals(noOfDays) || "360".equals(noOfDays)) {
				granularity = "month";
			}

			Map<String, List<Map<String, Object>>> groupedResult = groupByExceptionCD(result3);

			Map<String, Map<String, List<Object>>> formattedResult = formatResult(groupedResult, granularity,
					resultList1);

			totalObj1.put("Result", formattedResult);

		} catch (Exception e) {
			log.error("Error in errorStatus : ", e);
		}
		return totalObj1;

	}

	private static Map<String, List<Map<String, Object>>> groupByExceptionCD(List<Map<String, Object>> dataList) {
		Map<String, List<Map<String, Object>>> groupedResult = new LinkedHashMap<>();

		for (Map<String, Object> row : dataList) {
			String exceptionCD = (String) row.get("licenseFlag");
			groupedResult.computeIfAbsent(exceptionCD, k -> new ArrayList<>()).add(row);
		}

		return groupedResult;
	}

	private static JSONObject formatResult(Map<String, List<Map<String, Object>>> groupedResult, String granularity,
			List<Object[]> resultList) {

		boolean isByMonth = granularity.equals("month");

		List<String> sortedDates = new ArrayList<>();
		if (isByMonth) {
			Set<String> allMonths = new HashSet<>();
			for (List<Map<String, Object>> events : groupedResult.values()) {
				for (Map<String, Object> event : events) {
					String requestExecutionTime = (String) event.get("startDate");
					String monthYear = getMonthYear(requestExecutionTime);
					allMonths.add(monthYear);
				}
			}
			sortedDates.addAll(allMonths);
			Collections.sort(sortedDates, (a, b) -> {
				LocalDate dateA = LocalDate.parse("01 " + a, DateTimeFormatter.ofPattern("dd MMM yyyy"));
				LocalDate dateB = LocalDate.parse("01 " + b, DateTimeFormatter.ofPattern("dd MMM yyyy"));
				return dateB.compareTo(dateA);
			});
		} else {
			Set<String> allDates = new HashSet<>();
			for (List<Map<String, Object>> events : groupedResult.values()) {
				for (Map<String, Object> event : events) {
					allDates.add((String) event.get("startDate"));
				}
			}
			sortedDates.addAll(allDates);
			Collections.sort(sortedDates, (a, b) -> {
				LocalDate dateA = LocalDate.parse(a, DateTimeFormatter.ofPattern("d MMM yyyy"));
				LocalDate dateB = LocalDate.parse(b, DateTimeFormatter.ofPattern("d MMM yyyy"));
				return dateB.compareTo(dateA);
			});

		}

		JSONObject licenseFlagData1 = new JSONObject();
		JSONObject licenseFlgData = new JSONObject();
		List<JSONObject> licenseFlagDetaildDataList = new ArrayList<>();
		for (Map.Entry<String, List<Map<String, Object>>> entry : groupedResult.entrySet()) {
			licenseFlgData.clear();
			String licenseFlag = entry.getKey();
			List<Map<String, Object>> events = entry.getValue();

			Map<String, Integer> countMap = new HashMap<>();
			for (Map<String, Object> event : events) {
				String requestExecutionTime = (String) event.get("startDate");
				int count = Integer.parseInt((String) event.get("count"));
				if (isByMonth) {
					String monthYear = getMonthYear(requestExecutionTime);
					countMap.put(monthYear, countMap.getOrDefault(monthYear, 0) + count);
				} else {
					countMap.put(requestExecutionTime, countMap.getOrDefault(requestExecutionTime, 0) + count);
				}
			}

			JSONArray countArray = new JSONArray();
			for (String date : sortedDates) {
				int count = countMap.getOrDefault(date, 0);
				countArray.add(count);
			}

			licenseFlgData.put("count", countArray);
			licenseFlgData.put("startDate", sortedDates);

			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
			licenseFlagDetaildDataList.clear();

			for (Object[] obj : resultList) {

				if (licenseFlag.equals(obj[5].toString())) {

					JSONObject licenseFlagDetaildData = new JSONObject();
					try {
						Date startDate1 = (Date) obj[6];
						Date endDate1 = (Date) obj[7];

						String startDate = format.format(startDate1);
						String endDate = format.format(endDate1);

						licenseFlagDetaildData.put("COMPONENT_CODE",
								(obj[0] != null && !"".equals(obj[0].toString())) ? obj[0].toString() : "0");
						licenseFlagDetaildData.put("COMPONENT_NAME",
								(obj[1] != null && !"".equals(obj[1].toString())) ? obj[1].toString() : "0");
						licenseFlagDetaildData.put("MACHINE_IP",
								(obj[2] != null && !"".equals(obj[2].toString())) ? obj[2].toString() : "0");
						licenseFlagDetaildData.put("MACHINE_NAME",
								(obj[3] != null && !"".equals(obj[3].toString())) ? obj[3].toString() : "0");
						licenseFlagDetaildData.put("activeFlag",
								(obj[4] != null && !"".equals(obj[4].toString())) ? obj[4].toString() : "0");
						licenseFlagDetaildData.put("licenseFlag",
								(obj[5] != null && !"".equals(obj[5].toString())) ? obj[5].toString() : "0");

						licenseFlagDetaildData.put("endDate", endDate);
						licenseFlagDetaildData.put("startDate", startDate);

						licenseFlagDetaildDataList.add(licenseFlagDetaildData);
					} catch (Exception e) {
						log.error("", e);
					}
				}
			}
			licenseFlgData.put("licenseFlagDetailedData", licenseFlagDetaildDataList);

			if (licenseFlag.equals("N")) {
				licenseFlagData1.put("Named", licenseFlgData);
			} else if (licenseFlag.equals("F")) {
				licenseFlagData1.put("Floating", licenseFlgData);
			}
		}

		JSONObject resultWrapper = new JSONObject();
		resultWrapper.put("licenseFlagData", licenseFlagData1);

		return resultWrapper;
	}

	private static String getMonthYear(String date) {
		LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("d MMM yyyy"));
		return localDate.format(DateTimeFormatter.ofPattern("MMM yyyy"));
	}

	@Override
	public JSONObject unallocatedNamedService(String days) {

		log.info("Inside unallocatedNamed() : ");
		List<Object[]> unallocationNamedRecords = new ArrayList<>();
		List<JSONObject> unallocationNamedRecordsList = new ArrayList<>();
		JSONObject records = new JSONObject();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		try {

			unallocationNamedRecords = dashBoardDao.unallocatedNamed(days);

			if (!unallocationNamedRecords.isEmpty()) {

				for (Object[] obj : unallocationNamedRecords) {

					Date insertDate1 = (Date) obj[6];
//					Date startDate1 = (Date) obj[7];
//					Date endDate1 = (Date) obj[8];
//			    	Date endDate1 = (Date) obj[6];
//					String assignDate = format.format(assignDate1);
					String insertDate = format.format(insertDate1);
					String startDate = format.format(insertDate1);
					String endDate = format.format(insertDate1);

					JSONObject unallocationNamedRecord = new JSONObject();
					unallocationNamedRecord.put("userId", obj[0]);
					unallocationNamedRecord.put("authStatus", obj[1]);
					unallocationNamedRecord.put("hostname", obj[2]);
					unallocationNamedRecord.put("ip", obj[3]);
					unallocationNamedRecord.put("componentCode", obj[4]);
					unallocationNamedRecord.put("componentName", Utils.getComponentName((String) obj[4]));
					unallocationNamedRecord.put("agentName", obj[5]);
					unallocationNamedRecord.put("insertDate", insertDate);
					if (obj[7] != null) {
						unallocationNamedRecord.put("startDate", Utils.convertDateFormat(
								Utils.toDate(obj[7].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
					}					
					if (obj[8] != null) {
						unallocationNamedRecord.put("endDate", Utils.convertDateFormat(
								Utils.toDate(obj[8].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
					}
					if (obj[9] != null) {
						unallocationNamedRecord.put("port", obj[9].toString() == null ? "" : obj[9].toString());
					}else {
						unallocationNamedRecord.put("port", "");
					}

					unallocationNamedRecordsList.add(unallocationNamedRecord);
				}
			}
			records.put("tableData", unallocationNamedRecordsList);

		} catch (Exception e) {
			log.error("Error : unallocatedNamed : ", e);
		}
		return records;
	}

	@Override
	public JSONObject getComponentCodeDetails(String noOfDays, String licenseType) {
		JSONObject json = new JSONObject();
		JSONArray dateArr = new JSONArray();
		JSONArray mgrArr = new JSONArray();
		JSONArray cd3Arr = new JSONArray();
		JSONArray agwArr = new JSONArray();
		JSONArray aguArr = new JSONArray();
		JSONArray ptrArr = new JSONArray();
		JSONArray sftArr = new JSONArray();
		JSONArray wbpArr = new JSONArray();
		JSONArray usrArr = new JSONArray();
		JSONArray tfeArr = new JSONArray();
		JSONArray tableArr = new JSONArray();
		List<Object[]> compMstLst = new ArrayList<>();

		LocalDateTime endDate = LocalDateTime.now().with(LocalTime.MAX);
		LocalDateTime startDate = null;
		LocalDateTime endDateTmp = null;

		try {
			int loopSize = 0;
			String dateFormat = "dd-MMM-yyyy";
			Long days = Long.valueOf(noOfDays);
			if (days == 1 || days == 3 || days == 7 || days == 30) {
				loopSize = days.intValue(); // day wise
				startDate = endDate.minusDays(loopSize - 1).toLocalDate().atStartOfDay();
			} else if (days == 90 || days == 180 || days == 360) {
				loopSize = days.intValue() / 30; // month wise
				startDate = endDate.minusMonths(loopSize - 1).withDayOfMonth(1).toLocalDate().atStartOfDay();
				dateFormat = "MMM-yyyy";
			}

			compMstLst = dashBoardDao.fetchComponentMstByDate(startDate.toLocalDate(), endDate.toLocalDate(),
					licenseType);

			for (Object[] comp : compMstLst) {
				JSONObject tableJson = new JSONObject();

				if (comp[0] != null) {
					tableJson.put("COMPONENT_CODE", comp[0] == null ? "" : comp[0]);
				}
				if (comp[1] != null) {
					tableJson.put("COMPONENT_NAME", comp[1].toString() == null ? "" : comp[1].toString());
				}
				if (comp[5] != null) {
					tableJson.put("MACHINE_IP", comp[5].toString() == null ? "" : comp[5].toString());
				}
				if (comp[7] != null) {
					tableJson.put("MACHINE_NAME", comp[7].toString() == null ? "" : comp[7].toString());
				}
				else {
					tableJson.put("MACHINE_NAME", " ");
				}
				if (comp[15] != null) {
					tableJson.put("port", comp[15].toString() == null ? "" : comp[15].toString());
				}else {
					tableJson.put("port", " ");
				}
				if (comp[12] != null) {
					tableJson.put("activeFlag", comp[12].toString() == null ? "" : comp[12].toString());
				}
				if (comp[13] != null) {
					tableJson.put("licenseFlag", comp[13].toString() == null ? "" : comp[13].toString());
				}
				if (comp[10] != null) {
					tableJson.put("startDate", Utils.convertDateFormat(
							Utils.toDate(comp[10].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
				}
				if (comp[11] != null) {
					tableJson.put("endDate", Utils.convertDateFormat(
							Utils.toDate(comp[11].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
				}
				
				if (comp[14] != null) {
					tableJson.put("insertDate", Utils.convertDateFormat(
							Utils.toDate(comp[14].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
				}
				

				tableArr.add(tableJson);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
			for (int i = 0; i < loopSize; i++) {
				if (days == 1 || days == 3 || days == 7 || days == 30) {
					startDate = endDate.minusDays(loopSize - i - 1);
					endDateTmp = startDate;
				} else {
					startDate = endDate.minusMonths(loopSize - i - 1).withDayOfMonth(1);
					endDateTmp = startDate.withDayOfMonth(startDate.toLocalDate().lengthOfMonth());
				}

				List<Object[]> dataLst = dashBoardDao.fetchComponentCodeDetails(startDate.toLocalDate(),
						endDateTmp.toLocalDate(), licenseType);

				dateArr.add(startDate.format(formatter));
				mgrArr.add(0);
				cd3Arr.add(0);
				agwArr.add(0);
				aguArr.add(0);
				ptrArr.add(0);
				sftArr.add(0);
				wbpArr.add(0);
				usrArr.add(0);
				tfeArr.add(0);

				for (Object[] obj : dataLst) {
					Long code = (Long) obj[0];
					String value = obj[1].toString();
					switch (value) {
					case "MGR":
						mgrArr.set(i, code);
						break;
					case "3CD":
						cd3Arr.set(i, code);
						break;
					case "AGW":
						agwArr.set(i, code);
						break;
					case "AGU":
						aguArr.set(i, code);
						break;
					case "PTR":
						ptrArr.set(i, code);
						break;
					case "SFT":
						sftArr.set(i, code);
						break;
					case "WBP":
						wbpArr.set(i, code);
						break;
					case "USR":
						usrArr.set(i, code);
						break;
					case "TFE":
						tfeArr.set(i, code);
						break;
					}
				}
			}

		} catch (Exception e) {
			log.error("ERROR :", e);
		}
		json.put("date", dateArr);
		json.put("MGR", mgrArr);
		json.put("CD3", cd3Arr);
		json.put("AGW", agwArr);
		json.put("AGU", aguArr);
		json.put("PTR", ptrArr);
		json.put("SFT", sftArr);
		json.put("WBP", wbpArr);
		json.put("USR", usrArr);
		json.put("TFE", tfeArr);
		json.put("tableData", tableArr);
		return json;

	}

	@Override
	public JSONObject licenceByRequest(String request) {
		log.info(" Inside EventViewerByRequest method ");
		JSONObject oveolldashboard = new JSONObject();
		JSONObject mainObj1 = new JSONObject();
		JSONObject mainObj2 = new JSONObject();
		JSONArray namedLicense = new JSONArray();
		JSONArray flotingLicense = new JSONArray();
		JSONArray dateArr = new JSONArray();

		long unallocatedTotal = 0;
		long unallocatedNameTotal = 0;
		try {
			List<Object[]> compMstLst = new ArrayList<>();
			LocalDateTime endDate = LocalDateTime.now().with(LocalTime.MAX);
			LocalDateTime startDate = null;
			LocalDateTime endDateTmp = null;

			int loopSize = 0;
			String dateFormat = "dd-MMM-yyyy";
			Long days = Long.valueOf(request);
			if (days == 1 || days == 3 || days == 7 || days == 30) {
				loopSize = days.intValue(); // day wise
				startDate = endDate.minusDays(loopSize - 1).toLocalDate().atStartOfDay();
			} else if (days == 90 || days == 180 || days == 360) {
				loopSize = days.intValue() / 30; // month wise
				startDate = endDate.minusMonths(loopSize - 1).withDayOfMonth(1).toLocalDate().atStartOfDay();
				dateFormat = "MMM-yyyy";
			}

			List<Object[]> result = dashBoardDao.sumofAgentByRequest(request);

			List<Object[]> result1 = dashBoardDao.unallocatedByRequest(request);
			
			List<Object[]> result2 = dashBoardDao.dashboardTotal(request);
			
			List<Object[]> result3 = dashBoardDao.authorizationPendingtotal(request);

			long totalLicenseCount1 = 0;
			long totalLicense = 0;
			long namedLicense1 = 0;
			long flotingLicenseTotal1 = 0;

			for (Object[] obj : result2) {

				if (obj[1] != null) {
					namedLicense1 += (Long) obj[1];
					mainObj1.put("TotalNameLicense", namedLicense1);

				}

				if (obj[2] != null) {
					flotingLicenseTotal1 += ((Number) obj[2]).longValue();
					mainObj1.put("TotalFlotingLicence", flotingLicenseTotal1);
				}
			}

			for (Object[] obj1 : result) {
				if (obj1[0] != null) {
					totalLicenseCount1 += (Long) obj1[0];
					mainObj1.put("unallocatedTotal", totalLicenseCount1);
				}
				if (obj1[1] != null) {
					totalLicense += (Long) obj1[1];
					mainObj1.put("TotalLicense", totalLicense);
				}
			}

			mainObj1.put("unallocatedNameTotal", result1);
			mainObj1.put("authorizationPendingtotal", result3);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);

			for (int i = 0; i < loopSize; i++) {
				namedLicense.add(i, 0L);
				flotingLicense.add(i, 0L);
				if (days == 1 || days == 3 || days == 7 || days == 30) {
					startDate = endDate.minusDays(loopSize - i - 1);
					endDateTmp = startDate;

				} else {
					startDate = endDate.minusMonths(loopSize - i - 1).withDayOfMonth(1);
					endDateTmp = startDate.withDayOfMonth(startDate.toLocalDate().lengthOfMonth());

				}

				dateArr.add(startDate.format(formatter));
				if (Integer.parseInt(request) <= 30) {
					compMstLst = dashBoardDao.licenceByRequest1(startDate.toLocalDate(), endDateTmp.toLocalDate());
				} else {
					compMstLst = dashBoardDao.licenceByMonths(startDate.toLocalDate(), endDateTmp.toLocalDate());
				}

				if (!compMstLst.isEmpty()) {
					if (Integer.parseInt(request) >= 90) {
						for (Object[] obj : compMstLst) {
							if (obj[0] != null && obj[1] != null) {
								namedLicense.set(i, (Long) obj[0]);
								flotingLicense.set(i, (Long) obj[1]);
							}
						}

					} else {
						DateTimeFormatter sdf = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

						for (Object[] obj : compMstLst) {
							String startDateStr = Utils.convertDateFormat(
									Utils.toDate(obj[2].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy");

							if (startDateStr.equals(startDate.format(sdf))) {
								namedLicense.set(i, (Long) obj[0]);
								flotingLicense.set(i, (Long) obj[1]);
							}
						}
					}
				}

				mainObj2.put("name", namedLicense);
				mainObj2.put("floating", flotingLicense);

			}

		} catch (Exception e) {
			log.error("ERROR :", e);
		}

		mainObj2.put("unallocatedNamed", unallocatedNameTotal);
		mainObj2.put("unallocatedTotal", unallocatedTotal);
		oveolldashboard.put("total", mainObj1);
		oveolldashboard.put("date", dateArr);
		oveolldashboard.put("poolType", mainObj2);
		return oveolldashboard;
	}

	@Override
	public JSONObject authorizationPendingService(String days) {

		log.info("Inside authorizationPending() : ");
		List<Object[]> authorizationPendingRecords = new ArrayList<>();
		List<JSONObject> unauthorizationPendingRecordsList = new ArrayList<>();
		JSONObject records = new JSONObject();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		try {

			authorizationPendingRecords = dashBoardDao.authorizationPending(days);

			if (!authorizationPendingRecords.isEmpty()) {

				for (Object[] obj : authorizationPendingRecords) {

//					Date startDate = (Date) obj[6];
//					Date endDate = (Date) obj[7];
////			    	Date endDate1 = (Date) obj[6];
////					String assignDate = format.format(assignDate1);
//					String startDate1 = format.format(startDate);
//					String endDate1 = format.format(endDate);
//					
					
					
					JSONObject authorizationPendingRecord = new JSONObject();
					authorizationPendingRecord.put("userId", obj[0]);
					authorizationPendingRecord.put("authStatus", obj[1]);
					authorizationPendingRecord.put("hostname", obj[2]);
					authorizationPendingRecord.put("ip", obj[3]);
					authorizationPendingRecord.put("componentCode", obj[4]);
					authorizationPendingRecord.put("componentName", Utils.getComponentName((String) obj[4]));
					authorizationPendingRecord.put("agentName", obj[5]);
					if (obj[6] != null) {
						authorizationPendingRecord.put("startDate", Utils.convertDateFormat(
								Utils.toDate(obj[6].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
					}					
					if (obj[7] != null) {
						authorizationPendingRecord.put("endDate", Utils.convertDateFormat(
								Utils.toDate(obj[7].toString(), "yyyy-MM-dd HH:mm:ss.S"), "dd-MMM-yyyy"));
					}
					if (obj[8] != null) {
						authorizationPendingRecord.put("port", obj[8].toString() == null ? "" : obj[8].toString());
					}else {
						authorizationPendingRecord.put("port", "");
					}

					unauthorizationPendingRecordsList.add(authorizationPendingRecord);
				}
			}
			records.put("tableData", unauthorizationPendingRecordsList);

		} catch (Exception e) {
			log.error("Error : unallocatedNamed : ", e);
		}
		return records;
	}
}
