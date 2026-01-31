package com.credentek.fantailp.dao;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.credentek.fantailp.entity.Ftp_License_Component_Mst;


public interface DashBoardDao {

	//List<Object[]> licenceByRequest(String request);
	
	List<Object[]> licenseFlagRecords(String noOfDays);
	
	List<Object[]> licenseFlagRecordsForGrid(String noOfDays);

	List<Object[]> unallocatedNamed(String days);

	List<Object[]> sumofAgentByRequest(String request);

	List<Object[]> unallocatedByRequest(String request);

	List<Object[]> fetchComponentCodeDetails(LocalDate newStartDate , LocalDate newEndDate,String licenseType);

	List<Object[]> fetchComponentMstByDate(LocalDate startDate, LocalDate endDateTmp, String licenseType);

	List<Object[]> dashboardTotal(String request);

	List<Object[]> licenceByRequest(LocalDate startDate, LocalDate endDateTmp);

	List<Object[]> licenceByRequest1(LocalDate startDate, LocalDate endDateTmp);

	List<Object[]> licenceByMonths(LocalDate localDate, LocalDate localDate2);

	List<Object[]> authorizationPendingtotal(String request);

	List<Object[]> authorizationPending(String days);

}
